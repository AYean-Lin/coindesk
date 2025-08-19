package com.example.coindesk.dto.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Map;

@JsonIgnoreProperties(ignoreUnknown = true)
@Getter
@Setter
public class CoinDeskResponse {

    public Time time;
    public String disclaimer;
    public String chartName;
    public Map<String, CurrencyDetail> bpi;

    @Getter
    @Setter
    public static class Time {
        public String updated;
        @JsonProperty("updatedISO")
        public String updatedISO;
        public String updateduk;
    }

    @Getter
    @Setter
    public static class CurrencyDetail {
        public String code;
        public String symbol;
        public String rate;
        @JsonProperty("description")
        public String description;
        @JsonProperty("rate_float")
        public BigDecimal rateFloat;
    }
}
