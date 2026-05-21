package com.learn.springboot.level07;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

/**
 * (4) INTEGRATION TEST — exercises the WHOLE application wired together.
 *
 * @SpringBootTest loads the entire Spring context (controllers + services + real
 * repositories + H2). @AutoConfigureMockMvc gives us MockMvc to drive it. Nothing
 * is mocked — a request flows through every layer, just like in production. These
 * are slower, so you write fewer of them, reserved for "does the whole flow work?"
 *
 * This single test also proves the context starts correctly (the classic
 * "contextLoads" smoke test).
 */
@SpringBootTest
@AutoConfigureMockMvc
class TaskIntegrationTest {

    @Autowired
    MockMvc mockMvc;

    @Test
    void createTask_thenItAppearsInTheList() throws Exception {
        // Create a task through the real stack.
        mockMvc.perform(post("/api/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"end-to-end\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title").value("end-to-end"))
                .andExpect(jsonPath("$.id").exists());

        // It should now be returned by the list endpoint.
        mockMvc.perform(get("/api/tasks"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[?(@.title=='end-to-end')]").exists());
    }
}
