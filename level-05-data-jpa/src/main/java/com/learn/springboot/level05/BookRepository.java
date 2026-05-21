package com.learn.springboot.level05;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/**
 * A REPOSITORY — your gateway to the database.
 *
 * This is an INTERFACE with no implementation, yet it works. By extending
 * JpaRepository&lt;Book, Long&gt; (entity type, id type), you instantly get:
 *
 *   save(book)        findById(id)     findAll()
 *   deleteById(id)    count()          existsById(id)   ...and more
 *
 * Spring Data creates the implementing class for you at startup. You never
 * write `INSERT`/`SELECT` for the basics.
 */
public interface BookRepository extends JpaRepository<Book, Long> {

    /**
     * A DERIVED QUERY. Spring Data PARSES this method name and generates the SQL:
     *   findBy + Author + ContainingIgnoreCase
     *   => WHERE lower(author) LIKE lower('%...%')
     * No implementation needed. The method name IS the query.
     */
    List<Book> findByAuthorContainingIgnoreCase(String author);

    /** Another derived query: WHERE published_year >= ? */
    List<Book> findByPublishedYearGreaterThanEqual(int year);

    /**
     * When method names get unwieldy, write the query yourself with @Query.
     * This uses JPQL (queries over ENTITIES/fields, not table/column names).
     */
    @Query("SELECT b FROM Book b WHERE b.title LIKE %:keyword% OR b.author LIKE %:keyword%")
    List<Book> search(@Param("keyword") String keyword);
}
