package com.learn.springboot.level06;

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
import org.springframework.web.bind.annotation.RestController;

import com.learn.springboot.level06.dto.ProductRequest;
import com.learn.springboot.level06.dto.ProductResponse;

import jakarta.validation.Valid;

/**
 * The controller is now tiny and declarative:
 *
 *  - @Valid on the @RequestBody triggers Bean Validation before the method body
 *    runs. Invalid input never reaches your logic — it short-circuits to a 400.
 *
 *  - It accepts ProductRequest (validated input) and returns ProductResponse
 *    (curated output). The entity stays hidden.
 *
 *  - There's no try/catch for "not found": the service throws, and the global
 *    @RestControllerAdvice handles it. Controllers describe the happy path.
 */
@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @GetMapping
    public List<ProductResponse> all() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ProductResponse byId(@PathVariable Long id) {
        return service.findById(id); // throws -> 404 via the advice
    }

    @PostMapping
    public ResponseEntity<ProductResponse> create(@Valid @RequestBody ProductRequest req) {
        ProductResponse created = service.create(req);
        return ResponseEntity.created(URI.create("/api/products/" + created.id())).body(created);
    }

    @PutMapping("/{id}")
    public ProductResponse update(@PathVariable Long id, @Valid @RequestBody ProductRequest req) {
        return service.update(id, req);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
