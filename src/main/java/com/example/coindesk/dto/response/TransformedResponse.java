package com.example.coindesk.dto.response;

import com.example.coindesk.dto.CurrencyInfo;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class TransformedResponse {
    private String updatedTime;
    private List<CurrencyInfo> currencies;
}
