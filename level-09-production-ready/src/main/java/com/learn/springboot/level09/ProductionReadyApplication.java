package com.learn.springboot.level09;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * LEVEL 9 — Making an app production-ready.
 *
 * Working features are only half the job. Real apps also need to be observable,
 * documented, and efficient. This level adds the "operational" capabilities you'll
 * find in nearly every serious Spring Boot service:
 *
 *   - Actuator    : health/metrics/info endpoints for monitoring
 *   - OpenAPI      : interactive, always-up-to-date API docs (Swagger UI)
 *   - @Cacheable   : skip expensive work by caching results
 *   - @Scheduled   : run background jobs on a timer
 *   - @Async       : do work off the request thread
 *
 * The three @Enable* annotations switch on scheduling, async, and caching.
 *
 * Run:  ./mvnw -pl level-09-production-ready spring-boot:run    (port 8089)
 * Then: http://localhost:8089/swagger-ui.html
 *       http://localhost:8089/actuator/health
 */
@SpringBootApplication
@EnableScheduling
@EnableAsync
@EnableCaching
public class ProductionReadyApplication {
    public static void main(String[] args) {
        SpringApplication.run(ProductionReadyApplication.class, args);
    }
}
