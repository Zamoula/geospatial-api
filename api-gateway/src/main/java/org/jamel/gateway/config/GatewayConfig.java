package org.jamel.gateway.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;

@Configuration
public class GatewayConfig {

    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("block-actuator", r -> r
                        .path("/actuator/**", "/*/actuator/**")
                        .filters(f -> f.setStatus(HttpStatus.FORBIDDEN))
                        .uri("no://op"))
                .route("map-service", r -> r
                        .path("/map/**", "/map")
                        .uri("lb://map-service"))
                .route("roads-service", r -> r
                        .path("/api/v0/roads/**")
                        .uri("lb://roads-service"))
                .build();
    }
}
