package com.deloitte.shopease.projectservice.config;
// Change package per service ↑

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Project Service API")       // Change per service
                        .version("1.0")
                        .description("REST API docs for User Service"));  // Change per service
    }
}