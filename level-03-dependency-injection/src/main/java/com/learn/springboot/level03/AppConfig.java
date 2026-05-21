package com.learn.springboot.level03;

import java.util.Random;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * A @Configuration class is a place to define beans MANUALLY with @Bean methods.
 *
 * Why would you, when @Component already auto-detects your own classes?
 * Because @Component only works on classes YOU can annotate. For classes you
 * DON'T own — e.g. java.util.Random, an ObjectMapper, a third-party client —
 * you can't add @Component to their source. So you wrap them in a @Bean method.
 *
 * The method name ("random") becomes the bean's name; the return value becomes
 * the managed bean. Spring will inject this Random wherever a Random is needed.
 */
@Configuration
public class AppConfig {

    @Bean
    public Random random() {
        return new Random();
    }
}
