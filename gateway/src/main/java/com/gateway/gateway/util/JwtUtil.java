//package com.gateway.gateway.util;
//
//import io.jsonwebtoken.Claims;
//import io.jsonwebtoken.Jwts;
//import io.jsonwebtoken.security.Keys;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Component;
//
//import jakarta.annotation.PostConstruct;
//import java.security.Key;
//import java.util.Date;
//import java.util.HashMap;
//import java.util.Map;
//
//@Component
//public class JwtUtil {
//
//    @Value("${jwt.secret}")
//    private String secret;
//
//    @Value("${jwt.expiration}")
//    private Long expiration;
//
//    private Key key;
//
//    @PostConstruct
//    public void init() {
//        // Initializes the signing key
//        this.key = Keys.hmacShaKeyFor(secret.getBytes());
//    }
//
//    /**
//     * Generates a JWT token for a given user ID and email.
//     */
//    public String generateToken(String userId, String email, String role) {
//        Map<String, Object> claims = new HashMap<>();
//        claims.put("role", role);
//        claims.put("email", email);
//
//        Date now = new Date();
//        Date expiryDate = new Date(now.getTime() + expiration);
//
//        return Jwts.builder()
//                .setClaims(claims)
//                .setSubject(userId) // The 'subject' is a great place for the user's ID
//                .setIssuedAt(now)
//                .setExpiration(expiryDate)
//                .signWith(key) // Uses HS256 by default with this key type
//                .compact();
//    }
//
//    /**
//     * Validates the token and returns all claims.
//     */
//    public Claims validateAndExtractClaims(String token) {
//        return Jwts.parserBuilder()
//                .setSigningKey(key)
//                .build()
//                .parseClaimsJws(token)
//                .getBody();
//    }
//
//    /**
//     * Extracts the user ID (subject) from the token claims.
//     */
//    public String getUserIdFromToken(Claims claims) {
//        return claims.getSubject();
//    }
//
//    /**
//     * Checks if the token is expired.
//     */
//    public boolean isTokenExpired(Claims claims) {
//        return claims.getExpiration().before(new Date());
//    }
//
//    /**
//     * Validates the token.
//     */
//    public boolean validateToken(String token) {
//        try {
//            Claims claims = validateAndExtractClaims(token);
//            return !isTokenExpired(claims);
//        } catch (Exception e) {
//            // Token is invalid (e.g., signature mismatch, expired, malformed)
//            return false;
//        }
//    }
//}