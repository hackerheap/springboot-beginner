package com.learn.springboot.level06;

import java.math.BigDecimal;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    private final ProductRepository repository;

    public DataSeeder(ProductRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) return;
        repository.save(new Product("Mechanical Keyboard", new BigDecimal("89.99"), 25));
        repository.save(new Product("Wireless Mouse", new BigDecimal("39.50"), 60));
        repository.save(new Product("27\" Monitor", new BigDecimal("249.00"), 12));
    }
}
