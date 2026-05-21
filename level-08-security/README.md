# Level 8 — Security

Authentication & authorization with Spring Security. Runs on **port 8088**.

## Concepts
- Authentication (who) vs authorization (what)
- "Secure by default"; the `SecurityFilterChain`
- Password hashing with **BCrypt**
- `UserDetailsService`, users, roles/authorities
- URL rules (`hasRole`, `permitAll`, `authenticated`) and method security (`@PreAuthorize`)
- 401 vs 403; CSRF; and how JWT works (full explainer in the lesson)

## Demo users
| Username | Password | Roles |
|---|---|---|
| `user`  | `password` | ROLE_USER |
| `admin` | `admin`    | ROLE_ADMIN, ROLE_USER |

## Run it
```bash
./mvnw -pl level-08-security spring-boot:run
```

## Try it
```bash
curl localhost:8088/api/public                              # 200 (open)
curl -i localhost:8088/api/me                               # 401 (no creds)
curl -u user:password localhost:8088/api/me                 # 200
curl -i -u user:password localhost:8088/api/admin/dashboard # 403 (not admin)
curl -u admin:admin localhost:8088/api/admin/dashboard      # 200
```

## Run the tests
```bash
./mvnw -pl level-08-security test
```

## Files
- `SecurityConfig` — PasswordEncoder, UserDetailsService, SecurityFilterChain
- `SecurityController` — public/authenticated/admin + `@PreAuthorize` endpoints
- `SecurityIntegrationTest` — verifies 200/401/403 outcomes
