package com.learn.springboot.level04;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Shows three ways to read configuration, side by side.
 */
@RestController
@RequestMapping("/api")
public class ConfigController {

    // 1) @ConfigurationProperties — the preferred, grouped, type-safe way.
    private final AppProperties props;

    // 3) Environment — programmatic access to ANY property (and active profiles).
    private final Environment environment;

    // The profile-specific bean Spring chose for us.
    private final DataSourceInfo dataSourceInfo;

    // 2) @Value — inject ONE property directly. ${...} is the property,
    //    the part after ":" is a default used if the property is missing.
    @Value("${app.name:Unknown}")
    private String appNameViaValue;

    public ConfigController(AppProperties props,
                            Environment environment,
                            DataSourceInfo dataSourceInfo) {
        this.props = props;
        this.environment = environment;
        this.dataSourceInfo = dataSourceInfo;
    }

    @GetMapping("/config")
    public Map<String, Object> config() {
        Map<String, Object> out = new LinkedHashMap<>();
        out.put("activeProfiles", environment.getActiveProfiles());
        out.put("appName_viaConfigurationProperties", props.getName());
        out.put("appName_viaValue", appNameViaValue);
        out.put("description", props.getDescription());
        out.put("environment", props.getEnvironment());
        out.put("maxItems", props.getMaxItems());
        out.put("welcomeBanner", props.getFeature().isWelcomeBanner());
        out.put("dataSource", dataSourceInfo.describe());
        return out;
    }
}
