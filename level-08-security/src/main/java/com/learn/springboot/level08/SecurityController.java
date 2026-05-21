package com.learn.springboot.level08;

import java.util.List;
import java.util.Map;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class SecurityController {

    /** PUBLIC — permitted in the filter chain, so no login needed. */
    @GetMapping("/public")
    public Map<String, Object> publicEndpoint() {
        return Map.of("message", "Anyone can see this. No login required.");
    }

    /**
     * AUTHENTICATED — any logged-in user. Spring injects the current
     * Authentication so you can see who's calling and what they can do.
     */
    @GetMapping("/me")
    public Map<String, Object> me(Authentication authentication) {
        List<String> authorities = authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .toList();
        return Map.of(
                "username", authentication.getName(),
                "authorities", authorities,
                "message", "You are authenticated."
        );
    }

    /** ADMIN-only via URL rule (/api/admin/** -> hasRole ADMIN). */
    @GetMapping("/admin/dashboard")
    public Map<String, Object> adminDashboard() {
        return Map.of("message", "Welcome, admin. Secret dashboard data here.");
    }

    /**
     * ADMIN-only via METHOD security. @PreAuthorize runs the expression before the
     * method executes; a non-admin gets 403 Forbidden. This is handy when the rule
     * is about the action, not the URL — and it lives right next to the code.
     */
    @GetMapping("/reports")
    @PreAuthorize("hasRole('ADMIN')")
    public Map<String, Object> reports() {
        return Map.of("message", "Confidential reports (method-secured with @PreAuthorize).");
    }
}
