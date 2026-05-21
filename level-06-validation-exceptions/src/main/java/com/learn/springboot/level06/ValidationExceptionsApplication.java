package com.learn.springboot.level06;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * LEVEL 6 — Validation & exception handling.
 *
 * A real API must defend itself against bad input and fail GRACEFULLY. Two new
 * habits arrive here:
 *
 *  1) DTOs — separate "request/response" objects from your entities, so the web
 *     layer and the database layer can evolve independently (and you never leak
 *     your table structure to clients).
 *
 *  2) Centralised error handling — one @RestControllerAdvice turns exceptions
 *     into clean, consistent JSON error bodies with the right status codes.
 *
 * Run:  ./mvnw -pl level-06-validation-exceptions spring-boot:run
 * Then: http://localhost:8086/  and  http://localhost:8086/api/products
 */
@SpringBootApplication
public class ValidationExceptionsApplication {
    public static void main(String[] args) {
        SpringApplication.run(ValidationExceptionsApplication.class, args);
    }
}
