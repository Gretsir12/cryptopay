package ru.tgtmarket.demo.utils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import ru.tgtmarket.demo.dto.CheckResponseDto;
import ru.tgtmarket.demo.dto.CryptoBotCheckRequest;
import ru.tgtmarket.demo.dto.CryptoBotDepositDto;
import ru.tgtmarket.demo.dto.CryptoBotInvoiceRequest;
import ru.tgtmarket.demo.dto.CryptoBotWithdrawDto;
import ru.tgtmarket.demo.dto.ExchangeRatesResponse;
import ru.tgtmarket.demo.dto.InvoiceResponseDto;
import tools.jackson.databind.ObjectMapper;

@Component
@Slf4j
@RequiredArgsConstructor
public class CryptoBotClient {

    @Value("${cryptobot.api.token}")
    private String apiToken;

    @Value("${cryptobot.testnet.api.uri}")
    private String testApiUri; // TODO: это для тестовой сети крипто бота, подробнее почитать тут: https://help.send.tg/en/articles/10279948-crypto-pay-api#h_63ee64e9c7

    @Value("${cryptobot.api.uri}")
    private String mainApiUri;

    private HttpClient client = HttpClient.newHttpClient();
    private final ObjectMapper mapper = new ObjectMapper();

    private BigDecimal getUsdtRubRate() {
        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(testApiUri + "/api/getExchangeRates"))
            .header("Crypto-Pay-API-Token", apiToken)
            .GET()
            .build();
        
        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            ExchangeRatesResponse ratesResponse = mapper.readValue(response.body(), ExchangeRatesResponse.class);;

            return ratesResponse.getResult().stream()
                .filter(r ->
                        "USDT".equals(r.getSource()) &&
                        "RUB".equals(r.getTarget()) &&
                        r.isValid()
                )
                .findFirst()
                .map(r -> new BigDecimal(r.getRate()))
                .orElseThrow(() -> new IllegalStateException("USDT/RUB rate not found"));

        } catch (Exception e) {
            return null;
        }
    }

    public InvoiceResponseDto makeInvoice(CryptoBotDepositDto deposit) {
        double rubAmount = Math.ceil(deposit.amount() * 1.05);
        BigDecimal usdtAmount = BigDecimal.valueOf(rubAmount).divide(BigDecimal.valueOf(76.73), 8, RoundingMode.HALF_UP);
        CryptoBotInvoiceRequest body = new CryptoBotInvoiceRequest(
            "USDT",
            usdtAmount.toString(),
            "Пополнение баланса на " + deposit.amount() + "₽",
            "я хуесос", // TODO: можно указать какую нибудь важную инфу, точнее найдешь в документации: https://help.send.tg/en/articles/10279948-crypto-pay-api#h_63ee64e9c7
            "openBot",
            "https://t.me/getrekbot",
            600
        );

        try {
            HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(testApiUri + "/api/createInvoice"))
                .header("Crypto-Pay-API-Token", apiToken)
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(
                    mapper.writeValueAsString(body)
                ))
                .build();

            HttpResponse<String> response =
                client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != 200) {
                throw new RuntimeException("CryptoBot error: " + response.body());
            }
            return mapper.readValue(response.body(), InvoiceResponseDto.class);
        } catch (Exception e) {
            log.error("Failed to create invoice", e);
            throw new RuntimeException(e);
        }
    }

    public CheckResponseDto makeCheck(CryptoBotWithdrawDto withdraw) {
        log.info("making check...");


        // TODO: Проверка на то что у пользователя достаточно баланса х ???
        // if (withdraw.getAmount() > user.getBalanceRub()) {
        //     throw new IllegalArgumentException("you have not enough balance");
        // }

        BigDecimal usdtAmount = BigDecimal.valueOf(withdraw.getAmount()).divide(getUsdtRubRate(), 8, RoundingMode.DOWN);

        CryptoBotCheckRequest body = new CryptoBotCheckRequest(
            withdraw.getAsset().toString(),
            usdtAmount.toString(),
            1000 // хз  я сюда айди пользователя кидал, что это за поле поищи в доке крипто бота: https://help.send.tg/en/articles/10279948-crypto-pay-api#h_63ee64e9c7
        );

        try {
            HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(testApiUri + "/api/createCheck"))
                .header("Crypto-Pay-API-Token", apiToken)
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(
                    mapper.writeValueAsString(body)
                ))
                .build();

            HttpResponse<String> response =
                client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != 200) {
                throw new RuntimeException("CryptoBot error: " + response.body());
            }


            // TODO: ну и тут я вычитал баланс, наверно тебе тоже надо будет я хз для чего тебе этот микросервис вообще
            // user.setBalanceRub(user.getBalanceRub() - withdraw.getAmount());
            // userRepository.save(user);

            return mapper.readValue(response.body(), CheckResponseDto.class);
        } catch (Exception e) {
            log.error("Failed to create check", e);
            throw new RuntimeException(e);
        }
    }
}
