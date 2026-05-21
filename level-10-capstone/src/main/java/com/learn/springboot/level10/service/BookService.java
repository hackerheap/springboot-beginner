package com.learn.springboot.level10.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.learn.springboot.level10.domain.Author;
import com.learn.springboot.level10.domain.Book;
import com.learn.springboot.level10.dto.BookRequest;
import com.learn.springboot.level10.dto.BookResponse;
import com.learn.springboot.level10.dto.PagedResponse;
import com.learn.springboot.level10.exception.ResourceNotFoundException;
import com.learn.springboot.level10.repository.AuthorRepository;
import com.learn.springboot.level10.repository.BookRepository;

@Service
@Transactional
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    public BookService(BookRepository bookRepository, AuthorRepository authorRepository) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
    }

    /** Paginated list. The Pageable comes straight from the request's page/size/sort params. */
    @Transactional(readOnly = true)
    public PagedResponse<BookResponse> findAll(Pageable pageable) {
        Page<BookResponse> page = bookRepository.findAll(pageable).map(BookResponse::from);
        return PagedResponse.from(page);
    }

    @Transactional(readOnly = true)
    public PagedResponse<BookResponse> findByAuthor(Long authorId, Pageable pageable) {
        if (!authorRepository.existsById(authorId)) {
            throw new ResourceNotFoundException("Author", authorId);
        }
        Page<BookResponse> page = bookRepository.findByAuthorId(authorId, pageable).map(BookResponse::from);
        return PagedResponse.from(page);
    }

    @Transactional(readOnly = true)
    public BookResponse findById(Long id) {
        return BookResponse.from(getOrThrow(id));
    }

    public BookResponse create(BookRequest req) {
        Author author = authorRepository.findById(req.authorId())
                .orElseThrow(() -> new ResourceNotFoundException("Author", req.authorId()));

        Book book = new Book(req.title(), req.isbn(), req.price());
        book.setAuthor(author);
        return BookResponse.from(bookRepository.save(book));
    }

    public BookResponse update(Long id, BookRequest req) {
        Book book = getOrThrow(id);
        Author author = authorRepository.findById(req.authorId())
                .orElseThrow(() -> new ResourceNotFoundException("Author", req.authorId()));

        book.setTitle(req.title());
        book.setIsbn(req.isbn());
        book.setPrice(req.price());
        book.setAuthor(author);
        return BookResponse.from(bookRepository.save(book));
    }

    public void delete(Long id) {
        bookRepository.delete(getOrThrow(id));
    }

    private Book getOrThrow(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book", id));
    }
}
