package ru.tgtmarket.demo.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;
import ru.tgtmarket.demo.dto.CryptoBotDepositDto;
import ru.tgtmarket.demo.dto.CryptoBotWithdrawDto;
import ru.tgtmarket.demo.dto.UpdateDto;
import ru.tgtmarket.demo.service.CryptoBotService;
import ru.tgtmarket.demo.utils.CryptoBotClient;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequiredArgsConstructor
public class CryptoBotController {

    public final CryptoBotService service;
    public final CryptoBotClient client;

    @Value("${cryptobot.api.token}")
    private String apiToken;

    @GetMapping("/api/v1/payment/cryptobot/test")
    public ResponseEntity<String> test() {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body("test");
    }

    /*
        Этот ендпоинт нужен для того чтобы принимать вебхуки об оплате, я тут сделал только базовую безопасность.
        Подробнее о том что это и для чего это надо можно почитать на  https://help.send.tg/en/articles/10279948-crypto-pay-api#h_63ee64e9c7:~:text=8601%20format.-,Webhooks,contains%20the%20date%20the%20request%20was%20sent%20in%20ISO%208601%20format.,-Libraries
    */
    @PostMapping("/api/webhook/{secret}")
        public ResponseEntity<Void> getWebhook(@RequestBody @Valid UpdateDto webhook,
            @PathVariable String secret) {

        log.info("secret: " + secret);
        log.info("getting webhook: " + webhook);

        return ResponseEntity
            .status(HttpStatus.OK)
            .body(service.processWebhook(webhook)
        );
    }

    // для создание чека на ввод
    @PostMapping("/api/v1/payment/cryptobot/deposit")
    public ResponseEntity<String> deposit(
            @RequestBody @Valid CryptoBotDepositDto depositDto,
            @RequestHeader("Authorization") String jwtToken
        ) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(service.createInvoice(depositDto, jwtToken.substring(7)));
    }


    // создание чека на вывод, хз надо тебе или нет короче соси хуй
    @PostMapping("/api/v1/payment/cryptobot/withdraw")
    public ResponseEntity<String> withdraw(
        @RequestBody @Valid CryptoBotWithdrawDto withdrawDto,
        @RequestHeader("Authorization") String jwtToken
    ) {
        log.info("get request to create check");
        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(service.createCheck(withdrawDto, jwtToken.substring(7)));
    }
}