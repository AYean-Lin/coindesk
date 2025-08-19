package com.example.coindesk.controller;

import com.example.coindesk.dto.response.CoinDeskResponse;
import com.example.coindesk.dto.response.TransformedResponse;
import com.example.coindesk.service.CoinDeskService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
public class CoinDeskController {

    private final CoinDeskService service;

    @GetMapping("/api/coindesk/raw")
    public CoinDeskResponse raw() {
        return service.fetchRaw();
    }

    @GetMapping("/api/coindesk/transform")
    public TransformedResponse transform() {
        return service.transform();
    }
}
