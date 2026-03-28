package ru.tgtmarket.demo.dto;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class InvoiceDto {
    private Long userId;
    private BigDecimal amountRub;
    private Long invoiceId;
}
