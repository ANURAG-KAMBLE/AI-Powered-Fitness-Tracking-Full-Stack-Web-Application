package com.gateway.gateway.filter;

import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.ReactiveSecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;
import org.springframework.http.server.reactive.ServerHttpRequest;

/**
 * If request is authenticated (JWT present and valid), add X-User-Id header (from authentication details)
 * so downstream user-service can read it (like your controller test).
 */
@Component
@Order(Ordered.HIGHEST_PRECEDENCE)
public class AuthHeaderGlobalFilter implements GlobalFilter {

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        return ReactiveSecurityContextHolder.getContext()
                .map(ctx -> ctx.getAuthentication())
                .flatMap(auth -> {
                    if (auth != null) {
                        Object detail = auth.getDetails();
                        String userId = detail == null ? null : detail.toString();
                        if (userId != null) {
                            ServerHttpRequest mutated = exchange.getRequest().mutate()
                                    .header("X-User-Id", userId)
                                    .build();
                            ServerWebExchange mutatedEx = exchange.mutate().request(mutated).build();
                            return chain.filter(mutatedEx);
                        }
                    }
                    return chain.filter(exchange);
                })
                .switchIfEmpty(chain.filter(exchange));
    }
}
