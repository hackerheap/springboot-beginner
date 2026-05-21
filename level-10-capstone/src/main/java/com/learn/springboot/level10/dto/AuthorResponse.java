package com.learn.springboot.level10.dto;

import com.learn.springboot.level10.domain.Author;

public record AuthorResponse(Long id, String name, String country, int bookCount) {

    public static AuthorResponse from(Author a) {
        return new AuthorResponse(a.getId(), a.getName(), a.getCountry(), a.getBooks().size());
    }
}
