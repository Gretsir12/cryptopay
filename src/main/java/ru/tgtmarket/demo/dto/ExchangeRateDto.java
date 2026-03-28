package ru.tgtmarket.demo.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ExchangeRateDto {

    @NotNull
    @JsonProperty("is_valid")
    private boolean isValid;

    @NotNull
    @JsonProperty("is_crypto")
    private boolean isCrypto;
    
    @NotNull
    @JsonProperty("is_fiat")
    private boolean isFiat;

    @NotNull
    @JsonProperty("source")
    private String source;

    @NotNull
    @JsonProperty("target")
    private String target;

    @NotNull
    @JsonProperty("rate")
    private String rate;
}
