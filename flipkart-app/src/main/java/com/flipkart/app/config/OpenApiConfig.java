package com.flipkart.app.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * OpenAPI / Swagger UI metadata configuration.
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI flipkartOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("Flipkart Lite API")
                        .version("1.0.0")
                        .description("Phase 1 Modular Monolith APIs (User, Product, Inventory, Cart, Order)"));
    }
}
