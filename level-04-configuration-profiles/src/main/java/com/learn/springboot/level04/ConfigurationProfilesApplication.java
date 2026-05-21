package com.learn.springboot.level04;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

/**
 * LEVEL 4 — Externalised configuration & profiles.
 *
 * Hard-coding values (URLs, limits, feature flags) is a trap: you must rebuild
 * to change anything, and dev/test/prod can't differ. Spring Boot keeps config
 * OUTSIDE the code, in application.yml (or .properties), environment variables,
 * and command-line args.
 *
 * @EnableConfigurationProperties registers our AppProperties class so Spring
 * binds the "app.*" YAML keys onto it.
 *
 * Run with the default (dev) profile:
 *     ./mvnw -pl level-04-configuration-profiles spring-boot:run
 * Run with the prod profile:
 *     ./mvnw -pl level-04-configuration-profiles spring-boot:run -Dspring-boot.run.profiles=prod
 * Then visit http://localhost:8084/api/config
 */
@SpringBootApplication
@EnableConfigurationProperties(AppProperties.class)
public class ConfigurationProfilesApplication {
    public static void main(String[] args) {
        SpringApplication.run(ConfigurationProfilesApplication.class, args);
    }
}
