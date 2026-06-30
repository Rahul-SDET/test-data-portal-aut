package com.rahul.sdet.aut;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.UserDetailsServiceAutoConfiguration;

/**
 * UserDetailsServiceAutoConfiguration is explicitly excluded: this app uses a custom
 * JWT-based SecurityConfig (see security/ and config/SecurityConfig.java), not Spring
 * Security's default in-memory user + auto-generated console password. Without this
 * exclusion, Spring Boot wires up a redundant in-memory UserDetailsManager that has
 * no relationship to our JwtAuthFilter and just adds noise/confusion in the logs.
 */
@SpringBootApplication(exclude = UserDetailsServiceAutoConfiguration.class)
public class TestDataPortalApplication {
    public static void main(String[] args) {
        SpringApplication.run(TestDataPortalApplication.class, args);
    }
}