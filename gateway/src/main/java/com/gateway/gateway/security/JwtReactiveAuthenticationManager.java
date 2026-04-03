package com.gateway.gateway.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import org.springframework.security.authentication.ReactiveAuthenticationManager;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.util.List;

@Component
public class JwtReactiveAuthenticationManager implements ReactiveAuthenticationManager {

    private final JwtUtil jwtUtil;

    public JwtReactiveAuthenticationManager(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @Override
    public Mono<Authentication> authenticate(Authentication authentication) {
        // credentials: token string
        Object creds = authentication.getCredentials();
        if (creds == null) return Mono.empty();
        String token = creds.toString();
        try {
            Jws<Claims> jws = jwtUtil.parseToken(token);
            Claims claims = jws.getBody();
            String userId = claims.get("userId", String.class);
            String role = claims.get("role", String.class);
            String email = claims.getSubject();

            // create an Authentication with authorities
            List<SimpleGrantedAuthority> authorities = List.of(new SimpleGrantedAuthority("ROLE_" + (role == null ? "USER" : role)));
            UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(email, token, authorities);
            // put userId as detail (so filter can pick it up)
            auth.setDetails(userId);
            return Mono.just(auth);
        } catch (Exception ex) {
            return Mono.error(ex);
        }
    }
}
