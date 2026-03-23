package com.skill16.controller;

import com.skill16.entity.Student;
import com.skill16.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for Student CRUD operations.
 * All endpoints are documented with Swagger/OpenAPI annotations.
 */
@RestController
@RequestMapping("/students")
@RequiredArgsConstructor
@Tag(name = "Student Management", description = "APIs for managing student records (CRUD operations)")
public class StudentController {

    private final StudentService studentService;

    /**
     * Get all students
     */
    @GetMapping
    @Operation(
            summary = "Retrieve all students",
            description = "Fetch a list of all students from the database. Returns empty list if no students exist."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Students retrieved successfully",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = Student.class),
                            examples = @ExampleObject(
                                    value = "[{\"id\": 1, \"name\": \"John Doe\", \"email\": \"john@example.com\", \"course\": \"Full Stack Development\"}, " +
                                            "{\"id\": 2, \"name\": \"Jane Smith\", \"email\": \"jane@example.com\", \"course\": \"Data Science\"}]"
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Internal server error"
            )
    })
    public ResponseEntity<List<Student>> getAllStudents() {
        List<Student> students = studentService.getAllStudents();
        return ResponseEntity.ok(students);
    }

    /**
     * Get student by ID
     */
    @GetMapping("/{id}")
    @Operation(
            summary = "Retrieve student by ID",
            description = "Fetch a specific student record by their unique ID. Returns 404 if student not found."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Student found and retrieved successfully",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = Student.class),
                            examples = @ExampleObject(
                                    value = "{\"id\": 1, \"name\": \"John Doe\", \"email\": \"john@example.com\", \"course\": \"Full Stack Development\"}"
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Student not found with given ID",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(name = "ErrorResponse"),
                            examples = @ExampleObject(
                                    value = "{\"timestamp\": \"2024-01-15T10:30:00\", \"status\": 404, \"error\": \"NOT_FOUND\", \"message\": \"Student with ID 999 not found\", \"path\": \"/students/999\"}"
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Internal server error"
            )
    })
    public ResponseEntity<Student> getStudentById(
            @Parameter(description = "Student ID to retrieve", example = "1", required = true)
            @PathVariable Long id) {
        Student student = studentService.getStudentById(id);
        return ResponseEntity.ok(student);
    }

    /**
     * Create a new student
     */
    @PostMapping
    @Operation(
            summary = "Create a new student",
            description = "Add a new student to the system. Name, email, and course are required. Email must be unique and valid."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Student created successfully",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = Student.class),
                            examples = @ExampleObject(
                                    value = "{\"id\": 3, \"name\": \"Alice Johnson\", \"email\": \"alice@example.com\", \"course\": \"Mobile Development\"}"
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Validation error - Invalid request body. Possible errors: blank name/email/course, invalid email format, duplicate email",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(name = "ValidationErrorResponse"),
                            examples = @ExampleObject(
                                    value = "{\"timestamp\": \"2024-01-15T10:30:00\", \"status\": 400, \"error\": \"VALIDATION_ERROR\", \"message\": \"Validation failed\", \"path\": \"/students\", \"fieldErrors\": {\"name\": \"Student name cannot be blank\", \"email\": \"Email should be valid\"}}"
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Internal server error"
            )
    })
    public ResponseEntity<Student> createStudent(
            @Valid @RequestBody Student student) {
        Student createdStudent = studentService.createStudent(student);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdStudent);
    }

    /**
     * Update an existing student
     */
    @PutMapping("/{id}")
    @Operation(
            summary = "Update student details",
            description = "Update one or more fields of an existing student. Student ID must exist. Only provided fields will be updated."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Student updated successfully",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = Student.class),
                            examples = @ExampleObject(
                                    value = "{\"id\": 1, \"name\": \"John Updated\", \"email\": \"john.updated@example.com\", \"course\": \"Advanced Full Stack\"}"
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Student not found with given ID",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(name = "ErrorResponse"),
                            examples = @ExampleObject(
                                    value = "{\"timestamp\": \"2024-01-15T10:30:00\", \"status\": 404, \"error\": \"NOT_FOUND\", \"message\": \"Student with ID 999 not found\", \"path\": \"/students/999\"}"
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Validation error - Invalid email format or blank fields",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(name = "ValidationErrorResponse")
                    )
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Internal server error"
            )
    })
    public ResponseEntity<Student> updateStudent(
            @Parameter(description = "Student ID to update", example = "1", required = true)
            @PathVariable Long id,
            @Valid @RequestBody Student studentDetails) {
        Student updatedStudent = studentService.updateStudent(id, studentDetails);
        return ResponseEntity.ok(updatedStudent);
    }

    /**
     * Delete a student
     */
    @DeleteMapping("/{id}")
    @Operation(
            summary = "Delete a student",
            description = "Remove a student record from the system. Student ID must exist."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "204",
                    description = "Student deleted successfully (No Content)"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Student not found with given ID",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(name = "ErrorResponse"),
                            examples = @ExampleObject(
                                    value = "{\"timestamp\": \"2024-01-15T10:30:00\", \"status\": 404, \"error\": \"NOT_FOUND\", \"message\": \"Student with ID 999 not found\", \"path\": \"/students/999\"}"
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Internal server error"
            )
    })
    public ResponseEntity<Void> deleteStudent(
            @Parameter(description = "Student ID to delete", example = "1", required = true)
            @PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }

}
