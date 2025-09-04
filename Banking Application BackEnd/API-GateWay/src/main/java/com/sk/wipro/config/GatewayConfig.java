package com.sk.wipro.config;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.sk.wipro.filter.JwtAuthenticationFilter;

@Configuration
public class GatewayConfig {
	
	@Autowired
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    @Bean
    public RouteLocator routes(RouteLocatorBuilder builder) {
        return builder.routes()
                // Auth service route - publicly accessible
                .route("userauth-service-route", r -> r.path("/api/auth/**")
                        .uri("lb://USER-AUTHENTICATION-SERVICE"))
                
//                // Question service route - requires ADMIN role
//                .route("question-service-route", r -> r.path("/api/v1/question/**")
//                        .filters(f -> {
//                            JwtAuthenticationFilter.Config config = new JwtAuthenticationFilter.Config();
//                           config.setRequiredRole("ADMIN");
//                            return f.filter(jwtAuthenticationFilter.apply(config));
//                        })
//                        .uri("lb://QUESTION-SERVICE"))
//                
//                // Quiz service route - requires either ADMIN or USER role
//                .route("quiz-service-route", r -> r.path("/api/v1/quiz/**")
//                        .filters(f -> {
//                            JwtAuthenticationFilter.Config config = new JwtAuthenticationFilter.Config();
//                            // We don't set a specific required role here because both USER and ADMIN can access
//                            // The filter will check if the user has a valid token
//                            return f.filter(jwtAuthenticationFilter.apply(config));
//                        })
//                        .uri("lb://QUIZ-SERVICE"))
//                .build();
                
             // Account Service - accessible by USER, SUPPORT, ADMIN
                .route("account-service-route", r -> r.path("/api/v1/accounts/**")
                    .filters(f -> {
                        JwtAuthenticationFilter.Config config = new JwtAuthenticationFilter.Config();
                        config.setRequiredRoles(Arrays.asList("USER", "EMPLOYEE", "ADMIN")); // custom method if you support multiple roles
                        return f.filter(jwtAuthenticationFilter.apply(config));
                    })
                    .uri("lb://ACCOUNT-SERVICE"))
                
                
             // Customer Service - accessible by USER, SUPPORT, ADMIN
                .route("customer-service-route", r -> r.path("/api/v1/customers/**")
                    .filters(f -> {
                        JwtAuthenticationFilter.Config config = new JwtAuthenticationFilter.Config();
                        config.setRequiredRoles(Arrays.asList("USER", "EMPLOYEE,", "ADMIN"));
                        return f.filter(jwtAuthenticationFilter.apply(config));
                    })
                    .uri("lb://CUSTOMER-SERVICE"))
                
                
             // Payment Service - accessible by USER, ADMIN
                .route("payment-service-route", r -> r.path("/api/v1/payments/**")
                    .filters(f -> {
                        JwtAuthenticationFilter.Config config = new JwtAuthenticationFilter.Config();
                        config.setRequiredRoles(Arrays.asList("USER", "ADMIN"));
                        return f.filter(jwtAuthenticationFilter.apply(config));
                    })
                    .uri("lb://PAYMENT-SERVICE"))
                
                // Compliance Service - accessible only by COMPLIANCE_OFFICER, ADMIN
                .route("compliance-service-route", r -> r.path("/api/v1/compliance/**")
                    .filters(f -> {
                        JwtAuthenticationFilter.Config config = new JwtAuthenticationFilter.Config();
                        config.setRequiredRoles(Arrays.asList("ADMIN"));
                        return f.filter(jwtAuthenticationFilter.apply(config));
                    })
                    .uri("lb://COMPLIANCE-SERVICE"))
                
             // Audit Service - accessible by AUDITOR, ADMIN
                .route("audit-service-route", r -> r.path("/api/audit/**")
                    .filters(f -> {
                        JwtAuthenticationFilter.Config config = new JwtAuthenticationFilter.Config();
                        config.setRequiredRoles(Arrays.asList("ADMIN"));
                        return f.filter(jwtAuthenticationFilter.apply(config));
                    })
                    .uri("lb://AUDIT-SERVICE"))
                
             // Notification Service - accessible by SYSTEM, ADMIN (or internal communication)
                .route("notification-service-route", r -> r.path("/**")
                    .filters(f -> {
                        JwtAuthenticationFilter.Config config = new JwtAuthenticationFilter.Config();
                        config.setRequiredRoles(Arrays.asList("ADMIN"));
                        return f.filter(jwtAuthenticationFilter.apply(config));
                    })
                    .uri("lb://NOTIFICATION-SERVICE"))

                .build();
                
             
    }

}
