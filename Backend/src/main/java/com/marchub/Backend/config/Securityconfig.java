package com.marchub.backend.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

// ════════════════════════════════════════════════════════════
// SecurityConfig — IMPORTANT
//
// Adding spring-boot-starter-security auto-protects EVERY endpoint
// with a login prompt by default. This config disables that default
// and opens /register, /login, /enroll, /enrollments as public REST
// endpoints — since your frontend handles its own session via
// localStorage, not server-side sessions.
//
// We still KEEP the BCryptPasswordEncoder bean from this dependency
// for password hashing.
// ════════════════════════════════════════════════════════════

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())                 // disable CSRF — not needed for stateless REST API
            .sessionManagement(sm ->
                sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authorizeHttpRequests(auth -> auth
                .anyRequest().permitAll()                  // all routes public — frontend handles auth state
            );

        return http.build();
    }
}