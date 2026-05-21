package com.learn.springboot.level08;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * LEVEL 8 — Security.
 *
 * Two distinct ideas:
 *   AUTHENTICATION ("authn") — WHO are you? (proving identity, e.g. username/password)
 *   AUTHORIZATION  ("authz") — WHAT are you allowed to do? (roles/permissions)
 *
 * Spring Security is secure-by-default: adding the starter locks everything down,
 * and you selectively open things up in a SecurityFilterChain.
 *
 * This demo uses HTTP Basic auth with two in-memory users:
 *   user / password   (ROLE_USER)
 *   admin / admin     (ROLE_ADMIN, ROLE_USER)
 *
 * Run:  ./mvnw -pl level-08-security spring-boot:run    (port 8088)
 * The lesson page also explains how to evolve this into JWT-based auth.
 */
@SpringBootApplication
public class SecurityApplication {
    public static void main(String[] args) {
        SpringApplication.run(SecurityApplication.class, args);
    }
}
