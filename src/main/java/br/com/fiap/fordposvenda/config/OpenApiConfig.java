package br.com.fiap.fordposvenda.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI fordOpenAPI() {
        return new OpenAPI().info(new Info()
            .title("Ford Pós-Venda 360 API")
            .version("1.0.0")
            .description("API RESTful para retenção, fidelização e gestão de pós-venda Ford."));
    }
}
