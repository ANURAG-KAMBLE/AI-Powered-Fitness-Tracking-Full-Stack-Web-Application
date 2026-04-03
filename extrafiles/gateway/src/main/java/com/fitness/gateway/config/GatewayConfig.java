//package com.fitness.gateway.config;
//
//import com.fitness.gateway.filter.AuthenticationFilter;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.cloud.gateway.filter.GatewayFilter;
//import org.springframework.cloud.gateway.route.RouteLocator;
//import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//@Configuration
//public class GatewayConfig {
//
//    @Autowired
//    AuthenticationFilter filter;
//
//    @Bean
//    public RouteLocator routes(RouteLocatorBuilder builder) {
//        return builder.routes()
//                .route("user-service", r -> r.path("/api/users/**")
//                        .filters(f -> f.filter((GatewayFilter) filter))
//                        .uri("lb://USER-SERVICE"))
//                .route("activity-service", r -> r.path("/api/activities/**")
//                        .filters(f -> f.filter((GatewayFilter) filter))
//                        .uri("lb://ACTIVITY-SERVICE"))
//                .route("ai-service", r -> r.path("/api/recommendations/**")
//                        .filters(f -> f.filter((GatewayFilter) filter))
//                        .uri("lb://AI-SERVICE"))
//                .route("auth-service", r -> r.path("/api/auth/**")
//                        .filters(f -> f.filter((GatewayFilter) filter))
//                        .uri("lb://USER-SERVICE"))
//                .build();
//    }
//}
