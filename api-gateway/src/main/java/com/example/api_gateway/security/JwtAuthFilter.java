/*
package com.example.api_gateway.security;

import io.jsonwebtoken.Claims;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import org.springframework.web.server.WebFilterChain;
import reactor.core.publisher.Mono;

@Component
public class JwtAuthFilter implements WebFilter {

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {

        String path = exchange.getRequest().getURI().getPath();

        // 1️⃣ Allow auth endpoints
        if (path.startsWith("/auth")) {
            return chain.filter(exchange);
        }

        // 2️⃣ Read Authorization header
        String authHeader = exchange.getRequest()
                .getHeaders()
                .getFirst(HttpHeaders.AUTHORIZATION);

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
            return exchange.getResponse().setComplete();
        }

        // 3️⃣ Extract token
        String token = authHeader.substring(7);

        try {
            // 4️⃣ Validate token
            Claims claims = JwtUtil.validateToken(token);

            // 5️⃣ Extract user info
            String username = claims.getSubject();

            // 6️⃣ Forward user info to downstream services
            var mutatedRequest = exchange.getRequest()
                    .mutate()
                    .header("X-USER", username)
                    .build();

            return chain.filter(
                    exchange.mutate().request(mutatedRequest).build()
            );

        } catch (Exception e) {
            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
            return exchange.getResponse().setComplete();
        }
    }
}
*/
