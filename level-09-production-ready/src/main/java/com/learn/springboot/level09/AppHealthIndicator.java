package com.learn.springboot.level09;

import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.stereotype.Component;

/**
 * A CUSTOM health check. Actuator aggregates every HealthIndicator bean into the
 * overall status at /actuator/health. You'd use this to report on things Actuator
 * can't know about — a downstream API, a license, a queue depth, disk space, etc.
 *
 * Return Health.up()/down()/outOfService() with any details you like. If ANY
 * indicator is DOWN, the overall health is DOWN (so load balancers stop sending
 * traffic). This one is always UP, with a custom detail you'll see in the JSON.
 */
@Component
public class AppHealthIndicator implements HealthIndicator {

    @Override
    public Health health() {
        boolean everythingOk = checkSomething();
        if (!everythingOk) {
            return Health.down().withDetail("reason", "dependency unreachable").build();
        }
        return Health.up()
                .withDetail("module", "level-09-production-ready")
                .withDetail("note", "Custom health indicator reporting in")
                .build();
    }

    private boolean checkSomething() {
        // Pretend to ping a dependency. Always healthy in this demo.
        return true;
    }
}
