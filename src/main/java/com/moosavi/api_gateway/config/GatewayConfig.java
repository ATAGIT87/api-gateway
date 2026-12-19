package com.moosavi.api_gateway.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {

    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()

                .route("product-service", r -> r
                        .path("/api/products", "/api/products/**")
                        .uri("http://localhost:8080"))

                .route("order-service", r -> r
                        .path("/api/orders", "/api/orders/**")
                        .uri("http://localhost:8081"))

                .build();
    }
}