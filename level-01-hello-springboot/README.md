# Level 1 — Hello Spring Boot

Your first Spring Boot app: a **console** program (no web server yet).

## Concepts
- What Spring Boot is, starters, auto-configuration
- `@SpringBootApplication` = `@SpringBootConfiguration` + `@EnableAutoConfiguration` + `@ComponentScan`
- `SpringApplication.run()` and the IoC container (application context)
- Your first **bean** (`@Component`) and `CommandLineRunner`

## Run it
From the repository root:
```bash
./mvnw -pl level-01-hello-springboot spring-boot:run      # macOS/Linux
.\mvnw.cmd -pl level-01-hello-springboot spring-boot:run  # Windows
```
It prints a greeting and exits — that's expected for a console app.

## The lesson
Open `src/main/resources/static/index.html` in your browser.

## Files
- `HelloSpringBootApplication.java` — the entry point + a `CommandLineRunner` bean
- `Greeter.java` — a simple `@Component` bean
- `application.properties` — minimal config (web type = none)
