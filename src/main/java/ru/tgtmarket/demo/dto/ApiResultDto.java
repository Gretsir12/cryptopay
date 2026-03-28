package ru.tgtmarket.demo.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ApiResultDto {
    @JsonProperty("invoice_id")
    private Long invoiceId;

    @JsonProperty("hash")
    private String hash;

    @JsonProperty("currency_type")
    private String currencyType;

    @JsonProperty("asset")
    private String asset;
}
