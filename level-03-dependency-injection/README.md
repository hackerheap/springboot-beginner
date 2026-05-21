# Level 3 — Dependency Injection

The core idea of Spring. Runs on **port 8083**.

## Concepts
- What DI/IoC is and why it beats `new`
- Stereotypes: `@Component`, `@Service`, `@Repository`, `@Controller`
- Constructor injection (preferred) vs field/setter injection
- `@Configuration` + `@Bean` for objects you don't own
- Multiple beans of one type: `@Primary` and `@Qualifier`
- Bean scope (singleton by default)

## Run it
```bash
./mvnw -pl level-03-dependency-injection spring-boot:run
```

## Try it
- `GET /api/quote`        → random quote (the `@Primary` service)
- `GET /api/quote/fixed`  → the `@Qualifier("fixed")` service
- `GET /api/quotes`       → all quotes

## Files
- `QuoteService` — the interface
- `RandomQuoteService` (`@Primary`) and `FixedQuoteService` (`@Service("fixed")`)
- `AppConfig` — a `@Bean` for `java.util.Random`
- `QuoteController` — constructor injection + `@Qualifier`
