package com.familyagenda.gateway.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import lombok.extern.slf4j.Slf4j;

@Configuration
@Slf4j
public class GatewayConfig {

    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        log.info("Configurando rutas del API Gateway");

        return builder.routes()
                .route("family-service", r -> r
                        .path("/api/families/**", "/api/members/**")
                        .filters(f -> f
                                .rewritePath("/api/(?<segment>.*)", "/${segment}")
                                .addRequestHeader("X-Gateway", "family-agenda-gateway")
                        )
                        .uri("http://family-service:8081"))

                .route("event-service", r -> r
                        .path("/api/events/**")
                        .filters(f -> f
                                .rewritePath("/api/(?<segment>.*)", "/${segment}")
                                .addRequestHeader("X-Gateway", "family-agenda-gateway")
                        )
                        .uri("http://event-service:8082"))

                .build();
    }
}