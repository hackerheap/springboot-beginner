package com.learn.springboot.level09;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

/**
 * Verifies the context boots AND that Actuator + our custom HealthIndicator
 * report a healthy status.
 */
@SpringBootTest
@AutoConfigureMockMvc
class ActuatorHealthTest {

    @Autowired
    MockMvc mockMvc;

    @Test
    void health_isUp() throws Exception {
        mockMvc.perform(get("/actuator/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("UP"));
    }

    @Test
    void priceEndpoint_returnsAPrice() throws Exception {
        mockMvc.perform(get("/api/price/ACME"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.symbol").value("ACME"))
                .andExpect(jsonPath("$.price").exists());
    }
}
