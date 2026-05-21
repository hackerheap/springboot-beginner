package com.learn.springboot.level03;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * LEVEL 3 — Dependency Injection (DI) and the IoC container, in depth.
 *
 * DI is THE central idea in Spring. Once it clicks, the whole framework makes
 * sense. The rule of thumb: you never write `new` for your collaborators —
 * you declare what you need (usually in a constructor) and Spring supplies it.
 *
 * Run:  ./mvnw -pl level-03-dependency-injection spring-boot:run
 * Then: http://localhost:8083/
 *       http://localhost:8083/api/quote
 *       http://localhost:8083/api/quote/fixed
 *       http://localhost:8083/api/quotes
 */
@SpringBootApplication
public class DependencyInjectionApplication {
    public static void main(String[] args) {
        SpringApplication.run(DependencyInjectionApplication.class, args);
    }
}
