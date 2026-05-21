# Level 6 — Validation & Exception Handling

Defensive, professional APIs. Runs on **port 8086**.

## Concepts
- DTOs (request/response) vs entities — never expose your tables
- Bean Validation: `@NotBlank`, `@Size`, `@Min`, `@DecimalMin` + `@Valid`
- Custom exceptions (`ResourceNotFoundException`)
- Global handling with `@RestControllerAdvice` + `@ExceptionHandler`
- One consistent error response shape (`ApiError`)

## Run it
```bash
./mvnw -pl level-06-validation-exceptions spring-boot:run
```

## Try it (and trigger errors on purpose)
```bash
# valid -> 201
curl -X POST localhost:8086/api/products -H "Content-Type: application/json" \
  -d "{\"name\":\"Webcam\",\"price\":59.99,\"quantity\":10}"

# invalid -> 400 with fieldErrors
curl -X POST localhost:8086/api/products -H "Content-Type: application/json" \
  -d "{\"name\":\"\",\"price\":-5,\"quantity\":-1}"

# not found -> 404
curl localhost:8086/api/products/9999
```

## Files
- `dto/ProductRequest` (validated) and `dto/ProductResponse`
- `Product` entity, `ProductRepository`, `ProductService`, `ProductController`
- `ResourceNotFoundException`, `ApiError`, `GlobalExceptionHandler`
