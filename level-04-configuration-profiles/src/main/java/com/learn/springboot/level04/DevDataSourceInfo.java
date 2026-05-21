package com.learn.springboot.level04;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

/**
 * This bean only exists when the "dev" profile is active.
 *
 * @Profile("dev") is a CONDITION on the bean: Spring creates it only if "dev"
 * is among the active profiles. Combined with Dev/Prod variants, this lets you
 * wire completely different objects per environment without any if-statements.
 */
@Component
@Profile("dev")
public class DevDataSourceInfo implements DataSourceInfo {
    @Override
    public String describe() {
        return "In-memory H2 database (developer machine)";
    }
}
