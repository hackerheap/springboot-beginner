package com.learn.springboot.level07;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

/**
 * (2) WEB SLICE TEST — tests the controller layer only.
 *
 * @WebMvcTest(TaskController.class) starts a SLICE of Spring: just the web layer
 * (controllers, JSON conversion, MockMvc) — NO database, NO services. The service
 * is replaced with a @MockBean so we can test the HTTP behaviour in isolation:
 * routing, status codes, JSON serialization, error mapping.
 *
 * MockMvc lets us send fake HTTP requests without starting a real server (fast).
 */
@WebMvcTest(TaskController.class)
class TaskControllerTest {

    @Autowired
    MockMvc mockMvc;

    @MockBean
    TaskService service; // a fake injected into the controller

    @Test
    void getAll_returnsJsonArray() throws Exception {
        Task t = new Task("Read book");
        t.setId(1L);
        when(service.findAll()).thenReturn(List.of(t));

        mockMvc.perform(get("/api/tasks"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].title").value("Read book"))
                .andExpect(jsonPath("$[0].done").value(false));
    }

    @Test
    void getById_whenMissing_returns404() throws Exception {
        when(service.findById(99L)).thenThrow(new TaskNotFoundException(99L));

        mockMvc.perform(get("/api/tasks/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    void create_returns201WithBody() throws Exception {
        Task created = new Task("New task");
        created.setId(5L);
        when(service.create(anyString())).thenReturn(created);

        mockMvc.perform(post("/api/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"New task\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(5))
                .andExpect(jsonPath("$.title").value("New task"));
    }
}
