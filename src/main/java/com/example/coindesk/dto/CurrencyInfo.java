package com.example.coindesk.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class CurrencyInfo {
    private String code;
    private String nameZh;
    private BigDecimal rate;

    public CurrencyInfo(String code, String nameZh, BigDecimal rate) {
        this.code = code;
        this.nameZh = nameZh;
        this.rate = rate;
    }
}
