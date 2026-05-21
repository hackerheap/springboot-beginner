package com.learn.springboot.level10.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AuthorRequest(
        @NotBlank(message = "name is required")
        @Size(max = 120)
        String name,

        @Size(max = 60)
        String country
) { }
