# Level 7 — Testing

Test like a professional. App runs on **port 8087**; the real lesson is in `src/test`.

## Concepts
- `spring-boot-starter-test` bundles JUnit 5, Mockito, AssertJ, JSONPath, Spring Test
- The testing pyramid: many unit, some slice, few integration
- **Unit** tests with Mockito (`@Mock`, `@InjectMocks`)
- **Slice** tests: `@WebMvcTest` + `MockMvc` + `@MockBean`; `@DataJpaTest`
- **Integration** tests: `@SpringBootTest` + `@AutoConfigureMockMvc`

## Run the tests
```bash
./mvnw -pl level-07-testing test
```

## Run the app (optional)
```bash
./mvnw -pl level-07-testing spring-boot:run
# GET/POST http://localhost:8087/api/tasks
```

## Test files (read these!)
- `TaskServiceTest`     — unit test, Mockito
- `TaskControllerTest`  — `@WebMvcTest`, MockMvc, mocked service
- `TaskRepositoryTest`  — `@DataJpaTest`, real H2
- `TaskIntegrationTest` — `@SpringBootTest`, whole app end-to-end
