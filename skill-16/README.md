# Student Management API with Swagger/OpenAPI Documentation

## Project Overview

This is a **Full-Stack Student CRUD Application** built with Spring Boot that includes comprehensive **Swagger/OpenAPI documentation**. The API provides RESTful endpoints for managing student records with complete validation, error handling, and interactive API documentation.

## Features

✅ **Complete CRUD Operations** - Create, Read, Update, Delete student records  
✅ **Swagger/OpenAPI Integration** - Interactive API documentation  
✅ **Input Validation** - Email format, required fields, unique constraints  
✅ **Global Exception Handling** - Consistent error responses  
✅ **H2 Database** - In-memory database for development  
✅ **Comprehensive Documentation** - Operation descriptions, example requests, response schemas  

## Project Structure

```
skill-16/
├── pom.xml                                  # Maven configuration with dependencies
├── src/main/java/com/skill16/
│   ├── StudentManagementApplication.java    # Main Spring Boot application
│   ├── config/
│   │   └── SwaggerConfig.java              # Swagger/OpenAPI configuration
│   ├── controller/
│   │   └── StudentController.java          # REST endpoints (CRUD operations)
│   ├── service/
│   │   └── StudentService.java             # Business logic layer
│   ├── entity/
│   │   └── Student.java                    # Student entity model
│   ├── repository/
│   │   └── StudentRepository.java          # JPA repository for data access
│   └── exception/
│       ├── StudentNotFoundException.java    # Custom exception
│       └── GlobalExceptionHandler.java     # Global exception handler
├── src/main/resources/
│   └── application.properties               # Application configuration
└── README.md                                # This file
```

## Technologies Used

| Technology | Version | Purpose |
|-----------|---------|---------|
| Java | 17 | Programming Language |
| Spring Boot | 3.2.0 | Web Framework |
| Spring Data JPA | 3.2.0 | ORM & Database Access |
| H2 Database | Latest | In-Memory Database |
| Spring Validation | 3.2.0 | Input Validation |
| SpringDoc OpenAPI | 2.1.0 | Swagger/OpenAPI Integration |
| Lombok | Latest | Reduce Boilerplate Code |
| Maven | 3.8+ | Build Tool |

## Prerequisites

- **Java JDK 17+** installed and configured
- **Maven 3.8+** installed
- A code editor (VS Code, IntelliJ IDEA, Eclipse, etc.)

## Installation & Setup

### 1. Clone or Extract the Project
```bash
# Navigate to the project directory
cd d:\SEM\ 4\Full\ Stack\SpringBootPrograms\skill-16
```

### 2. Build the Project
```bash
# Build using Maven (downloads all dependencies)
mvn clean install

# Or just compile without running tests
mvn clean compile
```

### 3. Run the Application
```bash
# Option 1: Using Maven
mvn spring-boot:run

# Option 2: Using Java directly (after building)
java -jar target/student-management-api-1.0.0.jar

# Option 3: Run from IDE
# Right-click on StudentManagementApplication.java → Run As → Java Application
```

### 4. Access the Application

Once the application is running, you should see:

```
========================================
Student Management API is running!
========================================
📚 Swagger UI: http://localhost:8080/swagger-ui.html
📘 API Docs: http://localhost:8080/v3/api-docs
========================================
```

## Available Endpoints

All endpoints follow REST conventions and are fully documented in Swagger UI.

### 1. **Add a New Student** (POST)
```
POST http://localhost:8080/students
Content-Type: application/json

Request Body:
{
  "name": "John Doe",
  "email": "john.doe@example.com",
  "course": "Full Stack Development"
}

Response (201 Created):
{
  "id": 1,
  "name": "John Doe",
  "email": "john.doe@example.com",
  "course": "Full Stack Development"
}
```

### 2. **Get All Students** (GET)
```
GET http://localhost:8080/students

Response (200 OK):
[
  {
    "id": 1,
    "name": "John Doe",
    "email": "john.doe@example.com",
    "course": "Full Stack Development"
  },
  {
    "id": 2,
    "name": "Jane Smith",
    "email": "jane.smith@example.com",
    "course": "Data Science"
  }
]
```

### 3. **Get Student by ID** (GET)
```
GET http://localhost:8080/students/1

Response (200 OK):
{
  "id": 1,
  "name": "John Doe",
  "email": "john.doe@example.com",
  "course": "Full Stack Development"
}

Response with Invalid ID (404 Not Found):
{
  "timestamp": "2024-01-15T10:30:00",
  "status": 404,
  "error": "NOT_FOUND",
  "message": "Student with ID 999 not found",
  "path": "/students/999"
}
```

### 4. **Update Student** (PUT)
```
PUT http://localhost:8080/students/1
Content-Type: application/json

Request Body:
{
  "name": "John Updated",
  "email": "john.updated@example.com",
  "course": "Advanced Full Stack"
}

Response (200 OK):
{
  "id": 1,
  "name": "John Updated",
  "email": "john.updated@example.com",
  "course": "Advanced Full Stack"
}
```

### 5. **Delete Student** (DELETE)
```
DELETE http://localhost:8080/students/1

Response (204 No Content):
(Empty body)
```

