# Project Directory Structure - Complete Layout

## Full File Tree

```
skill-16/
├── .gitignore                           (.gitignore rules for Maven projects)
│
├── pom.xml                              (Maven Project Configuration)
│
├── README.md                            (Comprehensive project documentation)
├── QUICK_START.md                       (Fast 5-minute setup guide)
├── TESTING_GUIDE.md                     (cURL command testing examples)
├── PROJECT_SUMMARY.md                   (Complete feature overview)
├── FILE_STRUCTURE.md                    (This file)
│
└── src/
    ├── main/
    │   ├── java/
    │   │   └── com/skill16/
    │   │       ├── StudentManagementApplication.java
    │   │       │   └── [Main Spring Boot entry point]
    │   │       │
    │   │       ├── config/
    │   │       │   └── SwaggerConfig.java
    │   │       │       └── [OpenAPI/Swagger configuration]
    │   │       │
    │   │       ├── controller/
    │   │       │   └── StudentController.java
    │   │       │       └── [REST endpoints for CRUD operations]
    │   │       │           • POST /students (Create)
    │   │       │           • GET /students (Get all)
    │   │       │           • GET /students/{id} (Get by ID)
    │   │       │           • PUT /students/{id} (Update)
    │   │       │           • DELETE /students/{id} (Delete)
    │   │       │
    │   │       ├── service/
    │   │       │   └── StudentService.java
    │   │       │       └── [Business logic layer]
    │   │       │           • getAllStudents()
    │   │       │           • getStudentById()
    │   │       │           • createStudent()
    │   │       │           • updateStudent()
    │   │       │           • deleteStudent()
    │   │       │
    │   │       ├── entity/
    │   │       │   └── Student.java
    │   │       │       └── [JPA Entity with Swagger annotations]
    │   │       │           Properties:
    │   │       │           • id (Long)
    │   │       │           • name (String)
    │   │       │           • email (String)
    │   │       │           • course (String)
    │   │       │
    │   │       ├── repository/
    │   │       │   └── StudentRepository.java
    │   │       │       └── [Spring Data JPA Repository]
    │   │       │           • Extends JpaRepository<Student, Long>
    │   │       │           • findByEmail()
    │   │       │
    │   │       └── exception/
    │   │           ├── StudentNotFoundException.java
    │   │           │   └── [Custom Runtime Exception]
    │   │           │
    │   │           └── GlobalExceptionHandler.java
    │   │               └── [Global @RestControllerAdvice]
    │   │                   • Handles StudentNotFoundException
    │   │                   • Handles MethodArgumentNotValidException
    │   │                   • Handles generic Exceptions
    │   │                   • ErrorResponse DTO
    │   │                   • ValidationErrorResponse DTO
    │   │
    │   └── resources/
    │       └── application.properties
    │           └── [Spring Boot Application Configuration]
    │               Server: port=8080
    │               Database: H2 in-memory
    │               JPA: auto schema generation (create-drop)
    │               Swagger: paths and settings
    │
    └── test/
        ├── java/
        │   └── (Test classes - can be added here)
        └── resources/
            └── (Test configuration files)
```

---

## 📊 File Statistics

| Category | Count | Details |
|----------|-------|---------|
| **Core Classes** | 6 | Application, Controller, Service, Entity, Repository, Config |
| **Exception Handling** | 2 | Custom exception + global handler |
| **DTOs** | 2 | ErrorResponse, ValidationErrorResponse |
| **Configuration** | 2 | SwaggerConfig.java, application.properties |
| **Documentation** | 5 | README, QUICK_START, TESTING_GUIDE, PROJECT_SUMMARY, FILE_STRUCTURE |
| **Build Config** | 1 | pom.xml (Maven) |
| **Total Source Files** | 16 | Java sources + configuration |

---

## 🔗 File Dependencies

```
StudentManagementApplication.java
  └─ StudentController.java
       └─ StudentService.java
            └─ StudentRepository.java
                 └─ Student.java
            └─ StudentNotFoundException.java
       └─ GlobalExceptionHandler.java

SwaggerConfig.java
  └─ OpenAPI configuration

application.properties
  └─ Runtime configuration
```

---

## 📦 Maven Dependency Tree (Key Dependencies)

```
org.springframework.boot:spring-boot-starter-web:3.2.0
  ├─ spring-webmvc
  ├─ spring-boot-starter-json
  └─ tomcat-embed-core

org.springframework.boot:spring-boot-starter-data-jpa:3.2.0
  ├─ spring-data-jpa
  ├─ hibernate-core
  └─ jakarta.persistence-api

com.h2database:h2
  └─ H2 Database Engine

org.springframework.boot:spring-boot-starter-validation:3.2.0
  ├─ jakarta.validation-api
  └─ hibernate-validator

org.springdoc:springdoc-openapi-starter-webmvc-ui:2.1.0
  ├─ springdoc-openapi-common
  ├─ swagger-ui
  └─ springdoc-openapi-starter-common

org.projectlombok:lombok
  └─ Lombok annotation processing

org.springframework.boot:spring-boot-devtools
  └─ Development tools (live reload, etc.)

org.springframework.boot:spring-boot-starter-test:3.2.0
  ├─ junit
  ├─ mockito
  └─ spring-test
```

