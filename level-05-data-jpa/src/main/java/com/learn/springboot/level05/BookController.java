package com.learn.springboot.level05;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * A full CRUD REST API for Books.
 *
 * Notice ResponseEntity: it lets us control the HTTP STATUS CODE, not just the
 * body. Good REST APIs use status codes correctly:
 *   200 OK, 201 Created, 204 No Content, 404 Not Found, ...
 *
 * (Input validation and prettier error bodies come in Level 6.)
 */
@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService service;

    public BookController(BookService service) {
        this.service = service;
    }

    // GET /api/books  -> 200 with the list
    @GetMapping
    public List<Book> all() {
        return service.findAll();
    }

    // GET /api/books/{id} -> 200 with the book, or 404 if it doesn't exist.
    // ResponseEntity.of(Optional) does exactly that for us.
    @GetMapping("/{id}")
    public ResponseEntity<Book> byId(@PathVariable Long id) {
        return ResponseEntity.of(service.findById(id));
    }

    // GET /api/books/search?author=tolk
    @GetMapping("/search")
    public List<Book> search(@RequestParam String author) {
        return service.searchByAuthor(author);
    }

    // POST /api/books -> 201 Created, with a Location header pointing at the new resource.
    @PostMapping
    public ResponseEntity<Book> create(@RequestBody Book book) {
        Book saved = service.create(book);
        URI location = URI.create("/api/books/" + saved.getId());
        return ResponseEntity.created(location).body(saved);
    }

    // PUT /api/books/{id} -> 200 with updated book, or 404 if not found.
    @PutMapping("/{id}")
    public ResponseEntity<Book> update(@PathVariable Long id, @RequestBody Book book) {
        return ResponseEntity.of(service.update(id, book));
    }

    // DELETE /api/books/{id} -> 204 No Content, or 404 if not found.
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        return service.delete(id)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }
}
