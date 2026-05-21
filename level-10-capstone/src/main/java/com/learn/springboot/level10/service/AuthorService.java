package com.learn.springboot.level10.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.learn.springboot.level10.domain.Author;
import com.learn.springboot.level10.dto.AuthorRequest;
import com.learn.springboot.level10.dto.AuthorResponse;
import com.learn.springboot.level10.exception.ResourceNotFoundException;
import com.learn.springboot.level10.repository.AuthorRepository;

/**
 * @Transactional matters here: it keeps the DB session open for the whole method,
 * so mapping an Author to a DTO (which touches the lazy 'books' collection for the
 * count) works without a LazyInitializationException. Read methods are marked
 * read-only as a small optimisation hint.
 */
@Service
@Transactional
public class AuthorService {

    private final AuthorRepository repository;

    public AuthorService(AuthorRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<AuthorResponse> findAll() {
        return repository.findAll().stream().map(AuthorResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public AuthorResponse findById(Long id) {
        return AuthorResponse.from(getOrThrow(id));
    }

    public AuthorResponse create(AuthorRequest req) {
        Author author = new Author(req.name(), req.country());
        return AuthorResponse.from(repository.save(author));
    }

    public AuthorResponse update(Long id, AuthorRequest req) {
        Author author = getOrThrow(id);
        author.setName(req.name());
        author.setCountry(req.country());
        return AuthorResponse.from(repository.save(author));
    }

    public void delete(Long id) {
        Author author = getOrThrow(id);
        repository.delete(author); // cascades to the author's books
    }

    /** Shared "find or 404" used by the methods above. */
    public Author getOrThrow(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Author", id));
    }
}
