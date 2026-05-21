package com.learn.springboot.level06;

import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.servlet.http.HttpServletRequest;

/**
 * GLOBAL exception handling — the single most important pattern for clean APIs.
 *
 * @RestControllerAdvice makes this class apply to EVERY controller. Each
 * @ExceptionHandler method catches one exception type and turns it into a proper
 * HTTP response. Benefits:
 *   - controllers stay free of try/catch noise
 *   - every error has the same JSON shape and a correct status code
 *   - one place to change error behaviour for the whole app
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /** Our "not found" exception -> 404. */
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiError> handleNotFound(ResourceNotFoundException ex, HttpServletRequest req) {
        ApiError body = ApiError.of(404, "Not Found", ex.getMessage(), req.getRequestURI());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);
    }

    /**
     * Thrown automatically when an @Valid @RequestBody fails validation.
     * We collect every field error into a map so the client sees ALL problems at once.
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError> handleValidation(MethodArgumentNotValidException ex, HttpServletRequest req) {
        Map<String, String> fieldErrors = new LinkedHashMap<>();
        for (FieldError fe : ex.getBindingResult().getFieldErrors()) {
            fieldErrors.put(fe.getField(), fe.getDefaultMessage());
        }
        ApiError body = new ApiError(Instant.now(), 400, "Bad Request",
                "Validation failed", req.getRequestURI(), fieldErrors);
        return ResponseEntity.badRequest().body(body);
    }

    /** A safety net: anything unexpected becomes a clean 500 instead of a stack-trace dump. */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> handleGeneric(Exception ex, HttpServletRequest req) {
        ApiError body = ApiError.of(500, "Internal Server Error",
                ex.getMessage(), req.getRequestURI());
        return ResponseEntity.internalServerError().body(body);
    }
}
