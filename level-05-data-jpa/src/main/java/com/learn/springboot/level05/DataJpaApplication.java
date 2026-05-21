package com.learn.springboot.level05;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * LEVEL 5 — Persisting data with Spring Data JPA.
 *
 * So far our data vanished when the app stopped. Now we store it in a real
 * (in-memory) SQL database using JPA. The remarkable part: you write almost no
 * SQL. You describe your data as an @Entity and declare a repository INTERFACE,
 * and Spring Data generates the implementation at runtime.
 *
 * Run:  ./mvnw -pl level-05-data-jpa spring-boot:run
 * Then: http://localhost:8085/            (lesson)
 *       http://localhost:8085/api/books   (the CRUD API)
 *       http://localhost:8085/h2-console  (browse the database! JDBC URL: jdbc:h2:mem:booksdb)
 */
@SpringBootApplication
public class DataJpaApplication {
    public static void main(String[] args) {
        SpringApplication.run(DataJpaApplication.class, args);
    }
}
