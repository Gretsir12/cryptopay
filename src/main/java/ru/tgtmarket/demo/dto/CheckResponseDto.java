package ru.tgtmarket.demo.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@Getter
@Setter
@AllArgsConstructor
public class CheckResponseDto {
    
    /**
     * Indicates if the API request was successful
     */
    @JsonProperty("ok")
    private Boolean ok;
    
    /**
     * The actual result data
     */
    @JsonProperty("result")
    private CheckResult result;
    
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class CheckResult {
        /**
         * Unique ID for this check.
         */
        @JsonProperty("check_id")
        private Long checkId;
        
        /**
         * Hash of the check.
         */
        @JsonProperty("hash")
        private String hash;
        
        /**
         * Cryptocurrency alphabetic code.
         * Currently, can be "USDT", "TON", "BTC", "ETH", "LTC", "BNB", "TRX", "USDC" (and "JET" for testnet).
         */
        @JsonProperty("asset")
        private String asset;
        
        /**
         * Amount of the check in float.
         */
        @JsonProperty("amount")
        private String amount;
        
        /**
         * URL should be provided to the user to activate the check.
         */
        @JsonProperty("bot_check_url")
        private String botCheckUrl;
        
        /**
         * Status of the check, can be "active" or "activated".
         */
        @JsonProperty("status")
        private String status;
        
        /**
         * Date the check was created in ISO 8601 format.
         */
        @JsonProperty("created_at")
        private String createdAt;
        
        /**
         * Date the check was activated in ISO 8601 format.
         */
        @JsonProperty("activated_at")
        private String activatedAt;
    }
}