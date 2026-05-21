package com.learn.springboot.level10;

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
import org.springframework.transaction.annotation.Transactional;

/**
 * End-to-end tests over the whole capstone: relationships, pagination, validation
 * and error handling all exercised through real HTTP calls.
 *
 * @Transactional on a test class makes Spring ROLL BACK the database after each
 * test method, so tests stay independent — a book created in one test won't leak
 * into another's counts. (The seed data, inserted at startup outside any test
 * transaction, stays put.)
 */
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class CapstoneIntegrationTest {

    @Autowired
    MockMvc mockMvc;

    @Test
    void listAuthors_returnsSeededData() throws Exception {
        mockMvc.perform(get("/api/authors"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").exists())
                .andExpect(jsonPath("$[0].bookCount").exists());
    }

    @Test
    void listBooks_isPaginated() throws Exception {
        mockMvc.perform(get("/api/books?page=0&size=2&sort=title,asc"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content.length()").value(2))
                .andExpect(jsonPath("$.size").value(2))
                .andExpect(jsonPath("$.totalElements").value(6)) // 3 + 2 + 1 seeded
                .andExpect(jsonPath("$.totalPages").value(3));
    }

    @Test
    void getMissingAuthor_returns404WithErrorBody() throws Exception {
        mockMvc.perform(get("/api/authors/9999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.message").value("Author 9999 not found"));
    }

    @Test
    void createBook_withValidData_returns201() throws Exception {
        mockMvc.perform(post("/api/books")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"New Book\",\"isbn\":\"123\",\"price\":9.99,\"authorId\":1}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title").value("New Book"))
                .andExpect(jsonPath("$.authorId").value(1))
                .andExpect(jsonPath("$.authorName").exists());
    }

    @Test
    void createBook_withInvalidData_returns400WithFieldErrors() throws Exception {
        mockMvc.perform(post("/api/books")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"\",\"price\":-1,\"authorId\":1}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.fieldErrors.title").exists())
                .andExpect(jsonPath("$.fieldErrors.price").exists());
    }

    @Test
    void createBook_withUnknownAuthor_returns404() throws Exception {
        mockMvc.perform(post("/api/books")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"Orphan\",\"price\":5.00,\"authorId\":9999}"))
                .andExpect(status().isNotFound());
    }
}
