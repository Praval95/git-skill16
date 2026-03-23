package com.skill16.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Student Entity class representing a student record in the database.
 * Includes fields: id, name, email, and course.
 */
@Entity
@Table(name = "students")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Student entity with id, name, email, and course fields")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Unique identifier for student",
            example = "1",
            accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @NotBlank(message = "Student name cannot be blank")
    @Column(nullable = false)
    @Schema(description = "Full name of the student",
            example = "John Doe",
            minLength = 1,
            maxLength = 100)
    private String name;

    @NotBlank(message = "Email cannot be blank")
    @Email(message = "Email should be valid")
    @Column(nullable = false, unique = true)
    @Schema(description = "Email address of the student",
            example = "john.doe@example.com",
            format = "email")
    private String email;

    @NotBlank(message = "Course cannot be blank")
    @Column(nullable = false)
    @Schema(description = "Course name the student is enrolled in",
            example = "Full Stack Development",
            minLength = 1,
            maxLength = 100)
    private String course;

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", course='" + course + '\'' +
                '}';
    }

}
