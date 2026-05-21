package com.learn.springboot.level06;

import java.util.List;

import org.springframework.stereotype.Service;

import com.learn.springboot.level06.dto.ProductRequest;
import com.learn.springboot.level06.dto.ProductResponse;

/**
 * The service maps between DTOs and entities, and enforces the "must exist" rule
 * by throwing ResourceNotFoundException. The controller stays clean because all
 * the "what if it's missing?" logic lives here.
 */
@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public List<ProductResponse> findAll() {
        return repository.findAll().stream().map(ProductResponse::from).toList();
    }

    public ProductResponse findById(Long id) {
        Product product = repository.findById(id)
                .orElseThrow(() -> ResourceNotFoundException.product(id));
        return ProductResponse.from(product);
    }

    public ProductResponse create(ProductRequest req) {
        Product product = new Product(req.name(), req.price(), req.quantity());
        return ProductResponse.from(repository.save(product));
    }

    public ProductResponse update(Long id, ProductRequest req) {
        Product product = repository.findById(id)
                .orElseThrow(() -> ResourceNotFoundException.product(id));
        product.setName(req.name());
        product.setPrice(req.price());
        product.setQuantity(req.quantity());
        return ProductResponse.from(repository.save(product));
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw ResourceNotFoundException.product(id);
        }
        repository.deleteById(id);
    }
}
