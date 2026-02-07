package cat.xaviersastre.jwtserver.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        final String securitySchemeName = "bearerAuth";
        
        return new OpenAPI()
                .servers(List.of(
                        new Server().url("/").description("Default Server")
                ))
                .info(new Info()
                        .title("DWES JWT Server API")
                        .description("REST API for JWT Authentication Server with Tasks and Notes management. " +
                                "This API provides endpoints for user authentication, task management, and note management. " +
                                "All endpoints except authentication require a valid JWT token.")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Arezo Halimi")
                                .email("bhalimi@cifpfbmoll.eu"))
                        .license(new License()
                                .name("Academic Project")
                                .url("https://cifpfbmoll.eu")))
                .addSecurityItem(new SecurityRequirement().addList(securitySchemeName))
                .components(new Components()
                        .addSecuritySchemes(securitySchemeName,
                                new SecurityScheme()
                                        .name(securitySchemeName)
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("bearer")
                                        .bearerFormat("JWT")
                                        .description("Enter your JWT token. Get it from POST /api/auth/login")));
    }
}