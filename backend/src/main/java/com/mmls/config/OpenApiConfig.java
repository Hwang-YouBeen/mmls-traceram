package com.mmls.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI traceRamOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("TraceRAM API")
                        .description("MMLS Memory Module Lifecycle Management System API")
                        .version("v1"));
    }
}
