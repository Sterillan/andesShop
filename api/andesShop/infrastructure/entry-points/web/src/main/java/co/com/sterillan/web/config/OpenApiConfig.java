package co.com.sterillan.web.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {

    private final String serverPort;

    public OpenApiConfig(@Value("${server.port:8080}") String serverPort) {
        this.serverPort = serverPort;
    }

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(apiInfo())
                .servers(List.of(
                    new Server().url("http://localhost:" + serverPort).description("Development server"),
                    new Server().url("https://api.andesshop.com").description("Production server")
                ))
                .components(new Components()
                    .addSecuritySchemes("Bearer Authentication",
                        new SecurityScheme()
                            .type(SecurityScheme.Type.HTTP)
                            .scheme("bearer")
                            .bearerFormat("JWT")
                            .description("Enter JWT Bearer token")
                    )
                )
                .addSecurityItem(new SecurityRequirement().addList("Bearer Authentication"));
    }

    private Info apiInfo() {
        return new Info()
                .title("AndesShop E-commerce API")
                .description("API REST para el sistema de e-commerce AndesShop. " +
                           "Proporciona endpoints para la gestión de usuarios, productos y órdenes.")
                .version("1.0.0")
                .contact(new Contact()
                    .name("AndesShop Development Team")
                    .email("dev@andesshop.com")
                    .url("https://andesshop.com")
                )
                .license(new License()
                    .name("MIT License")
                    .url("https://opensource.org/licenses/MIT")
                );
    }
}