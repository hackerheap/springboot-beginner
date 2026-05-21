# Spring Boot — From Zero to 7/10 (Levels 1 → 10)

A hands-on course that takes you from *"I have never written Spring Boot"* to a solid,
employable **~7/10** level. Each level is a **complete, runnable Spring Boot application**
that introduces a few new ideas on top of the previous level, plus an **HTML lesson**
that explains the concepts in plain language.

> **No prior Spring knowledge needed.** Basic Java (classes, methods, interfaces) is enough.

---

## How this repository is organised

This is a **Maven multi-module** project. The root `pom.xml` is the "parent" that ties
everything together; each `level-XX-*` folder is an independent Spring Boot app.

```
springboot-course/
├── pom.xml                      <- parent (lists all modules)
├── mvnw / mvnw.cmd              <- Maven wrapper (no need to install Maven!)
├── index.html                   <- COURSE HOMEPAGE — open this first 🎓
├── level-01-hello-springboot/
│   ├── pom.xml
│   ├── src/main/java/...        <- the code for this level
│   └── src/main/resources/static/index.html   <- the LESSON for this level
├── level-02-rest-controllers/
├── ...
└── level-10-capstone/
```

Every level contains:
- **`src/main/resources/static/index.html`** — the lesson. Open it in a browser, or
  (for web levels) run the app and visit `http://localhost:PORT/`.
- **`README.md`** — a quick cheat-sheet and run instructions.
- **Working Java code** you can read, run, and break.

---

## The curriculum at a glance

| Level | Topic | You will learn |
|------:|-------|----------------|
| 1  | Hello Spring Boot       | What Spring Boot is, `@SpringBootApplication`, starters, the IoC container, `CommandLineRunner` |
| 2  | REST Controllers        | `@RestController`, GET/POST, path variables, query params, returning JSON |
| 3  | Dependency Injection    | Beans, `@Service`/`@Component`, constructor injection, `@Configuration`/`@Bean` |
| 4  | Configuration & Profiles| `application.yml`, `@Value`, `@ConfigurationProperties`, dev/prod profiles |
| 5  | Data with Spring Data JPA| `@Entity`, `JpaRepository`, the H2 database, a full CRUD API |
| 6  | Validation & Errors     | Bean Validation, DTOs, `@ControllerAdvice`, clean error responses |
| 7  | Testing                 | JUnit 5, Mockito, `@WebMvcTest`, `@DataJpaTest`, `@SpringBootTest`, MockMvc |
| 8  | Security                | Spring Security, password hashing, roles, method security (+ JWT explained) |
| 9  | Production-ready        | Actuator, Swagger/OpenAPI, caching, scheduling, async, logging |
| 10 | Capstone                | Entity relationships, pagination, layered architecture — everything together |

**By the end of Level 10** you will have built a real, layered REST application and will
understand the tools that show up in almost every professional Spring Boot codebase.

---

## Prerequisites

- **Java 17+** — check with `java -version`
- That's it. The included **Maven wrapper** downloads Maven for you.

---

## How to run a level

Pick a level folder and run its app. Using the wrapper from the **repository root**:

```bash
# Windows (PowerShell / cmd)
.\mvnw.cmd -pl level-02-rest-controllers spring-boot:run

# macOS / Linux
./mvnw -pl level-02-rest-controllers spring-boot:run
```

- `-pl` means "project list" — build/run only that one module.
- Level 1 is a console app (it prints and exits). Levels 2–10 are web apps.
- Each web level runs on its own port so you can tell them apart:
  **Level N → port 808N** (Level 2 → 8082 … Level 10 → 8090).

Open the lesson for a level in your browser, e.g.:
`level-05-data-jpa/src/main/resources/static/index.html`
(or, while its app is running, just visit `http://localhost:8085/`).

### Build everything at once

```bash
./mvnw clean install        # compiles + tests every level (the "reactor" build)
```

> The first build downloads dependencies from Maven Central, so it needs internet
> and may take a few minutes. After that, builds are fast and offline-friendly.

---

## Suggested learning path

1. Open **`index.html`** at the repo root — it links to every lesson.
2. Do the levels **in order**. Each one assumes you understood the previous one.
3. For each level: **read the lesson → run the app → poke at the code → do the exercises**
   listed at the bottom of the lesson.
4. Don't rush. Spring Boot is wide; depth comes from running and breaking things.

Happy building! 🚀
