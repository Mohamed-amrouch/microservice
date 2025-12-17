package com.example.gateway_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;

@EnableDiscoveryClient
@SpringBootApplication
public class GatewayServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(GatewayServiceApplication.class, args);
    }

    @Bean
    public RouteLocator routeLocator(RouteLocatorBuilder builder) {
        return builder.routes()

                // USER SERVICE
                .route("user-service", r -> r
                        .path("/users/**")
                        .uri("lb://USER-SERVICE")
                )

                // EVENT SERVICE
                .route("event-service", r -> r
                        .path("/events/**")
                        .uri("lb://EVENT-SERVICE")
                )

                // REGISTRATION SERVICE
                .route("registration-service", r -> r
                        .path("/registrations/**")
                        .uri("lb://REGISTRATION-SERVICE")
                )

                // NOTIFICATION SERVICE
                .route("notification-service", r -> r
                        .path("/notifications/**")
                        .uri("lb://NOTIFICATION-SERVICE")
                )

                .build();
    }
}
