package ru.tgtmarket.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CryptoBotInvoiceRequest {
    private String asset;
    private String amount;
    private String description;
    private String payload;
    private String paid_btn_name;
    private String paid_btn_url;
    private Number expires_in;
}
