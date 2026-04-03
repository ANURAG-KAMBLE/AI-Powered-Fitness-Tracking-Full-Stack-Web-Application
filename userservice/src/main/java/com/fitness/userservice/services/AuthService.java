//package com.fitness.userservice.service;
//
//import com.fitness.userservice.model.User;
//import com.fitness.userservice.repository.UserRepository;
//import io.jsonwebtoken.Jwts;
//import io.jsonwebtoken.security.Keys;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.stereotype.Service;
//
//import javax.crypto.SecretKey;
//import java.nio.charset.StandardCharsets;
//import java.util.Date;
//import java.util.HashMap;
//import java.util.Map;
//
//@Service
//public class AuthService {
//
//    @Autowired
//    private UserRepository repository;
//
//    @Autowired
//    private PasswordEncoder passwordEncoder;
//
//    @Value("${jwt.secret}")
//    private String secret;
//
//    @Value("${jwt.expiration}")
//    private Long expiration;
//
//    public User saveUser(User user) {
//        user.setPassword(passwordEncoder.encode(user.getPassword()));
//        return repository.save(user);
//    }
//
//    public String generateToken(String username) {
//        Map<String, Object> claims = new HashMap<>();
//        return createToken(claims, username);
//    }
//
//    private String createToken(Map<String, Object> claims, String subject) {
//        Date now = new Date();
//        Date expirationDate = new Date(now.getTime() + expiration * 1000);
//
//        return Jwts.builder()
//                .claims(claims)
//                .subject(subject)
//                .issuedAt(now)
//                .expiration(expirationDate)
//                .signWith(getSigningKey(), Jwts.SIG.HS256)
//                .compact();
//    }
//
//    private SecretKey getSigningKey() {
//        byte[] keyBytes = this.secret.getBytes(StandardCharsets.UTF_8);
//        return Keys.hmacShaKeyFor(keyBytes);
//    }
//
//    public void validateToken(String token) {
//        Jwts.parser()
//                .verifyWith(getSigningKey())
//                .build()
//                .parseSignedClaims(token);
//    }
//}
//
////    // 🔹 Register user
////    public UserResponse register(RegisterRequest request) {
////        // If user already exists, return existing profile
////        return repository.findByEmail(request.getEmail())
////                .map(this::mapToResponse)
////                .orElseGet(() -> {
////                    User user = new User();
////                    user.setEmail(request.getEmail());
////                    user.setFirstName(request.getFirstName());
////                    user.setLastName(request.getLastName());
////                    user.setPassword(request.getPassword());
////
////                    User savedUser = repository.save(user);
////                    return mapToResponse(savedUser);
////                });
////    }
////    // 🔹 Authenticate user
////    public UserResponse authenticate(String email, String password) {
////        return repository.findByEmail(email)
////                .filter(user -> user.getPassword().equals(password)) // ⚠️ hash check in real apps
////                .map(user -> new UserResponse(user.getId(), user.getEmail()))
////                .orElse(null);
////    }