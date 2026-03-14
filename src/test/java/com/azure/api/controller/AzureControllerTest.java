package com.azure.api.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(AzureController.class)
class AzureControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void helloAzure_returnsHelloAzureWorld() throws Exception {
        mockMvc.perform(get("/api/azure/hello"))
                .andExpect(status().isOk())
                .andExpect(content().string("Hello Azure World"));
    }
}
