package ru.tgtmarket.demo.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.OffsetDateTime;

@Data
public class UpdateDto {

    @NotNull
    @JsonProperty("update_id")
    private Long updateId;

    @NotNull
    @JsonProperty("update_type")
    private String updateType;

    @NotNull
    @JsonProperty("request_date")
    private OffsetDateTime requestDate;

    @NotNull
    private Payload payload;

    @Data
    public static class Payload {

        @NotNull
        @JsonProperty("invoice_id")
        private Long invoiceId;

        @NotNull
        private String hash;

        @NotNull
        @JsonProperty("currency_type")
        private String currencyType;

        @NotNull
        private String asset;

        @NotNull
        private String amount;

        @NotNull
        @JsonProperty("paid_asset")
        private String paidAsset;

        @NotNull
        @JsonProperty("paid_amount")
        private String paidAmount;

        @NotNull
        @JsonProperty("fee_asset")
        private String feeAsset;

        @NotNull
        @JsonProperty("fee_amount")
        private String feeAmount;

        @NotNull
        private String fee;

        @NotNull
        @JsonProperty("fee_in_usd")
        private String feeInUsd;

        @NotNull
        @JsonProperty("pay_url")
        private String payUrl;

        @NotNull
        @JsonProperty("bot_invoice_url")
        private String botInvoiceUrl;

        @NotNull
        @JsonProperty("mini_app_invoice_url")
        private String miniAppInvoiceUrl;

        @NotNull
        @JsonProperty("web_app_invoice_url")
        private String webAppInvoiceUrl;

        @NotNull
        private String description;

        @NotNull
        private String status;

        @NotNull
        @JsonProperty("created_at")
        private OffsetDateTime createdAt;

        @NotNull
        @JsonProperty("allow_comments")
        private Boolean allowComments;

        @NotNull
        @JsonProperty("allow_anonymous")
        private Boolean allowAnonymous;

        @NotNull
        @JsonProperty("paid_usd_rate")
        private String paidUsdRate;

        @NotNull
        @JsonProperty("usd_rate")
        private String usdRate;

        @NotNull
        @JsonProperty("paid_at")
        private OffsetDateTime paidAt;

        @NotNull
        @JsonProperty("paid_anonymously")
        private Boolean paidAnonymously;

        @NotNull
        private String payload;

        @NotNull
        @JsonProperty("paid_btn_name")
        private String paidBtnName;

        @NotNull
        @JsonProperty("paid_btn_url")
        private String paidBtnUrl;
    }
}
