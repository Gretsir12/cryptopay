package ru.tgtmarket.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import ru.tgtmarket.demo.enums.PaymentType;

@Data
@AllArgsConstructor
public class PaymentData {
    private String paymentUrl;
    private Long chatId;
    private PaymentType paymentType;
}
