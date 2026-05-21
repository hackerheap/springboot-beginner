# Level 2 — REST Controllers

Your first **web API**. Runs on **port 8082**.

## Concepts
- `spring-boot-starter-web` → Spring MVC + embedded Tomcat + Jackson
- `@RestController`, `@RequestMapping`, `@GetMapping`, `@PostMapping`
- Reading input: `@PathVariable`, `@RequestParam`, `@RequestBody`
- Returning objects → automatic JSON serialization
- HTTP verbs and a first taste of REST

## Run it
```bash
./mvnw -pl level-02-rest-controllers spring-boot:run
```

## Try it
- Lesson:   http://localhost:8082/
- `GET  /api/hello`
- `GET  /api/greet/Ada`
- `GET  /api/greet?name=Ada&lang=es`
- `POST /api/greet`  body: `{"name":"Ada"}`

```bash
curl -X POST localhost:8082/api/greet -H "Content-Type: application/json" -d "{\"name\":\"Ada\"}"
```
