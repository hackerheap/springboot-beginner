package com.learn.springboot.level07;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * LEVEL 7 — Testing.
 *
 * Tests are how you ship with confidence. The real lesson of this level is in
 * the src/test folder — open those files! This app is a tiny Task (to-do) API
 * that exists purely to be tested four different ways:
 *
 *   1) Unit test       (TaskServiceTest)        - fast, no Spring, Mockito mocks
 *   2) Web slice       (TaskControllerTest)      - @WebMvcTest + MockMvc
 *   3) Data slice      (TaskRepositoryTest)      - @DataJpaTest + real H2
 *   4) Integration     (TaskIntegrationTest)     - @SpringBootTest, whole app
 *
 * Run the app:   ./mvnw -pl level-07-testing spring-boot:run    (port 8087)
 * Run the TESTS: ./mvnw -pl level-07-testing test
 */
@SpringBootApplication
public class TestingApplication {
    public static void main(String[] args) {
        SpringApplication.run(TestingApplication.class, args);
    }
}
