# Level 5 — Data with Spring Data JPA

A full CRUD REST API backed by a database. Runs on **port 8085**.

## Concepts
- ORM / JPA / Hibernate, and the H2 in-memory database
- `@Entity`, `@Id`, `@GeneratedValue`
- `JpaRepository` → free CRUD; derived queries; `@Query` (JPQL)
- Controller → Service → Repository layering
- Correct HTTP status codes with `ResponseEntity` (200/201/204/404)

## Run it
```bash
./mvnw -pl level-05-data-jpa spring-boot:run
```

## Try it
- `GET    /api/books`
- `GET    /api/books/{id}`
- `GET    /api/books/search?author=tolk`
- `POST   /api/books`        body: `{"title":"...","author":"...","publishedYear":1999}`
- `PUT    /api/books/{id}`
- `DELETE /api/books/{id}`
- H2 console: http://localhost:8085/h2-console  (JDBC URL `jdbc:h2:mem:booksdb`, user `sa`, no password)

## Files
- `Book` — the `@Entity`
- `BookRepository` — `JpaRepository` + derived queries + `@Query`
- `BookService` — business layer
- `BookController` — CRUD endpoints
- `DataSeeder` — seeds sample books at startup
