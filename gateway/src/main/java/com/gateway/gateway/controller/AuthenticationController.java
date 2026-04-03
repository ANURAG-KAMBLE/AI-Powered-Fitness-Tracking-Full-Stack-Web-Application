//package com.gateway.gateway.controller;
//
//
//
//import com.gateway.gateway.dto.LoginRequest;
//import com.gateway.gateway.dto.LoginResponse;
//import com.gateway.gateway.dto.UserServiceResponseDto;
//import com.gateway.gateway.util.JwtUtil;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//import org.springframework.web.reactive.function.client.WebClient;
//import reactor.core.publisher.Mono;
//
//@RestController
//@RequestMapping("/api/users") // Matches the prefix for user-service
//public class AuthenticationController {
//
//    @Autowired
//    private JwtUtil jwtUtil;
//
//    @Autowired
//    private PasswordEncoder passwordEncoder;
//
//    @Autowired
//    private WebClient.Builder webClientBuilder;
//
//    /**
//     * Handles user login.
//     * This endpoint is INTERCEPTED by the gateway and not forwarded.
//     */
//    @PostMapping("/login")
//    public Mono<ResponseEntity<LoginResponse>> login(@RequestBody LoginRequest loginRequest) {
//
//        // 1. Call the user-service to get user details by email
//        return webClientBuilder.build()
//                .get()
//                .uri("http://USER-SERVICE/api/users/email/{email}", loginRequest.getEmail())
//                .retrieve()
//                // Handle 404 Not Found from user-service
//                .onStatus(status -> status.value() == 404,
//                        clientResponse -> Mono.just(new RuntimeException("User not found")))
//                // Handle other errors
//                .onStatus(status -> status.isError(),
//                        clientResponse -> Mono.just(new RuntimeException("Error fetching user data")))
//                .bodyToMono(UserServiceResponseDto.class)
//                .flatMap(userDto -> {
//                    // 2. We got the user. Now check the password.
//                    if (passwordEncoder.matches(loginRequest.getPassword(), userDto.getPassword())) {
//                        // 3. Password is correct. Generate a JWT token.
//                        String token = jwtUtil.generateToken(
//                                userDto.getId(),
//                                userDto.getEmail(),
//                                userDto.getRole()
//                        );
//                        return Mono.just(ResponseEntity.ok(new LoginResponse(token)));
//                    } else {
//                        // 4. Invalid password
//                        return Mono.just(ResponseEntity.status(HttpStatus.UNAUTHORIZED)
//                                .body(new LoginResponse("Invalid credentials")));
//                    }
//                })
//                .onErrorResume(e -> {
//                    // Handle errors from the WebClient call (e.g., user not found)
//                    return Mono.just(ResponseEntity.status(HttpStatus.UNAUTHORIZED)
//                            .body(new LoginResponse("Invalid credentials")));
//                });
//    }
//}