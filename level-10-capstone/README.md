# Level 10 — Capstone

A complete, layered bookstore API that combines Levels 1–9. Runs on **port 8090**.

## Concepts
- Entity **relationships**: `@OneToMany` / `@ManyToOne` (Author ↔ Book), cascade, lazy fetch
- **Pagination & sorting** with `Pageable` / `Page` (`?page=&size=&sort=`)
- Layered architecture: web → service → repository → DB
- DTOs, Bean Validation, `@RestControllerAdvice`, `@Transactional`
- OpenAPI/Swagger + Actuator (production-ready)

## Run it
```bash
./mvnw -pl level-10-capstone spring-boot:run
```

## Explore
- Swagger UI:   http://localhost:8090/swagger-ui.html
- Authors:      `GET /api/authors`, `GET /api/authors/{id}`, `GET /api/authors/{id}/books`
- Books:        `GET /api/books?page=0&size=5&sort=title,asc`, plus POST/PUT/DELETE
- Health:       http://localhost:8090/actuator/health
- H2 console:   http://localhost:8090/h2-console  (JDBC `jdbc:h2:mem:bookstore`, user `sa`)

```bash
curl -X POST localhost:8090/api/books -H "Content-Type: application/json" \
  -d "{\"title\":\"New Book\",\"price\":9.99,\"authorId\":1}"
```

## Run the tests
```bash
./mvnw -pl level-10-capstone test
```

## Structure
```
domain/       Author, Book (entities + relationship)
repository/   AuthorRepository, BookRepository (pagination)
dto/          *Request / *Response, PagedResponse
service/      AuthorService, BookService (@Transactional, DTO mapping)
web/          AuthorController, BookController, GlobalExceptionHandler, ApiError
DataSeeder    seeds authors + books at startup
```
