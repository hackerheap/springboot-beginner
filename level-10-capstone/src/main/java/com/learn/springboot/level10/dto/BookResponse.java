package com.learn.springboot.level10.dto;

import java.math.BigDecimal;

import com.learn.springboot.level10.domain.Book;

/**
 * Notice we flatten the relationship for the client: instead of nesting the whole
 * Author object (which risks lazy-loading issues and over-fetching), we expose
 * just authorId + authorName. DTOs let you shape responses exactly as the API
 * should look, independent of the database model.
 */
public record BookResponse(
        Long id,
        String title,
        String isbn,
        BigDecimal price,
        Long authorId,
        String authorName
) {
    public static BookResponse from(Book b) {
        return new BookResponse(
                b.getId(),
                b.getTitle(),
                b.getIsbn(),
                b.getPrice(),
                b.getAuthor() != null ? b.getAuthor().getId() : null,
                b.getAuthor() != null ? b.getAuthor().getName() : null
        );
    }
}
