//package com.fitness.gateway.util;
//
//import com.fitness.gateway.dto.UserDto;
//import io.jsonwebtoken.*;
//import io.jsonwebtoken.security.Keys;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Component;
//
//import javax.annotation.PostConstruct;
//import java.security.Key;
//import java.util.Date;
//
//@Component
//public class JwtUtil {
//
//    @Value("${jwt.secret}")
//    private String jwtSecret;
//
//    @Value("${jwt.expiration-ms}")
//    private long jwtExpirationMs;
//
//    private Key key;
//
//    @PostConstruct
//    public void init() {
//        // NOTE: In production use a proper key store / safer secret handling
//        key = Keys.hmacShaKeyFor(jwtSecret.getBytes());
//    }
//
//    public String generateToken(UserDto user) {
//        Date now = new Date();
//        Date expiry = new Date(now.getTime() + jwtExpirationMs);
//
//        return Jwts.builder()
//                .setSubject(user.getEmail())
//                .setIssuedAt(now)
//                .setExpiration(expiry)
//                .claim("userId", user.getId())
//                .claim("role", user.getRole())
//                .signWith(key, SignatureAlgorithm.HS256)
//                .compact();
//    }
//
//    public boolean validateToken(String token) {
//        try {
//            Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token);
//            return true;
//        } catch (JwtException | IllegalArgumentException ex) {
//            return false;
//        }
//    }
//
//    public Claims getClaims(String token) {
//        return Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token).getBody();
//    }
//
//    public String extractUserId(String token) {
//        Claims c = getClaims(token);
//        Object userId = c.get("userId");
//        return userId == null ? null : userId.toString();
//    }
//
//    public String extractEmail(String token) {
//        return getClaims(token).getSubject();
//    }
//}