## Testing Through Swagger UI

### Step-by-Step Guide

#### A. Add a New Student
1. Open **Swagger UI**: http://localhost:8080/swagger-ui.html
2. Click on **POST /students** section
3. Click **"Try it out"** button
4. Enter the following JSON in the request body:
```json
{
  "name": "Alice Johnson",
  "email": "alice@example.com",
  "course": "Mobile Development"
}
```
5. Click **"Execute"**
6. Verify the response shows **Status 201** with the created student data

#### B. View All Students
1. Click on **GET /students** section
2. Click **"Try it out"**
3. Click **"Execute"**
4. Verify you see all students in the response

#### C. Get Student by ID
1. Click on **GET /students/{id}** section
2. Click **"Try it out"**
3. Enter **1** in the `id` parameter
4. Click **"Execute"**
5. Verify you see the student with ID 1

#### D. Update Student Details
1. Click on **PUT /students/{id}** section
2. Click **"Try it out"**
3. Enter **1** in the `id` parameter
4. Enter updated JSON in the request body:
```json
{
  "name": "Alice Updated",
  "email": "alice.updated@example.com",
  "course": "Advanced Mobile Development"
}
```
5. Click **"Execute"**
6. Verify the response shows updated data with **Status 200**

#### E. Delete Student
1. Click on **DELETE /students/{id}** section
2. Click **"Try it out"**
3. Enter **1** in the `id` parameter
4. Click **"Execute"**
5. Verify the response shows **Status 204** (No Content)

#### F. Test Invalid ID (Not Found Error)
1. Click on **GET /students/{id}** section
2. Click **"Try it out"**
3. Enter **999** in the `id` parameter (a non-existent ID)
4. Click **"Execute"**
5. Verify you see a **Status 404** error response with message:
```json
{
  "timestamp": "2024-01-15T10:30:00",
  "status": 404,
  "error": "NOT_FOUND",
  "message": "Student with ID 999 not found",
  "path": "/students/999"
}
```

#### G. Test Validation Errors
1. Click on **POST /students** section
2. Click **"Try it out"**
3. Enter invalid JSON (e.g., missing fields or invalid email):
```json
{
  "name": "",
  "email": "invalid-email",
  "course": ""
}
```
4. Click **"Execute"**
5. Verify you see **Status 400** with validation error details:
```json
{
  "timestamp": "2024-01-15T10:30:00",
  "status": 400,
  "error": "VALIDATION_ERROR",
  "message": "Validation failed for request parameters",
  "path": "/students",
  "fieldErrors": {
    "name": "Student name cannot be blank",
    "email": "Email should be valid",
    "course": "Course cannot be blank"
  }
}
```

## Swagger UI Features

### Schema Definitions
The **Schemas** section displays:
- **Student**: Complete student model with all fields
- **ErrorResponse**: Error response format
- **ValidationErrorResponse**: Validation error format with field details

### Model Fields with Descriptions
Each field in the Student model shows:
- **Description**: What the field represents
- **Example**: Sample value
- **Constraints**: Min/max length, required status
- **Format**: Data type (string, email, etc.)

### Example Requests
Each endpoint includes:
- Pre-filled example request bodies
- Expected response structures
- Success and error response examples

## Database (H2)

The application uses an **H2 in-memory database** that:
- Starts fresh each time the application runs
- Contains no persistent data between restarts
- Can be accessed via H2 Console at: http://localhost:8080/h2-console
  - **JDBC URL**: `jdbc:h2:mem:studentdb`
  - **Username**: `sa`
  - **Password**: (leave blank)

## Troubleshooting

### Port 8080 Already in Use
```bash
# Change the port in application.properties
server.port=8090
```

### Dependencies Not Downloaded
```bash
# Clear Maven cache and download dependencies
mvn clean dependency:resolve
```

### Swagger UI Not Loading
1. Verify the application is running
2. Check the logs for errors
3. Ensure **/swagger-ui.html** endpoint is accessible

### Database Issues
1. Clear the H2 database cache
2. Restart the application
3. The database will reinitialize automatically

## API Documentation Standards

This API follows these documentation standards:

✅ **@Operation**: Describes what each endpoint does  
✅ **@ApiResponse**: Documents success and error responses  
✅ **@Schema**: Describes models and fields  
✅ **@Parameter**: Documents path/query parameters  
✅ **@ApiResponses**: Lists all possible response codes  
✅ **Examples**: Includes sample request/response data  

## Additional Resources

- **Spring Boot Documentation**: https://spring.io/projects/spring-boot
- **Swagger/OpenAPI Documentation**: https://swagger.io/specification/
- **SpringDoc OpenAPI**: https://springdoc.org/
- **Spring Data JPA**: https://spring.io/projects/spring-data-jpa

## Author Notes

This project demonstrates:
1. Complete Spring Boot REST API development
2. Swagger/OpenAPI integration for API documentation
3. Input validation with Jakarta validation
4. Global exception handling
5. Service layer architecture
6. JPA database operations

---

**Status**: ✅ Complete and Ready for Testing  
**Last Updated**: January 2024
