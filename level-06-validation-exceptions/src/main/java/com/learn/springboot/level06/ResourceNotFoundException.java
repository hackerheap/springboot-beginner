package com.learn.springboot.level06;

/**
 * A custom exception for "the thing you asked for doesn't exist."
 *
 * Throwing a meaningful exception from the service layer is much cleaner than
 * returning nulls or Optionals everywhere. The global handler (see
 * GlobalExceptionHandler) catches this type and turns it into a 404 response.
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }

    public static ResourceNotFoundException product(Long id) {
        return new ResourceNotFoundException("Product " + id + " not found");
    }
}
