//package com.fitness.gateway.security;
//
//import io.jsonwebtoken.*;
//import io.jsonwebtoken.security.Keys;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Component;
//
//import javax.crypto.SecretKey;
//import java.util.*;
//import java.util.function.Function;
//
//
//@Component
//public class JwtHelper {
//
//
//    @Value("${jwt.secret}")
//    private String SECRET_KEY;
//
//    private SecretKey getSigningKey() {
//        return Keys.hmacShaKeyFor(SECRET_KEY.getBytes());
//    }
//
//    // extract email (subject)
//    public String extractUsername(String token) {
//        return extractClaim(token, Claims::getSubject);
//    }
//
//    // extract userId
//    public String extractUserId(String token) {
//        final Claims claims = extractAllClaims(token);
//        return claims.get("userId", String.class);
//    }
//
//    // common extractor
//    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
//        final Claims claims = extractAllClaims(token);
//        return claimsResolver.apply(claims);
//    }
//
//    private Claims extractAllClaims(String token) {
//        return Jwts.parserBuilder()
//                .setSigningKey(getSigningKey())
//                .build()
//                .parseClaimsJws(token)
//                .getBody();
//    }
//
//    public boolean isTokenValid(String token) {
//        try {
//            System.out.println("🔍 Validating JWT: " + token);
//            Claims claims = extractAllClaims(token);
//            boolean valid = !claims.getExpiration().before(new Date());
//            System.out.println("✅ Token valid for: " + claims.getSubject());
//            return valid;
//        } catch (JwtException | IllegalArgumentException e) {
//            System.err.println("❌ Invalid token: " + e.getMessage());
//            return false;
//        }
//    }
//}
