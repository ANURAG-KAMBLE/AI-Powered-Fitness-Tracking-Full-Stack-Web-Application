package com.gateway.gateway.controller;


import com.gateway.gateway.dto.*;
import com.gateway.gateway.security.JwtUtil;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final WebClient webClient;
    private final BCryptPasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthController(WebClient webClient, BCryptPasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.webClient = webClient;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/register")
    public Mono<?> register(@RequestBody RegisterRequest req) {
        return webClient.post()
                .uri("http://USER-SERVICE/api/users")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(req)
                .retrieve()
                .onStatus(status -> status.is4xxClientError(),
                        response -> response.bodyToMono(String.class)
                                .flatMap(msg -> Mono.error(new RuntimeException(msg))))
                .bodyToMono(UserDto.class);
    }

    @PostMapping("/login")
    public Mono<?> login(@RequestBody LoginRequest req) {

        return webClient.get()
                .uri("http://USER-SERVICE/api/users/email/{email}", req.getEmail())
                .retrieve()
                .onStatus(status -> status.value() == 404,
                        response -> Mono.error(new RuntimeException("User not found")))
                .bodyToMono(UserDto.class)
                .flatMap(userDto -> {

                    String hashed = userDto.getPassword();
                    if (hashed == null || !passwordEncoder.matches(req.getPassword(), hashed)) {
                        return Mono.just(ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                                .body("Invalid credentials"));
                    }

                    String token = jwtUtil.generateToken(userDto.getId(), userDto.getEmail(), userDto.getRole());
                    userDto.setPassword(null); // remove hashed password from response

                    return Mono.just(ResponseEntity.ok(new LoginResponse(token, userDto)));
                })
                .onErrorResume(ex -> Mono.just(
                        ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(ex.getMessage())));
    }

}
