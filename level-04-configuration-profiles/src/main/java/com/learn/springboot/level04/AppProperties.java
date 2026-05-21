package com.learn.springboot.level04;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * TYPE-SAFE configuration.
 *
 * @ConfigurationProperties(prefix = "app") tells Spring: "find every key under
 * 'app:' in the YAML and map it onto the matching field here." So:
 *
 *   app:
 *     name: ...        ->  this.name
 *     max-items: 10    ->  this.maxItems   (kebab-case maps to camelCase)
 *     feature:
 *       welcome-banner: true  ->  this.feature.welcomeBanner
 *
 * This is the preferred way to read config: it's grouped, type-checked, and
 * auto-completed in your IDE — far better than scattering @Value everywhere.
 */
@ConfigurationProperties(prefix = "app")
public class AppProperties {

    private String name;
    private String description;
    private String environment;
    private int maxItems;
    private final Feature feature = new Feature();

    /** Nested config object for grouped settings (app.feature.*). */
    public static class Feature {
        private boolean welcomeBanner;
        public boolean isWelcomeBanner() { return welcomeBanner; }
        public void setWelcomeBanner(boolean welcomeBanner) { this.welcomeBanner = welcomeBanner; }
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getEnvironment() { return environment; }
    public void setEnvironment(String environment) { this.environment = environment; }

    public int getMaxItems() { return maxItems; }
    public void setMaxItems(int maxItems) { this.maxItems = maxItems; }

    public Feature getFeature() { return feature; }
}
