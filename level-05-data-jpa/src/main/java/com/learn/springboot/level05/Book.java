package com.learn.springboot.level05;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

/**
 * An ENTITY — a Java class mapped to a database table.
 *
 * JPA (Java Persistence API) is the standard; Hibernate is the implementation
 * Spring Boot uses under the hood. The annotations below are the bridge between
 * the object world and the relational (table/row/column) world:
 *
 *   @Entity          -> "this class is a table" (table name defaults to BOOK)
 *   @Id              -> the primary key column
 *   @GeneratedValue  -> let the database auto-assign the id (auto-increment)
 *
 * Each field becomes a column automatically; you only annotate when you want to
 * override the defaults (e.g. column name, length, nullability).
 *
 * Note: JPA requires a no-args constructor. We keep getters/setters because
 * Hibernate uses them to read/write field values.
 */
@Entity
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String author;
    private int publishedYear;

    protected Book() {
        // Required by JPA. Keep it; you won't call it yourself.
    }

    public Book(String title, String author, int publishedYear) {
        this.title = title;
        this.author = author;
        this.publishedYear = publishedYear;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public int getPublishedYear() { return publishedYear; }
    public void setPublishedYear(int publishedYear) { this.publishedYear = publishedYear; }
}
