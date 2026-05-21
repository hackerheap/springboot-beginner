package com.learn.springboot.level05;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * Seeds a few books at startup so the API isn't empty when you first try it.
 * (In Level 10 you'll see a cleaner way to seed: SQL migration files.)
 */
@Component
public class DataSeeder implements CommandLineRunner {

    private final BookRepository repository;

    public DataSeeder(BookRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return; // already seeded
        }
        repository.save(new Book("The Hobbit", "J.R.R. Tolkien", 1937));
        repository.save(new Book("Clean Code", "Robert C. Martin", 2008));
        repository.save(new Book("The Pragmatic Programmer", "Andrew Hunt", 1999));
        repository.save(new Book("Effective Java", "Joshua Bloch", 2018));
    }
}
