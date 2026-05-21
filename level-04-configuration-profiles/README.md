# Level 4 — Configuration & Profiles

Externalised configuration. Runs on **port 8084**.

## Concepts
- `application.yml` vs `application.properties`
- Reading config: `@ConfigurationProperties`, `@Value`, `Environment`
- Profiles: `application-dev.yml`, `application-prod.yml`, `spring.profiles.active`
- `@Profile` beans (different beans per environment)
- Property precedence (command line > env vars > profile file > base file > defaults)

## Run it
```bash
# default (dev) profile
./mvnw -pl level-04-configuration-profiles spring-boot:run

# prod profile
./mvnw -pl level-04-configuration-profiles spring-boot:run -Dspring-boot.run.profiles=prod
```

## Try it
- `GET http://localhost:8084/api/config` — compare the JSON across dev vs prod runs.

## Files
- `AppProperties` — `@ConfigurationProperties(prefix="app")`
- `application.yml` / `application-dev.yml` / `application-prod.yml`
- `DataSourceInfo` + `Dev`/`Prod` impls — `@Profile` beans
- `ConfigController` — shows all three reading styles
