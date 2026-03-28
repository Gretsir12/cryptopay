package ru.tgtmarket.demo.service;

import java.math.BigDecimal;
import java.time.Duration;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import ru.tgtmarket.demo.dto.CheckResponseDto;
import ru.tgtmarket.demo.dto.CryptoBotDepositDto;
import ru.tgtmarket.demo.dto.CryptoBotWithdrawDto;
import ru.tgtmarket.demo.dto.InvoiceDto;
import ru.tgtmarket.demo.dto.InvoiceResponseDto;
import ru.tgtmarket.demo.dto.UpdateDto;
import ru.tgtmarket.demo.utils.CryptoBotClient;
import tools.jackson.databind.ObjectMapper;

@Service
@Slf4j
@RequiredArgsConstructor
public class CryptoBotService {

    @Value("${cryptobot.api.token}")
    private String apiToken;

    @Value("${cryptobot.testnet.api.uri}")
    private String testApiUri;

    @Value("${cryptobot.api.uri}")
    private String mainApiUri;

    private final RedisTemplate<String, String> redis;
    private final String invoiceRedisPrefix = "invoice:";
    private final CryptoBotClient client;
    private final ObjectMapper mapper;

    public String createInvoice(CryptoBotDepositDto deposit, String jwtToken) {

        InvoiceResponseDto invoice = client.makeInvoice(deposit);
        String payUrl = invoice.result().miniAppInvoiceUrl();
    
        // stringRedisTemplate
        redis.opsForValue()
            .set(invoiceRedisPrefix + invoice.result().invoiceId(),
                    mapper.writeValueAsString(new InvoiceDto(deposit.tgId(), BigDecimal.valueOf(deposit.amount()), invoice.result().invoiceId())), Duration.ofMinutes(15));
    
        return payUrl;
    }

    public String createCheck(CryptoBotWithdrawDto withdrawDto, String jwtToken) {

        log.info("get request to create check");
        CheckResponseDto check = client.makeCheck(withdrawDto);

        log.info(check.toString());

        // stringRedisTemplate.opsForValue().set(checkRedisPrefix + check.getResult().getCheckId(), check.toString());

        return check.getResult().getBotCheckUrl();
    }

    public Void processWebhook(UpdateDto update) {
        switch(update.getUpdateType()) {
            case "invoice_paid": processInvoicePaid(update);
        }

        return null;
    }

    /* тут можно написать логику для того что делать когда инвойс оплачен */
    private void processInvoicePaid(UpdateDto update) {
        InvoiceDto invoice = mapper.readValue(redis.opsForValue().get(invoiceRedisPrefix + update.getPayload().getInvoiceId().toString()), InvoiceDto.class);

        redis.delete(invoiceRedisPrefix + update.getPayload().getInvoiceId().toString());
    }
}