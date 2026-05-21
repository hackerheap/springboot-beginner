package com.learn.springboot.level10.exception;

public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String type, Long id) {
        super(type + " " + id + " not found");
    }
}
