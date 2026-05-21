package com.learn.springboot.level10;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * LEVEL 10 — CAPSTONE.
 *
 * This is a complete, well-structured REST application that brings together
 * everything from Levels 1–9:
 *
 *   • Layered architecture        (web -> service -> repository)   [L3, L5]
 *   • Entity RELATIONSHIPS         (Author 1 --- * Book)            [new!]
 *   • DTOs in and out             (never expose entities)          [L6]
 *   • Bean Validation             (@Valid)                          [L6]
 *   • Centralised error handling  (@RestControllerAdvice)           [L6]
 *   • PAGINATION & sorting         (Pageable / Page)                [new!]
 *   • Configuration & profiles    (application.yml)                 [L4]
 *   • OpenAPI docs + Actuator     (production-ready)                [L9]
 *
 * Domain: a tiny bookstore. Authors have many Books; each Book has one Author.
 *
 * Run:  ./mvnw -pl level-10-capstone spring-boot:run    (port 8090)
 * Then: http://localhost:8090/swagger-ui.html
 */
@SpringBootApplication
public class CapstoneApplication {
    public static void main(String[] args) {
        SpringApplication.run(CapstoneApplication.class, args);
    }
}
