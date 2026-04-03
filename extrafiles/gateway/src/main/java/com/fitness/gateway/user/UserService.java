//package com.fitness.gateway.user;
//
//import jakarta.validation.constraints.Email;
//import jakarta.validation.constraints.NotBlank;
//import com.fitness.gateway.dto.JwtResponse;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.http.HttpStatus;
//import org.springframework.stereotype.Service;
//import org.springframework.web.reactive.function.client.WebClient;
//import org.springframework.web.reactive.function.client.WebClientResponseException;
//import reactor.core.publisher.Mono;
//
//import java.util.Locale;
//
//@Service
//@RequiredArgsConstructor
//@Slf4j
//
//
//public class UserService {
//
//    private final WebClient userServiceWebClient;
//    private final WebClient.Builder webClientBuilder;
//
//    public Mono<UserResponse> registerUser(RegisterRequest registerRequest) {
//        log.info("Calling User Service to register user with email {}", registerRequest.getEmail());
//        return userServiceWebClient.post()
//                .uri("/api/users/register")
//                .bodyValue(registerRequest)
//                .retrieve()
//                .bodyToMono(UserResponse.class)
//                .onErrorResume(WebClientResponseException.class, e -> {
//                    if (e.getStatusCode() == HttpStatus.BAD_REQUEST) {
//                        log.error("Bad request while registering {}: {}", registerRequest.getEmail(), e.getMessage());
//                        return Mono.error(new RuntimeException("Bad request: " + e.getMessage()));
//                    }
//                    log.error("Unexpected error while registering {}: {}", registerRequest.getEmail(), e.getMessage());
//                    return Mono.error(new RuntimeException("Unexpected error: " + e.getMessage()));
//                });
//    }
//
//    /**
//     * Authenticate user by calling USER-SERVICE login endpoint
//     */
//    public Mono<JwtResponse> authenticate(String email, String password) {
//        return webClientBuilder.build()
//                .post()
//                .uri("http://USER-SERVICE/api/users/login")
//                .bodyValue(new LoginRequest(email, password))
//                .retrieve()
//                .bodyToMono(JwtResponse.class);
//    }
//
//
//    public Mono<UserResponse> getUserByEmail(String email) {
//        return webClientBuilder.build()
//                .get()
//                .uri("http://USER-SERVICE/api/users/email/{email}", email)
//                .retrieve()
//                .bodyToMono(UserResponse.class);
//    }
//
//}
////public Mono<Boolean> validateUser(String userId) {
////    log.info("Calling User Service to validate user with ID {}", userId);
////    return userServiceWebClient.get()
////            .uri("/api/users/{userId}/validate", userId)
////            .retrieve()
////            .bodyToMono(Boolean.class)
////            .onErrorResume(WebClientResponseException.class, e -> {
////                if (e.getStatusCode() == HttpStatus.NOT_FOUND) {
////                    log.error("User not found: {}", userId);
////                    return Mono.error(new RuntimeException("User not found: " + userId));
////                }
////                if (e.getStatusCode() == HttpStatus.BAD_REQUEST) {
////                    log.error("Invalid userId: {}", userId);
////                    return Mono.error(new RuntimeException("Invalid userId: " + userId));
////                }
////                log.error("Unexpected error while validating user {}: {}", userId, e.getMessage());
////                return Mono.error(new RuntimeException("Unexpected error while validating user: " + userId));
////            });
////}
