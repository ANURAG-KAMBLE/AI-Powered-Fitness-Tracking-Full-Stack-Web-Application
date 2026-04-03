//package com.fitness.userservice.config;
//
//import com.fitness.userservice.security.JwtUtil;
//import org.springframework.http.HttpHeaders;
//import org.springframework.lang.NonNull;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.core.context.SecurityContextHolder;
//import org.springframework.stereotype.Component;
//import org.springframework.web.filter.OncePerRequestFilter;
//import jakarta.servlet.FilterChain;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import lombok.RequiredArgsConstructor;
//
//import java.io.IOException;
//import java.util.Collections;
//
//@Component
//@RequiredArgsConstructor
//public class JwtAuthFilter extends OncePerRequestFilter {
//
//    private final JwtUtil jwtUtil; // Your existing JwtUtil in UserService
//
//    @Override
//    protected void doFilterInternal(
//            @NonNull HttpServletRequest request,
//            @NonNull HttpServletResponse response,
//            @NonNull FilterChain filterChain
//    ) throws ServletException, IOException {
//
//        final String authHeader = request.getHeader(HttpHeaders.AUTHORIZATION);
//
//        // If no token, pass to next filter (it will be blocked by SecurityConfig)
//        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
//            filterChain.doFilter(request, response);
//            return;
//        }
//
//        final String token = authHeader.substring(7);
//
//        try {
//            // Validate the token using your existing JwtUtil
//            if (jwtUtil.validateToken(token)) {
//                String email = jwtUtil.extractUsername(token);
//                // String userId = jwtUtil.getUserIdFromToken(token); // You can get this too
//
//                // **THIS IS THE MOST IMPORTANT STEP**
//                // Create an authentication object and set it in the SecurityContext
//                UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
//                        email, // The 'principal' (who the user is)
//                        null,  // Credentials (not needed for JWT)
//                        Collections.emptyList() // Authorities/Roles (you can add these from token claims)
//                );
//
//                SecurityContextHolder.getContext().setAuthentication(authToken);
//                System.out.println("✅ UserService: Authenticated user via JWT: " + email);
//            }
//        } catch (Exception e) {
//            // Token is invalid
//            System.err.println("❌ UserService: Invalid token passed from gateway: " + e.getMessage());
//            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
//            return; // Stop the filter chain
//        }
//
//        // Continue the filter chain
//        filterChain.doFilter(request, response);
//    }
//}