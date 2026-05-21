package com.learn.springboot.level06.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * The REQUEST DTO — the shape of data a client is allowed to SEND.
 *
 * The validation annotations declare the rules. When a controller method marks
 * this with @Valid, Spring checks every rule BEFORE your code runs. If anything
 * fails, Spring throws MethodArgumentNotValidException — which our global handler
 * converts into a tidy 400 response listing each problem.
 *
 * Putting validation here (not on the entity) keeps the rules close to the API
 * contract, and keeps clients from ever seeing or setting the database id.
 */
public record ProductRequest(

        @NotBlank(message = "name is required")
        @Size(max = 100, message = "name must be at most 100 characters")
        String name,

        @NotNull(message = "price is required")
        @DecimalMin(value = "0.0", inclusive = false, message = "price must be greater than 0")
        BigDecimal price,

        @Min(value = 0, message = "quantity cannot be negative")
        int quantity
) { }
