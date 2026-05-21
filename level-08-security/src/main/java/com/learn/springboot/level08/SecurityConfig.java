package com.learn.springboot.level08;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

/**
 * The heart of Spring Security configuration. Three beans do all the work.
 *
 * @EnableMethodSecurity turns on annotation-based rules like @PreAuthorize
 * (used in the controller) in addition to the URL rules below.
 */
@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    /**
     * (1) PASSWORD ENCODER. NEVER store plain-text passwords. BCrypt hashes them
     * with a built-in salt and is deliberately slow to resist brute-forcing.
     * Spring uses this both to encode passwords and to verify logins.
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * (2) THE USERS. A UserDetailsService is "where users come from." Here it's an
     * in-memory list (great for demos). In a real app you'd back this with a
     * database (a @Service that loads users from a UserRepository) — see the
     * lesson page for that pattern.
     *
     * Note roles vs authorities: roles("ADMIN") becomes the authority "ROLE_ADMIN".
     */
    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder encoder) {
        UserDetails user = User.withUsername("user")
                .password(encoder.encode("password"))
                .roles("USER")
                .build();

        UserDetails admin = User.withUsername("admin")
                .password(encoder.encode("admin"))
                .roles("ADMIN", "USER")
                .build();

        return new InMemoryUserDetailsManager(user, admin);
    }

    /**
     * (3) THE FILTER CHAIN. This is the rulebook for every incoming request:
     * what's public, what needs a login, and what needs a specific role.
     * Rules are matched TOP-TO-BOTTOM, so order from most specific to most general.
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            // CSRF protects browser form-based sessions. For a stateless API
            // consumed by scripts/SPAs, it's commonly disabled. (Keep it ON for
            // server-rendered apps with cookies/sessions.)
            .csrf(csrf -> csrf.disable())

            .authorizeHttpRequests(auth -> auth
                // public: the lesson page + the open endpoint
                .requestMatchers("/", "/index.html", "/api/public", "/error").permitAll()
                // admin-only URLs
                .requestMatchers("/api/admin/**").hasRole("ADMIN")
                // everything else requires a logged-in user
                .anyRequest().authenticated()
            )

            // Use HTTP Basic auth (send username:password with each request).
            // Simple and great for learning/curl. Real browsers/SPAs usually
            // prefer token auth (JWT) — covered on the lesson page.
            .httpBasic(Customizer.withDefaults());

        return http.build();
    }
}
