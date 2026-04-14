package com.example.demo.security;

import org.springframework.context.annotation.Bean;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

public class SecurityConfig {
    
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) {
         http
            .csrf().disable()
            .authorizeHttpRequests()
                .antMatchers("/api/**").permitAll() // Allow all requests to /api/**
                .anyRequest().authenticated() // Require authentication for any other request
            .and()
            .httpBasic(); // Use basic authentication
        return http.build();
    }
}
