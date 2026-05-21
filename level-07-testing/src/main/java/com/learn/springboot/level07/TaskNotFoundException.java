package com.learn.springboot.level07;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * @ResponseStatus is the SIMPLE way to map an exception to an HTTP status: when
 * this is thrown and not otherwise handled, Spring returns 404. (Level 6's
 * @RestControllerAdvice is the more powerful way when you need a custom body.)
 */
@ResponseStatus(HttpStatus.NOT_FOUND)
public class TaskNotFoundException extends RuntimeException {
    public TaskNotFoundException(Long id) {
        super("Task " + id + " not found");
    }
}
