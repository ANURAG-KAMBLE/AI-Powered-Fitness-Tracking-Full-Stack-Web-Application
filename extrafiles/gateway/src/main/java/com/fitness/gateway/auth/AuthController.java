package com.fitness.gateway.auth;

import com.fitness.gateway.dto.LoginRequest;
import com.fitness.gateway.dto.RegisterRequest;
import com.fitness.gateway.dto.UserDto;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.server.ResponseStatusException;
import reactor.core.publisher.Mono;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


    @RestController
    @RequestMapping("/api/auth")
    public class AuthController {


        private final WebClient webClient;
        private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();


        @Value("${jwt.secret}")
        private String jwtSecret;


        @Value("${jwt.expiration}")
        private long jwtExpiration;


        public AuthController(WebClient webClient) {
            this.webClient = webClient;
        }


        @PostMapping("/register")
        public Mono<UserDto> register(@RequestBody RegisterRequest request) {
            return webClient.post()
                    .uri("/api/users")
                    .bodyValue(request)
                    .retrieve()
                    .bodyToMono(UserDto.class);
        }


        @PostMapping("/login")
        public Mono<Map<String, String>> login(@RequestBody LoginRequest request) {
            return webClient.get()
                    .uri("/api/users/email/{email}", request.email())
                    .retrieve()
                    .bodyToMono(UserDto.class)
                    .flatMap(user -> {
                        if (passwordEncoder.matches(request.password(), user.getPassword())) {
                            String token = generateToken(user);
                            Map<String, String> result = new HashMap<>();
                            result.put("token", token);
                            return Mono.just(result);
                        } else {
                            return Mono.error(new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid credentials"));
                        }
                    });
        }


        private String generateToken(UserDto user) {
            Date now = new Date();
            Date expiry = new Date(now.getTime() + jwtExpiration);
            return Jwts.builder()
                    .setSubject(user.getId())
                    .claim("email", user.getEmail())
                    .claim("role", user.getRole())
                    .setIssuedAt(now)
                    .setExpiration(expiry)
                    .signWith(SignatureAlgorithm.HS256, jwtSecret.getBytes())
                    .compact();
        }
    }