package com.learn.springboot.level04;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

/**
 * The "prod" counterpart. Active only when the "prod" profile is on.
 */
@Component
@Profile("prod")
public class ProdDataSourceInfo implements DataSourceInfo {
    @Override
    public String describe() {
        return "Managed PostgreSQL cluster (production)";
    }
}
