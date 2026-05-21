package com.learn.springboot.level10.web;

import java.net.URI;

import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.learn.springboot.level10.dto.BookRequest;
import com.learn.springboot.level10.dto.BookResponse;
import com.learn.springboot.level10.dto.PagedResponse;
import com.learn.springboot.level10.service.BookService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/books")
@Tag(name = "Books", description = "CRUD for books, with pagination & sorting")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    /**
     * PAGINATION & SORTING for free. Spring resolves a Pageable from query params:
     *   /api/books?page=0&size=5&sort=price,desc
     * @PageableDefault sets the default page size when none is supplied.
     */
    @Operation(summary = "List books (paginated). Try ?page=0&size=5&sort=title,asc")
    @GetMapping
    public PagedResponse<BookResponse> all(@PageableDefault(size = 10) Pageable pageable) {
        return bookService.findAll(pageable);
    }

    @Operation(summary = "Get one book")
    @GetMapping("/{id}")
    public BookResponse byId(@PathVariable Long id) {
        return bookService.findById(id);
    }

    @Operation(summary = "Create a book (must reference an existing authorId)")
    @PostMapping
    public ResponseEntity<BookResponse> create(@Valid @RequestBody BookRequest req) {
        BookResponse created = bookService.create(req);
        return ResponseEntity.created(URI.create("/api/books/" + created.id())).body(created);
    }

    @Operation(summary = "Update a book")
    @PutMapping("/{id}")
    public BookResponse update(@PathVariable Long id, @Valid @RequestBody BookRequest req) {
        return bookService.update(id, req);
    }

    @Operation(summary = "Delete a book")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        bookService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
