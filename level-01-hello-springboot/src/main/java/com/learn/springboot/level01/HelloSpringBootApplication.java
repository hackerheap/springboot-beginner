package com.learn.springboot.level01;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

/**
 * LEVEL 1 — Your first Spring Boot application.
 *
 * Everything here is intentionally tiny. The goal is to understand the THREE
 * things that turn a normal Java program into a Spring Boot program:
 *
 *   1) The {@code @SpringBootApplication} annotation on a class.
 *   2) A {@code main} method that calls {@code SpringApplication.run(...)}.
 *   3) Beans — objects that Spring creates and manages for you (see below).
 *
 * Run it from the repo root with:
 *     ./mvnw -pl level-01-hello-springboot spring-boot:run
 *
 * This is a CONSOLE app: it starts, prints, and exits. No web server here —
 * that arrives in Level 2.
 */
@SpringBootApplication   // <-- the "magic" annotation. See the lesson for what it bundles.
public class HelloSpringBootApplication {

    public static void main(String[] args) {
        // This single line boots the entire Spring "application context"
        // (the container that creates and wires your objects together).
        SpringApplication.run(HelloSpringBootApplication.class, args);
    }

    /**
     * A BEAN. A "bean" is just an object that Spring creates and stores in its
     * container so it can hand it to whoever needs it. The @Bean annotation
     * tells Spring: "call this method, and keep the returned object."
     *
     * CommandLineRunner is a special interface: Spring runs every
     * CommandLineRunner bean automatically, once, right after startup. It's the
     * perfect place to "do something" in a non-web app.
     *
     * Notice that Spring INJECTS the Greeter bean into this method for us — we
     * never call `new Greeter()`. That hand-off is "dependency injection",
     * the topic of Level 3.
     */
    @Bean
    CommandLineRunner runner(Greeter greeter) {
        return args -> {
            System.out.println();
            System.out.println("==============================================");
            System.out.println("  " + greeter.greet("Spring Boot learner"));
            System.out.println("  You just ran your first Spring Boot app. 🎉");
            System.out.println("==============================================");
            System.out.println();
            System.out.println("Next: open the lesson at");
            System.out.println("  src/main/resources/static/index.html");
            System.out.println("then move on to Level 2 (REST controllers).");
            System.out.println();
        };
    }
}
