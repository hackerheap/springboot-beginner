package com.learn.springboot.level10;

import java.math.BigDecimal;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.learn.springboot.level10.domain.Author;
import com.learn.springboot.level10.domain.Book;
import com.learn.springboot.level10.repository.AuthorRepository;

/**
 * Seeds a few authors with books so the API and pagination are interesting to try.
 * Because Author cascades to its books, saving the author saves its books too.
 */
@Component
public class DataSeeder implements CommandLineRunner {

    private final AuthorRepository authorRepository;

    public DataSeeder(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    @Override
    public void run(String... args) {
        if (authorRepository.count() > 0) return;

        Author tolkien = new Author("J.R.R. Tolkien", "United Kingdom");
        tolkien.addBook(new Book("The Hobbit", "978-0261103344", new BigDecimal("12.99")));
        tolkien.addBook(new Book("The Fellowship of the Ring", "978-0261103573", new BigDecimal("14.50")));
        tolkien.addBook(new Book("The Two Towers", "978-0261103580", new BigDecimal("14.50")));

        Author leguin = new Author("Ursula K. Le Guin", "United States");
        leguin.addBook(new Book("A Wizard of Earthsea", "978-0547773742", new BigDecimal("11.20")));
        leguin.addBook(new Book("The Left Hand of Darkness", "978-0441478125", new BigDecimal("13.00")));

        Author bloch = new Author("Joshua Bloch", "United States");
        bloch.addBook(new Book("Effective Java", "978-0134685991", new BigDecimal("45.00")));

        authorRepository.save(tolkien);
        authorRepository.save(leguin);
        authorRepository.save(bloch);
    }
}