---

## 🗂️ Package Structure

### com.skill16
Root package for the application

### com.skill16.config
- `SwaggerConfig.java` - OpenAPI/Swagger configuration

### com.skill16.controller
- `StudentController.java` - REST API endpoints

### com.skill16.service
- `StudentService.java` - Business logic

### com.skill16.entity
- `Student.java` - Data model

### com.skill16.repository
- `StudentRepository.java` - Data access layer

### com.skill16.exception
- `StudentNotFoundException.java` - Custom exception
- `GlobalExceptionHandler.java` - Exception handling
- `ErrorResponse.java` - Error response DTO
- `ValidationErrorResponse.java` - Validation error DTO

---

## 📄 Configuration Files

### pom.xml
```xml
<modelVersion>4.0.0</modelVersion>
<groupId>com.skill16</groupId>
<artifactId>student-management-api</artifactId>
<version>1.0.0</version>
<name>Student Management API with Swagger</name>

<parent>
  <groupId>org.springframework.boot</groupId>
  <artifactId>spring-boot-starter-parent</artifactId>
  <version>3.2.0</version>
</parent>

<properties>
  <java.version>17</java.version>
  <springdoc-openapi.version>2.1.0</springdoc-openapi.version>
</properties>

<!-- 10+ dependencies configured -->
```

### application.properties
```properties
spring.application.name=Student Management API
server.port=8080

# JPA Configuration
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.jpa.hibernate.ddl-auto=create-drop
spring.jpa.show-sql=true

# H2 Database
spring.datasource.url=jdbc:h2:mem:studentdb

# Swagger Configuration
springdoc.api-docs.path=/api-docs
springdoc.swagger-ui.path=/swagger-ui.html
springdoc.swagger-ui.enabled=true
```

---

## 🎯 Key Files by Functionality

### API Endpoints
- **StudentController.java** - 5 CRUD endpoints with complete Swagger documentation

### Data Access
- **Student.java** - Entity with JPA & validation annotations
- **StudentRepository.java** - Data access interface

### Business Logic
- **StudentService.java** - Service layer with CRUD operations

### Configuration
- **SwaggerConfig.java** - OpenAPI documentation setup
- **application.properties** - Application settings

### Error Handling
- **GlobalExceptionHandler.java** - Centralized exception handling
- **StudentNotFoundException.java** - Custom exception

### Documentation
- **README.md** - Complete guide
- **QUICK_START.md** - Fast setup
- **TESTING_GUIDE.md** - Testing examples
- **PROJECT_SUMMARY.md** - Feature overview

---

## 🚀 Running from Each File

### To Start Application:
1. Open **StudentManagementApplication.java**
2. Run main() method
3. See console output with Swagger URLs

### To Make API Calls:
1. Use **StudentController.java** endpoints
2. Routes through **StudentService.java**
3. Data access via **StudentRepository.java**
4. Stored in **H2 Database** (via Student entity)

### To View Documentation:
1. Generated from **SwaggerConfig.java**
2. Available at **application.properties** → springdoc.swagger-ui.path
3. Endpoint descriptions in **StudentController.java** → @Operation

### To Handle Errors:
1. Caught by **GlobalExceptionHandler.java**
2. Custom error for **StudentNotFoundException.java**
3. Response objects defined in GlobalExceptionHandler

---

## 📋 File Checklist

- ✅ StudentManagementApplication.java
- ✅ SwaggerConfig.java
- ✅ StudentController.java (5 endpoints documented)
- ✅ StudentService.java (5 methods)
- ✅ Student.java (4 fields documented)
- ✅ StudentRepository.java
- ✅ StudentNotFoundException.java
- ✅ GlobalExceptionHandler.java (with DTOs)
- ✅ pom.xml (all dependencies)
- ✅ application.properties
- ✅ README.md (comprehensive)
- ✅ QUICK_START.md
- ✅ TESTING_GUIDE.md
- ✅ PROJECT_SUMMARY.md
- ✅ FILE_STRUCTURE.md (this file)
- ✅ .gitignore

---

## 🔍 Quick File Locations

| Task | File | Line |
|------|------|------|
| Add dependency | pom.xml | Look for `<dependency>` tags |
| Change port | application.properties | `server.port=8080` |
| Add endpoint | StudentController.java | Add `@RequestMapping` method |
| Customize API docs | SwaggerConfig.java | Modify `customOpenAPI()` bean |
| Add business logic | StudentService.java | Add method to class |
| Add validation | Student.java | Add annotation to field |
| Handle new error | GlobalExceptionHandler.java | Add `@ExceptionHandler` method |

---

**File Organization**: 📦 Modular, clean, professional  
**Total Files**: 16 core files + 5 documentation files  
**Lines of Code**: ~1500+ total  
**Setup Time**: < 5 minutes
