package com.learn.springboot.level06;

import java.time.Instant;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * One consistent error shape for the whole API. Returning the SAME structure for
 * every error makes life easy for the clients consuming your API.
 *
 * @JsonInclude(NON_EMPTY) hides fieldErrors when there aren't any, so a simple
 * 404 doesn't carry an empty map.
 *
 * Example body for a validation failure:
 * {
 *   "timestamp": "2026-05-22T10:00:00Z",
 *   "status": 400,
 *   "error": "Bad Request",
 *   "message": "Validation failed",
 *   "path": "/api/products",
 *   "fieldErrors": { "price": "price must be greater than 0" }
 * }
 */
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record ApiError(
        Instant timestamp,
        int status,
        String error,
        String message,
        String path,
        Map<String, String> fieldErrors
) {
    public static ApiError of(int status, String error, String message, String path) {
        return new ApiError(Instant.now(), status, error, message, path, Map.of());
    }
}
