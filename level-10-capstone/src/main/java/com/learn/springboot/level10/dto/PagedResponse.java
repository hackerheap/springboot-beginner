package com.learn.springboot.level10.dto;

import java.util.List;

import org.springframework.data.domain.Page;

/**
 * A clean, stable wrapper for paginated results. We could return Spring's Page
 * directly, but its JSON shape is considered an internal detail (and Boot warns
 * about serializing it). Mapping to our own record gives clients a contract we
 * control.
 */
public record PagedResponse<T>(
        List<T> content,
        int page,
        int size,
        long totalElements,
        int totalPages,
        boolean last
) {
    public static <T> PagedResponse<T> from(Page<T> page) {
        return new PagedResponse<>(
                page.getContent(),
                page.getNumber(),
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages(),
                page.isLast()
        );
    }
}
