# Level 9 — Production-Ready

Operational features for real services. Runs on **port 8089**.

## Concepts
- **Actuator**: `/actuator/health`, `/info`, `/metrics`, `/loggers`, custom `HealthIndicator`
- **OpenAPI/Swagger UI**: auto-generated interactive docs (`/swagger-ui.html`)
- **Caching**: `@EnableCaching` + `@Cacheable`
- **Scheduling**: `@EnableScheduling` + `@Scheduled`
- **Async**: `@EnableAsync` + `@Async` + `CompletableFuture`
- SLF4J logging habits

## Run it
```bash
./mvnw -pl level-09-production-ready spring-boot:run
```

## Explore
- Swagger UI:  http://localhost:8089/swagger-ui.html
- Health:      http://localhost:8089/actuator/health   (includes a custom indicator)
- Metrics:     http://localhost:8089/actuator/metrics
- Info:        http://localhost:8089/actuator/info
- Caching:     `curl localhost:8089/api/price/ACME` twice — second is instant
- Async:       `curl localhost:8089/api/report`
- Heartbeat:   watch the terminal every 15s

## Run the tests
```bash
./mvnw -pl level-09-production-ready test
```

## Files
- `PriceService` (`@Cacheable`), `ReportService` (`@Async`), `HeartbeatTask` (`@Scheduled`)
- `AppHealthIndicator` (custom Actuator health), `DemoController` (OpenAPI annotations)
