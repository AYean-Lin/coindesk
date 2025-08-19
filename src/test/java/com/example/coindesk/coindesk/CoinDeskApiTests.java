package com.example.coindesk.coindesk;

import com.example.coindesk.service.CoinDeskService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
public class CoinDeskApiTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private CoinDeskService coinDeskService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void raw() throws Exception {
        System.out.println("===== /api/coindesk/raw response =====");
        System.out.println(convertObjectToJson(coinDeskService.fetchRaw()));
        System.out.println("==========================================");
    }

    @Test
    void transform() throws Exception {
        System.out.println("===== /api/coindesk/transform response =====");
        System.out.println(convertObjectToJson(coinDeskService.transform()));
        System.out.println("==========================================");
    }

    private String convertObjectToJson(Object jsonObject) throws JsonProcessingException {
        return objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(jsonObject);
    }
}
