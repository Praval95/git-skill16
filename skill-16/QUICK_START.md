# Quick Start Guide - Skill 16: Swagger/OpenAPI Documentation

## 🚀 Quick Setup (5 minutes)

### 1. Build the Project
```bash
cd d:\SEM\ 4\Full\ Stack\SpringBootPrograms\skill-16
mvn clean install
```

### 2. Run the Application
```bash
mvn spring-boot:run
```

### 3. Open Swagger UI
```
http://localhost:8080/swagger-ui.html
```

## 📋 What's Included

### Main Application Files

| File | Purpose |
|------|---------|
| **StudentManagementApplication.java** | Main Spring Boot entry point |
| **StudentController.java** | REST endpoints for CRUD operations |
| **StudentService.java** | Business logic layer |
| **Student.java** | Entity model with Swagger annotations |
| **StudentRepository.java** | JPA repository for database operations |
| **SwaggerConfig.java** | OpenAPI/Swagger configuration |
| **GlobalExceptionHandler.java** | Global exception handling with error responses |

### Configuration Files

| File | Purpose |
|------|---------|
| **pom.xml** | Maven dependencies (Spring Boot, JPA, Swagger, Validation) |
| **application.properties** | App config (port, database, Swagger paths) |

## 🎯 API Endpoints Summary

| Method | Endpoint | Purpose | Status Code |
|--------|----------|---------|------------|
| POST | `/students` | Create new student | 201 |
| GET | `/students` | Get all students | 200 |
| GET | `/students/{id}` | Get student by ID | 200 |
| PUT | `/students/{id}` | Update student | 200 |
| DELETE | `/students/{id}` | Delete student | 204 |

## ✅ Testing Checklist

In Swagger UI, test:
- [ ] **POST /students** - Add "John Doe" (john@example.com, Full Stack)
- [ ] **GET /students** - View all students
- [ ] **GET /students/{id}** - Get student with ID 1
- [ ] **PUT /students/{id}** - Update student name
- [ ] **DELETE /students/{id}** - Delete student
- [ ] **GET /students/999** - Test 404 Not Found error
- [ ] **POST /students** with blank name - Test validation error

## 📊 Student Model (Schema)

```json
{
  "id": 1,
  "name": "John Doe",
  "email": "john@example.com",
  "course": "Full Stack Development"
}
```

### Field Constraints:
- **id**: Auto-generated, read-only
- **name**: Required, 1-100 chars
- **email**: Required, unique, valid email format
- **course**: Required, 1-100 chars

## 🔍 Swagger UI Sections

1. **Student Management** - All CRUD endpoints
2. **Schemas** - Student model, Error responses
3. **API Docs JSON** - Full OpenAPI specification

## 🐛 Common Issues & Solutions

| Problem | Solution |
|---------|----------|
| Port 8080 in use | Change `server.port=8090` in application.properties |
| Dependencies error | Run `mvn clean install` |
| H2 database error | Database auto-creates on startup |
| Swagger not showing | Refresh browser, check http://localhost:8080/swagger-ui.html |

## 📝 Key Features

✅ **Complete CRUD Operations** - All 5 endpoints implemented  
✅ **Input Validation** - Email format, required fields, unique constraints  
✅ **Error Handling** - Global exception handler with detailed messages  
✅ **Swagger Documentation** - All endpoints with descriptions & examples  
✅ **Auto-generated Schemas** - Student model displayed in Swagger  
✅ **Response Examples** - Success, error, and validation responses shown  
✅ **H2 In-Memory Database** - No external DB setup needed  

## 📚 Additional Resources

- **Full Documentation**: See README.md in project root
- **Swagger/OpenAPI Spec**: http://localhost:8080/v3/api-docs
- **H2 Console**: http://localhost:8080/h2-console (if needed)

---

🎉 **Project Status**: ✅ Complete and Ready  
💡 **Next Steps**: Run it, test with Swagger UI, review the generated documentation
