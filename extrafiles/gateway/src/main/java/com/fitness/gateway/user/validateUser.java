//package com.fitness.gateway.user;
//
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.http.HttpStatus;
//import org.springframework.security.core.context.ReactiveSecurityContextHolder;
//import org.springframework.security.core.Authentication;
//import org.springframework.stereotype.Service;
//import org.springframework.web.reactive.function.client.WebClient;
//import org.springframework.web.reactive.function.client.WebClientResponseException;
//import reactor.core.publisher.Mono;
//
//@Service
//@RequiredArgsConstructor
//@Slf4j
//public class UserService {
//
//    private final WebClient userServiceWebClient;
//
//    public Mono<Boolean> validateUser(String userId) {
//        log.info("Calling User Service to validate user with ID {}", userId);
//
//        return ReactiveSecurityContextHolder.getContext()
//                .map(ctx -> ctx.getAuthentication())
//                .flatMap(auth -> {
//                    if (auth == null) {
//                        return Mono.error(new RuntimeException("No authentication in context"));
//                    }
//                    String token = (String) auth.getCredentials(); // we set token as credentials in SecurityConfig
//
//                    return userServiceWebClient.get()
//                            .uri("/api/users/{userId}/validate", userId)
//                            .headers(h -> h.setBearerAuth(token)) // forward the Bearer token
//                            .retrieve()
//                            .bodyToMono(Boolean.class);
//                })
//                .onErrorResume(WebClientResponseException.class, e -> {
//                    if (e.getStatusCode() == HttpStatus.NOT_FOUND) {
//                        return Mono.error(new RuntimeException("User not found : " + userId));
//                    } else if (e.getStatusCode() == HttpStatus.BAD_REQUEST) {
//                        return Mono.error(new RuntimeException("Invalid : " + userId));
//                    }
//                    return Mono.error(new RuntimeException("Unexpected error : " + userId));
//                });
//    }
//
//    public Mono<UserResponse> registerUser(RegisterRequest registerRequest) {
//        log.info("Calling User Registration for {}", registerRequest.getEmail());
//
//        return userServiceWebClient.post()
//                .uri("/api/users/register")
//                .bodyValue(registerRequest)
//                .retrieve()
//                .bodyToMono(UserResponse.class)
//                .onErrorResume(WebClientResponseException.class, e -> {
//                    if (e.getStatusCode() == HttpStatus.BAD_REQUEST) {
//                        return Mono.error(new RuntimeException("Bad request : " + e.getMessage()));
//                    }
//                    return Mono.error(new RuntimeException("Unexpected error : " + e.getMessage()));
//                });
//    }
//
//    public Mono<UserResponse> authenticate(String email, String password) {
//        log.info("Calling User Authentication for {}", email);
//
//        return userServiceWebClient.post()
//                .uri("/api/users/authenticate")
//                .bodyValue(new RegisterRequest(email, password)) // Assuming same DTO works
//                .retrieve()
//                .bodyToMono(UserResponse.class)
//                .onErrorResume(WebClientResponseException.class, e -> {
//                    if (e.getStatusCode() == HttpStatus.UNAUTHORIZED) {
//                        return Mono.error(new RuntimeException("Invalid credentials for: " + email));
//                    }
//                    return Mono.error(new RuntimeException("Unexpected error during authentication: " + e.getMessage()));
//                });
//    }
//}
