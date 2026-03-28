package ru.tgtmarket.demo.dto;

import jakarta.validation.constraints.NotNull;
import ru.tgtmarket.demo.enums.DepositCurrency;

public record CryptoBotDepositDto(
    @NotNull
    DepositCurrency currency,

    @NotNull
    Long amount,

    @NotNull
    Long tgId
) {

}
