package com.learn.springboot.level10.web;

import java.net.URI;
import java.util.List;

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

import com.learn.springboot.level10.dto.AuthorRequest;
import com.learn.springboot.level10.dto.AuthorResponse;
import com.learn.springboot.level10.dto.BookResponse;
import com.learn.springboot.level10.dto.PagedResponse;
import com.learn.springboot.level10.service.AuthorService;
import com.learn.springboot.level10.service.BookService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/authors")
@Tag(name = "Authors", description = "Manage authors and list their books")
public class AuthorController {

    private final AuthorService authorService;
    private final BookService bookService;

    public AuthorController(AuthorService authorService, BookService bookService) {
        this.authorService = authorService;
        this.bookService = bookService;
    }

    @Operation(summary = "List all authors")
    @GetMapping
    public List<AuthorResponse> all() {
        return authorService.findAll();
    }

    @Operation(summary = "Get one author")
    @GetMapping("/{id}")
    public AuthorResponse byId(@PathVariable Long id) {
        return authorService.findById(id);
    }

    @Operation(summary = "List one author's books (paginated)")
    @GetMapping("/{id}/books")
    public PagedResponse<BookResponse> books(@PathVariable Long id,
                                             @PageableDefault(size = 10) Pageable pageable) {
        return bookService.findByAuthor(id, pageable);
    }

    @Operation(summary = "Create an author")
    @PostMapping
    public ResponseEntity<AuthorResponse> create(@Valid @RequestBody AuthorRequest req) {
        AuthorResponse created = authorService.create(req);
        return ResponseEntity.created(URI.create("/api/authors/" + created.id())).body(created);
    }

    @Operation(summary = "Update an author")
    @PutMapping("/{id}")
    public AuthorResponse update(@PathVariable Long id, @Valid @RequestBody AuthorRequest req) {
        return authorService.update(id, req);
    }

    @Operation(summary = "Delete an author (and their books)")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        authorService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
