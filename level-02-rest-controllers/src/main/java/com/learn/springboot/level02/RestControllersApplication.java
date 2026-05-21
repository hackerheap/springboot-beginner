package com.learn.springboot.level02;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * LEVEL 2 — Your first web application.
 *
 * The only difference from Level 1 is the dependency in pom.xml:
 * by adding spring-boot-starter-web, Spring Boot auto-configures an
 * embedded Tomcat web server. Run this and it STAYS running, listening
 * for HTTP requests on port 8082 (set in application.properties).
 *
 * Run from the repo root:
 *     ./mvnw -pl level-02-rest-controllers spring-boot:run
 *
 * Then open http://localhost:8082/ for the lesson, or hit the API:
 *     http://localhost:8082/api/hello
 *     http://localhost:8082/api/greet/Ada
 *     http://localhost:8082/api/greet?name=Ada&lang=es
 */
@SpringBootApplication
public class RestControllersApplication {
    public static void main(String[] args) {
        SpringApplication.run(RestControllersApplication.class, args);
    }
}
