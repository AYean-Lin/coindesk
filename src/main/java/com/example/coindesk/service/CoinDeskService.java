package com.example.coindesk.service;

import com.example.coindesk.dto.response.CoinDeskResponse;
import com.example.coindesk.dto.CurrencyInfo;
import com.example.coindesk.dto.response.TransformedResponse;
import com.example.coindesk.entity.Currency;
import com.example.coindesk.repository.CurrencyRepository;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;

@Service
public class CoinDeskService {

    private static final String URL = "https://kengp3.github.io/blog/coindesk.json";
    private static final DateTimeFormatter OUT_FMT =
            DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss").withLocale(Locale.TAIWAN);

    private final RestTemplate restTemplate;
    private final CurrencyRepository currencyRepository;

    public CoinDeskService(RestTemplateBuilder builder, CurrencyRepository currencyRepository) {
        this.restTemplate = builder.build();
        this.currencyRepository = currencyRepository;
    }

    public CoinDeskResponse fetchRaw() {
        return restTemplate.getForObject(URL, CoinDeskResponse.class);
    }

    public TransformedResponse transform() {
        CoinDeskResponse raw = fetchRaw();
        String iso = raw.time != null ? raw.time.updatedISO : null;
        String formatted = iso == null ? null :
                OffsetDateTime.parse(iso).atZoneSameInstant(ZoneId.of("Asia/Taipei")).format(OUT_FMT);

        Map<String, Currency> map = currencyRepository.findAll().stream()
                .collect(java.util.stream.Collectors.toMap(Currency::getCode, c -> c));

        List<CurrencyInfo> infos = new ArrayList<>();
        if (raw.bpi != null) {
            for (Map.Entry<String, CoinDeskResponse.CurrencyDetail> e : raw.bpi.entrySet()) {
                String code = e.getKey();
                CoinDeskResponse.CurrencyDetail d = e.getValue();
                String name = map.containsKey(code) ? map.get(code).getNameZh() : null;
                infos.add(new CurrencyInfo(code, name, d.rateFloat));
            }
        }
        return new TransformedResponse(formatted, infos);
    }
}
