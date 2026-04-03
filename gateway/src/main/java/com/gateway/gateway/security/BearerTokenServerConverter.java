package com.gateway.gateway.security;

import org.springframework.http.HttpHeaders;
import org.springframework.security.core.Authentication;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.web.server.authentication.ServerAuthenticationConverter;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

/**
 * Extracts "Bearer <token>" and returns an Authentication whose credentials are the raw token string.
 */
public class BearerTokenServerConverter implements ServerAuthenticationConverter {

    @Override
    public Mono<Authentication> convert(ServerWebExchange exchange) {
        String auth = exchange.getRequest().getHeaders().getFirst(HttpHeaders.AUTHORIZATION);
        if (auth == null || !auth.startsWith("Bearer ")) {
            return Mono.empty();
        }
        String token = auth.substring(7).trim();
        // principal can be null; store token in credentials
        Authentication a = new UsernamePasswordAuthenticationToken(null, token);
        return Mono.just(a);
    }
}