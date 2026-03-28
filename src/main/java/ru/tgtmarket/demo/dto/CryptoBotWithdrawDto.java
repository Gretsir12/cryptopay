package ru.tgtmarket.demo.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CryptoBotWithdrawDto {
    @NotNull
    @JsonProperty("user_id")
    private Long userId;

    /**
     * Cryptocurrency alphabetic code.
     * Supported assets: "USDT", "TON", "BTC", "ETH", "LTC", "BNB", "TRX", "USDC" (and "JET" for testnet).
     */
    @NotNull
    @JsonProperty("asset")
    private String asset;
    
    /**
     * Amount of the check in float. For example: 125.50
     */
    @NotNull
    @JsonProperty("amount")
    private Long amount;
}
