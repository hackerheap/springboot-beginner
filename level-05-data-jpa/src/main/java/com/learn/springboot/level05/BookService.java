package com.learn.springboot.level05;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

/**
 * The service layer sits between the controller (web) and the repository (data).
 * It's where business rules live. Right now it mostly delegates, but keeping this
 * layer means the controller never talks to the database directly — a separation
 * that pays off as soon as logic gets non-trivial (you'll see it in Level 10).
 */
@Service
public class BookService {

    private final BookRepository repository;

    public BookService(BookRepository repository) {
        this.repository = repository;
    }

    public List<Book> findAll() {
        return repository.findAll();
    }

    public Optional<Book> findById(Long id) {
        return repository.findById(id);
    }

    public Book create(Book book) {
        // save() inserts when id is null, updates when it isn't.
        return repository.save(book);
    }

    public Optional<Book> update(Long id, Book changes) {
        return repository.findById(id).map(existing -> {
            existing.setTitle(changes.getTitle());
            existing.setAuthor(changes.getAuthor());
            existing.setPublishedYear(changes.getPublishedYear());
            return repository.save(existing);
        });
    }

    public boolean delete(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }

    public List<Book> searchByAuthor(String author) {
        return repository.findByAuthorContainingIgnoreCase(author);
    }
}
