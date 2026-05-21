package com.learn.springboot.level10.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.learn.springboot.level10.domain.Book;

public interface BookRepository extends JpaRepository<Book, Long> {

    /**
     * Spring Data supports pagination automatically: pass a Pageable, get back a
     * Page (the slice of rows + total count + page metadata). This derived query
     * finds the books for one author, one page at a time.
     */
    Page<Book> findByAuthorId(Long authorId, Pageable pageable);
}
