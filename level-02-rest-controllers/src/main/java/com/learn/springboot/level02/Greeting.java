package com.learn.springboot.level02;

import java.time.Instant;

/**
 * A simple data carrier. Using a Java <strong>record</strong> (Java 16+) gives us
 * an immutable class with a constructor, getters, equals/hashCode and toString
 * for free — perfect for request/response objects.
 *
 * When a controller method returns this object, Spring Boot uses the Jackson
 * library to automatically convert it into JSON, e.g.:
 *
 *   { "message": "Hello, Ada!", "language": "en", "at": "2026-05-22T10:15:30Z" }
 *
 * You write Java; the client receives JSON. No manual serialization needed.
 */
public record Greeting(String message, String language, Instant at) {

    public static Greeting of(String message, String language) {
        return new Greeting(message, language, Instant.now());
    }
}
