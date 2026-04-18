package com.scm.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.reactive.CorsWebFilter;
import org.springframework.web.cors.reactive.UrlBasedCorsConfigurationSource;

import java.util.Arrays;

@SpringBootApplication
public class ApiGatewayApplication {

    public static void main(String[] args) {
        SpringApplication.run(ApiGatewayApplication.class, args);
    }

    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                // User Service routes
                .route("user-service", r -> r.path("/api/v1/auth/**", "/api/v1/users/**")
                        .uri("http://localhost:8001"))

                // Contact Service routes
                .route("contact-service", r -> r.path("/api/v1/contacts/**")
                        .uri("http://localhost:8002"))

                // Group Service routes
                .route("group-service", r -> r.path("/api/v1/groups/**")
                        .uri("http://localhost:8003"))

                // File Service routes
                .route("file-service", r -> r.path("/api/v1/files/**")
                        .uri("http://localhost:8004"))

                // Message Service routes
                .route("message-service", r -> r.path("/api/v1/messages/**")
                        .uri("http://localhost:8005"))

                // Notification Service routes
                .route("notification-service", r -> r.path("/api/v1/notifications/**")
                        .uri("http://localhost:8006"))

                // WebSocket routes
                .route("websocket", r -> r.path("/ws/**")
                        .uri("ws://localhost:8006"))

                .build();
    }

    @Bean
    public CorsWebFilter corsWebFilter() {
        CorsConfiguration corsConfig = new CorsConfiguration();
        corsConfig.setAllowedOrigins(Arrays.asList("http://localhost:3000", "http://localhost:4200"));
        corsConfig.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        corsConfig.setAllowedHeaders(Arrays.asList("*"));
        corsConfig.setAllowCredentials(true);
        corsConfig.setMaxAge(3600L);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", corsConfig);

        return new CorsWebFilter(source);
    }
}

