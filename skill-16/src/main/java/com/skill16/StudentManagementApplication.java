package com.skill16;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main Spring Boot Application entry point for Student Management API
 * with Swagger/OpenAPI documentation.
 */
@SpringBootApplication
public class StudentManagementApplication {

    public static void main(String[] args) {
        SpringApplication.run(StudentManagementApplication.class, args);
        System.out.println("========================================");
        System.out.println("Student Management API is running!");
        System.out.println("========================================");
        System.out.println("📚 Swagger UI: http://localhost:8080/swagger-ui.html");
        System.out.println("📘 API Docs: http://localhost:8080/v3/api-docs");
        System.out.println("========================================");
    }

}
