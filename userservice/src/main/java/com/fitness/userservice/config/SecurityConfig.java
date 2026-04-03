//package com.fitness.userservice.config;
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.config.Customizer;
//import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
//import org.springframework.security.web.SecurityFilterChain;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//
//@Configuration
//@EnableWebSecurity
//public class SecurityConfig {
//
//    @Bean
//    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//        http
//                // Disable CSRF because we’re working with APIs, not forms
//                .csrf(csrf -> csrf.disable())
//
//                // Disable default login form and HTTP Basic auth
//                .httpBasic(httpBasic -> httpBasic.disable())
//                .formLogin(form -> form.disable())
//
//                // Allow all requests (temporarily)
//                .authorizeHttpRequests(auth -> auth
//                        .anyRequest().permitAll()
//                )
//
//                // No session management for stateless REST APIs
//                .securityContext(securityContext -> securityContext.disable())
//                .sessionManagement(session -> session.disable());
//
//        return http.build();
//    }
//}
