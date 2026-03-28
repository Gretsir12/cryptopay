package ru.tgtmarket.demo.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;
import java.time.OffsetDateTime;

public record InvoiceResponseDto(
        @NotNull
        boolean ok,

        @NotNull
        Result result
) {
    public record Result(
        @NotNull
        @JsonProperty("invoice_id")
        long invoiceId,

        @NotNull
        String hash,

        @NotNull
        @JsonProperty("currency_type")
        String currencyType,

        @NotNull
        String asset,

        @NotNull
        String amount,

        @NotNull
        @JsonProperty("pay_url")
        String payUrl,

        @NotNull
        @JsonProperty("bot_invoice_url")
        String botInvoiceUrl,

        @NotNull
        @JsonProperty("mini_app_invoice_url")
        String miniAppInvoiceUrl,

        @NotNull
        @JsonProperty("web_app_invoice_url")
        String webAppInvoiceUrl,

        @NotNull
        String description,

        @NotNull
        String status,

        @NotNull
        @JsonProperty("created_at")
        OffsetDateTime createdAt,

        @NotNull
        @JsonProperty("allow_comments")
        boolean allowComments,

        @NotNull
        @JsonProperty("allow_anonymous")
        boolean allowAnonymous,

        @NotNull
        String payload,

        @NotNull
        @JsonProperty("paid_btn_name")
        String paidBtnName,

        @NotNull
        @JsonProperty("paid_btn_url")
        String paidBtnUrl
    ) {}
}
