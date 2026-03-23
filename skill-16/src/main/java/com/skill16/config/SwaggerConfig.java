package com.skill16.config;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;

/**
 * Swagger/OpenAPI Configuration class.
 * Configures OpenAPI documentation for the Student Management API.
 */
@Configuration
public class SwaggerConfig {

    /**
     * Create and configure OpenAPI documentation bean.
     * Defines API title, description, version, contact, and server information.
     *
     * @return OpenAPI object with configured metadata
     */
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Student Management API")
                        .description("Full-Stack Student CRUD Application with Swagger/OpenAPI Documentation\n\n" +
                                "This API provides comprehensive REST endpoints for managing student records.\n\n" +
                                "**Features:**\n" +
                                "- Create new student records\n" +
                                "- Retrieve all students or search by ID\n" +
                                "- Update existing student information\n" +
                                "- Delete student records\n" +
                                "- Input validation and error handling\n" +
                                "- Complete API documentation with examples\n\n" +
                                "**Student Fields:**\n" +
                                "- `id`: Unique identifier (auto-generated)\n" +
                                "- `name`: Full name (required)\n" +
                                "- `email`: Email address (required, must be unique and valid)\n" +
                                "- `course`: Course name (required)\n\n" +
                                "**Database:** H2 (in-memory) - resets on application restart\n")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Development Team")
                                .email("support@example.com")
                                .url("https://example.com"))
                        .license(new License()
                                .name("MIT License")
                                .url("https://opensource.org/licenses/MIT")))
                .servers(List.of(
                        new Server()
                                .url("http://localhost:8080")
                                .description("Development Server"),
                        new Server()
                                .url("http://localhost:8090")
                                .description("Alternative Development Server")
                ));
    }

}
