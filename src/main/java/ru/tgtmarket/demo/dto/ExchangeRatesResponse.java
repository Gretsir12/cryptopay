package ru.tgtmarket.demo.dto;

import java.util.List;
import lombok.Data;

@Data
public class ExchangeRatesResponse {
    private boolean ok;
    private List<ExchangeRateDto> result;
}
