package com.example.coindesk.currency;

import com.example.coindesk.entity.Currency;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.nio.charset.StandardCharsets;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class CurrencyCrudApiTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void beforeQueryAll() throws Exception {
        System.out.println("================ before ================");
        queryCurrency();
        System.out.println("================ end before ================");
    }

    @AfterEach
    void afterQueryAll() throws Exception {
        System.out.println("================ after ================");
        queryCurrency();
        System.out.println("================ end after ================");
    }

    @Test
    void queryByCode() throws Exception {
        getData("/api/currencies/USD");
    }

    @Test
    void insert() throws Exception {
        Currency twd = new Currency("TWD", "新台幣");
        postData("/api/currencies", twd);
    }

    @Test
    void update() throws Exception {
        Currency twd = new Currency("TWD", "新台幣");
        postData("/api/currencies", twd);
        Currency twd2 = new Currency("TWD", "新台幣2");
        putData("/api/currencies/TWD", twd2);
    }

    @Test
    void del() throws Exception {
        Currency twd = new Currency("TWD", "新台幣");
        postData("/api/currencies", twd);
        queryCurrency();
        mockMvc.perform(delete("/api/currencies/TWD"));
    }

    private String getContent(MvcResult mvcResult) throws Exception {
        return mvcResult.getResponse().getContentAsString(StandardCharsets.UTF_8);
    }

    private String convertObjectToJson(Object jsonObject) throws JsonProcessingException {
        return objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(jsonObject);
    }

    private void queryCurrency() throws Exception {
        show(getData("/api/currencies"));
    }

    private MvcResult getData(String url) throws Exception {
        return mockMvc.perform(get(url)).andExpect(status().isOk()).andReturn();
    }

    private MvcResult postData(String url, Object data) throws Exception {
        return mockMvc.perform(post(url)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(data)))
                .andExpect(status().isOk())
                .andReturn();
    }

    private MvcResult putData(String url, Object data) throws Exception {
        return mockMvc.perform(put(url)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(data)))
                .andExpect(status().isOk())
                .andReturn();
    }

    private void show(MvcResult result) throws Exception {
        Object jsonObject = objectMapper.readValue(getContent(result), Object.class);
        System.out.println();
        System.out.println(convertObjectToJson(jsonObject));
        System.out.println();
    }
}
