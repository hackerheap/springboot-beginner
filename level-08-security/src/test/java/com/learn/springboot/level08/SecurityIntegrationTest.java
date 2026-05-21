package com.learn.springboot.level08;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

/**
 * Security is logic too — test it! These cover the four outcomes that matter:
 * public access, 401 (not authenticated), 403 (authenticated but not allowed),
 * and 200 (allowed).
 */
@SpringBootTest
@AutoConfigureMockMvc
class SecurityIntegrationTest {

    @Autowired
    MockMvc mockMvc;

    @Test
    void publicEndpoint_isOpenToEveryone() throws Exception {
        mockMvc.perform(get("/api/public"))
                .andExpect(status().isOk());
    }

    @Test
    void protectedEndpoint_withoutCredentials_returns401() throws Exception {
        mockMvc.perform(get("/api/me"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void protectedEndpoint_withValidCredentials_returns200() throws Exception {
        mockMvc.perform(get("/api/me").with(httpBasic("user", "password")))
                .andExpect(status().isOk());
    }

    @Test
    void adminEndpoint_asNormalUser_returns403() throws Exception {
        mockMvc.perform(get("/api/admin/dashboard").with(httpBasic("user", "password")))
                .andExpect(status().isForbidden());
    }

    @Test
    void adminEndpoint_asAdmin_returns200() throws Exception {
        mockMvc.perform(get("/api/admin/dashboard").with(httpBasic("admin", "admin")))
                .andExpect(status().isOk());
    }

    @Test
    void methodSecuredEndpoint_asNormalUser_returns403() throws Exception {
        mockMvc.perform(get("/api/reports").with(httpBasic("user", "password")))
                .andExpect(status().isForbidden());
    }
}
