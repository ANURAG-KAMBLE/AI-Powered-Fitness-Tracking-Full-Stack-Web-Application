//package com.gateway.gateway.filter;
//
//
//
//import com.gateway.gateway.security.JwtUtil;
//import io.jsonwebtoken.Claims;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.cloud.gateway.filter.GatewayFilterChain;
//import org.springframework.cloud.gateway.filter.GlobalFilter;
//import org.springframework.core.Ordered;
//import org.springframework.http.HttpHeaders;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.server.reactive.ServerHttpRequest;
//import org.springframework.http.server.reactive.ServerHttpResponse;
//import org.springframework.stereotype.Component;
//import org.springframework.util.AntPathMatcher;
//import org.springframework.web.server.ServerWebExchange;
//import reactor.core.publisher.Mono;
//
//import java.util.List;
//
//@Component
//public class AuthenticationFilter implements GlobalFilter, Ordered {
//
//    @Autowired
//    private JwtUtil jwtUtil;
//
//    @Value("${jwt.prefix}")
//    private String tokenPrefix;
//
//    @Value("${security.public-endpoints}")
//    private List<String> publicEndpoints;
//
//    private final AntPathMatcher pathMatcher = new AntPathMatcher();
//
//    @Override
//    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
//        ServerHttpRequest request = exchange.getRequest();
//        String path = request.getURI().getPath();
//
//        // Check if the request path is one of the public endpoints
//        boolean isPublic = publicEndpoints.stream()
//                .anyMatch(endpoint -> pathMatcher.match(endpoint, path));
//
//        if (isPublic) {
//            // If it's a public endpoint, let the request proceed without auth
//            return chain.filter(exchange);
//        }
//
//        // It's a secured endpoint, check for Authorization header
//        String authHeader = request.getHeaders().getFirst(HttpHeaders.AUTHORIZATION);
//
//        if (authHeader == null || !authHeader.startsWith(tokenPrefix)) {
//            // No token or invalid header format
//            return this.onError(exchange, "Authorization header is missing or invalid", HttpStatus.UNAUTHORIZED);
//        }
//
//        // Extract the token
//        String token = authHeader.substring(tokenPrefix.length());
//
//        try {
//            // Validate the token
//            if (jwtUtil.validateToken(token)) {
//                Claims claims = jwtUtil.validateAndExtractClaims(token);
//                String userId = jwtUtil.getUserIdFromToken(claims);
//
//                // Add the user ID as a header for downstream services
//                ServerHttpRequest modifiedRequest = request.mutate()
//                        .header("X-User-Id", userId)
//                        .build();
//
//                // Proceed with the modified request
//                return chain.filter(exchange.mutate().request(modifiedRequest).build());
//            } else {
//                // Token is invalid (e.g., expired)
//                return this.onError(exchange, "Invalid JWT token", HttpStatus.UNAUTHORIZED);
//            }
//        } catch (Exception e) {
//            // Exception during token parsing/validation
//            return this.onError(exchange, "Token validation failed: " + e.getMessage(), HttpStatus.UNAUTHORIZED);
//        }
//    }
//
//    /**
//     * Helper method to short-circuit the request with an error response.
//     */
//    private Mono<Void> onError(ServerWebExchange exchange, String err, HttpStatus httpStatus) {
//        ServerHttpResponse response = exchange.getResponse();
//        response.setStatusCode(httpStatus);
//        // You could also set a JSON body here if you want
//        // response.getHeaders().setContentType(MediaType.APPLICATION_JSON);
//        // return response.writeWith(Mono.just(response.bufferFactory().wrap(....)));
//        return response.setComplete();
//    }
//
//    @Override
//    public int getOrder() {
//        // Run this filter before other filters
//        return -1;
//    }
//}