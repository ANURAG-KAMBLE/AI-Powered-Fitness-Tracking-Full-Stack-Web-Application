package com.gateway.gateway.config;



import com.gateway.gateway.security.BearerTokenServerConverter;
import com.gateway.gateway.security.JwtReactiveAuthenticationManager;
import io.netty.handler.codec.http.HttpMethod;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;
import org.springframework.security.config.web.server.SecurityWebFiltersOrder;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.authentication.AuthenticationWebFilter;
import org.springframework.web.server.WebFilter;
import reactor.core.publisher.Mono;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.server.context.ServerSecurityContextRepository;
import org.springframework.security.web.server.context.NoOpServerSecurityContextRepository;
import org.springframework.security.config.annotation.method.configuration.EnableReactiveMethodSecurity;
import org.springframework.security.web.server.util.matcher.ServerWebExchangeMatchers;
import org.springframework.security.config.web.server.ServerHttpSecurity.AuthorizeExchangeSpec;

@Configuration
@EnableReactiveMethodSecurity
public class SecurityConfig {

    private final JwtReactiveAuthenticationManager jwtAuthManager;

    public SecurityConfig(JwtReactiveAuthenticationManager jwtAuthManager) {
        this.jwtAuthManager = jwtAuthManager;
    }

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public org.springframework.security.web.server.SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity http) {
        // create AuthenticationWebFilter that uses our reactive manager
        AuthenticationWebFilter jwtFilter = new AuthenticationWebFilter(jwtAuthManager);
        jwtFilter.setServerAuthenticationConverter(new BearerTokenServerConverter());
        // don't create server side security context persistence (we're using stateless JWT)
        jwtFilter.setSecurityContextRepository(NoOpServerSecurityContextRepository.getInstance());

        http
                .cors().and()               // CORS MUST BE FIRST
                .csrf().disable()
                .httpBasic().disable()
                .formLogin().disable()
                .logout().disable()
                .authorizeExchange(exchanges -> exchanges
                        .pathMatchers(String.valueOf(HttpMethod.OPTIONS)).permitAll()
                        .pathMatchers(String.valueOf(HttpMethod.OPTIONS), "/**").permitAll()
                        .pathMatchers("/api/auth/**").permitAll()
                        .pathMatchers("/actuator/**").permitAll()
                        .anyExchange().authenticated()
                )
                // place JWT filter into AUTHENTICATION position
                .addFilterAt(jwtFilter, SecurityWebFiltersOrder.AUTHENTICATION);

        return http.build();
    }
}
