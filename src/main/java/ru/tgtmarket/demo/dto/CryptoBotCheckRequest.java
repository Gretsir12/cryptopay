package ru.tgtmarket.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CryptoBotCheckRequest {
    /**
     * Cryptocurrency alphabetic code.
     * Supported assets: "USDT", "TON", "BTC", "ETH", "LTC", "BNB", "TRX", "USDC" (and "JET" for testnet).
     */
    private String asset;
    
    /**
     * Amount of the check in float. For example: 125.50
     */
    private String amount;
    
    /**
     * Optional. ID of the user who will be able to activate the check.
     */
    private Integer pinToUserId;
    
    /**
     * Optional. A user with the specified username will be able to activate the check.
     */
    // private String pinToUsername;
}
