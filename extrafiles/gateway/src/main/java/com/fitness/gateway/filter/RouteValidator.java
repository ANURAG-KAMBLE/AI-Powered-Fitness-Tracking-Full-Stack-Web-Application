//package com.fitness.gateway.filter;
//
//import org.springframework.http.server.reactive.ServerHttpRequest;
//import org.springframework.stereotype.Component;
//
//import java.util.List;
//import java.util.function.Predicate;
//
//@Component
//public class RouteValidator {
//
//    public static final List<String> openApiEndpoints = List.of(
//            "/api/auth/register",
//            "/api/auth/login",
//            "/eureka"
//    );
//
//    public Predicate<ServerHttpRequest> isSecured =
//            request -> openApiEndpoints
//                    .stream()
//                    .noneMatch(uri -> request.getURI().getPath().contains(uri));
//}
//
//    /**
//     * Custom JWT authentication filter for WebFlux
//     */
////    @Bean
////    public WebFilter jwtAuthenticationFilter() {
////        return (exchange, chain) -> {
////            String authHeader = exchange.getRequest().getHeaders().getFirst(HttpHeaders.AUTHORIZATION);
////
////            if (authHeader != null && authHeader.startsWith("Bearer ")) {
////                String token = authHeader.substring(7);
////                if (jwtUtil.validateToken(token)) {
////                    String userId = jwtUtil.getUserIdFromToken(token);
////                    var authorities = jwtUtil.getRolesFromToken(token); // optional
////
////                    UsernamePasswordAuthenticationToken authentication =
////                            new UsernamePasswordAuthenticationToken(userId, null, authorities);
////
////                    return chain.filter(exchange)
////                            .contextWrite(ReactiveSecurityContextHolder.withAuthentication(authentication));
////                }
////            }
////            return chain.filter(exchange);
////        };
////    }
//
//
//
////    @Bean
////    public SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity http) {
////        return http
////                .csrf(ServerHttpSecurity.CsrfSpec::disable)
////                .authorizeExchange(exchange -> exchange
////                        .pathMatchers("/auth/**").permitAll()
////                        .anyExchange().authenticated()
////                )
////                .build();
////    }
////
////    /**
////     * Custom JWT authentication filter for WebFlux
////     */
////    @Bean
////    public WebFilter jwtAuthenticationFilter() {
////        return (exchange, chain) -> {
////            String authHeader = exchange.getRequest().getHeaders().getFirst(HttpHeaders.AUTHORIZATION);
////
////            if (authHeader != null && authHeader.startsWith("Bearer ")) {
////                String token = authHeader.substring(7);
////                if (jwtUtil.validateToken(token)) {
////                    String userId = jwtUtil.getUserIdFromToken(token);
////
////                    UsernamePasswordAuthenticationToken authentication =
////                            new UsernamePasswordAuthenticationToken(userId, null, null);
////
////                    return chain.filter(exchange)
////                            .contextWrite(ReactiveSecurityContextHolder.withAuthentication(authentication));
////                }
////            }
////            return chain.filter(exchange);
////        };
////    }
////}
