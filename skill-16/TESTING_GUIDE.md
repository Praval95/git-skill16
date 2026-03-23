# API Testing Guide - Using cURL Commands

This guide shows how to test all Student CRUD endpoints using cURL commands from the command line.

## Prerequisites
- Application is running on `http://localhost:8080`
- You have `curl` installed (Windows: use PowerShell or Git Bash)

---

## 1. Add a New Student (POST)

### Success Case
```powershell
# PowerShell
$body = @{
    name = "John Doe"
    email = "john.doe@example.com"
    course = "Full Stack Development"
} | ConvertTo-Json

curl -X POST http://localhost:8080/students `
  -H "Content-Type: application/json" `
  -d $body
```

**Expected Response (201 Created):**
```json
{
  "id": 1,
  "name": "John Doe",
  "email": "john.doe@example.com",
  "course": "Full Stack Development"
}
```

### Validation Error Case
```powershell
# Empty name should trigger validation error
$body = @{
    name = ""
    email = "invalid-email"
    course = ""
} | ConvertTo-Json

curl -X POST http://localhost:8080/students `
  -H "Content-Type: application/json" `
  -d $body
```

**Expected Response (400 Bad Request):**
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

---

## 2. Get All Students (GET)

```powershell
curl -X GET http://localhost:8080/students
```

**Expected Response (200 OK):**
```json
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

---

## 3. Get Student by ID (GET)

### Success Case
```powershell
curl -X GET http://localhost:8080/students/1
```

**Expected Response (200 OK):**
```json
{
  "id": 1,
  "name": "John Doe",
  "email": "john.doe@example.com",
  "course": "Full Stack Development"
}
```

### Not Found Case
```powershell
curl -X GET http://localhost:8080/students/999
```

**Expected Response (404 Not Found):**
```json
{
  "timestamp": "2024-01-15T10:30:00",
  "status": 404,
  "error": "NOT_FOUND",
  "message": "Student with ID 999 not found",
  "path": "/students/999"
}
```

---

## 4. Update Student (PUT)

### Update All Fields
```powershell
$body = @{
    name = "John Updated"
    email = "john.updated@example.com"
    course = "Advanced Full Stack Development"
} | ConvertTo-Json

curl -X PUT http://localhost:8080/students/1 `
  -H "Content-Type: application/json" `
  -d $body
```

**Expected Response (200 OK):**
```json
{
  "id": 1,
  "name": "John Updated",
  "email": "john.updated@example.com",
  "course": "Advanced Full Stack Development"
}
```

### Update Partial Fields
```powershell
$body = @{
    name = "John"
} | ConvertTo-Json

curl -X PUT http://localhost:8080/students/1 `
  -H "Content-Type: application/json" `
  -d $body
```

### Invalid ID
```powershell
$body = @{
    name = "Test"
    email = "test@example.com"
    course = "Test Course"
} | ConvertTo-Json

curl -X PUT http://localhost:8080/students/999 `
  -H "Content-Type: application/json" `
  -d $body
```

**Expected Response (404 Not Found):**
```json
{
  "timestamp": "2024-01-15T10:30:00",
  "status": 404,
  "error": "NOT_FOUND",
  "message": "Student with ID 999 not found",
  "path": "/students/999"
}
```

---

## 5. Delete Student (DELETE)

### Success Case
```powershell
curl -X DELETE http://localhost:8080/students/1
```

**Expected Response (204 No Content):**
```
(Empty body, just HTTP status 204)
```

### Invalid ID
```powershell
curl -X DELETE http://localhost:8080/students/999
```

**Expected Response (404 Not Found):**
```json
{
  "timestamp": "2024-01-15T10:30:00",
  "status": 404,
  "error": "NOT_FOUND",
  "message": "Student with ID 999 not found",
  "path": "/students/999"
}
```

---

## 6. Complete Testing Workflow

Run these commands in sequence to test all features:

```powershell
# 1. Create first student
Write-Host "1. Creating first student..."
$body1 = @{ name = "Alice Johnson"; email = "alice@example.com"; course = "Mobile Dev" } | ConvertTo-Json
curl -X POST http://localhost:8080/students -H "Content-Type: application/json" -d $body1

# 2. Create second student
Write-Host "`n2. Creating second student..."
$body2 = @{ name = "Bob Wilson"; email = "bob@example.com"; course = "Data Science" } | ConvertTo-Json
curl -X POST http://localhost:8080/students -H "Content-Type: application/json" -d $body2

# 3. Get all students
Write-Host "`n3. Getting all students..."
curl -X GET http://localhost:8080/students

# 4. Get specific student
Write-Host "`n4. Getting student with ID 1..."
curl -X GET http://localhost:8080/students/1

# 5. Update student
Write-Host "`n5. Updating student 1..."
$body3 = @{ name = "Alice Updated"; course = "Advanced Mobile Dev" } | ConvertTo-Json
curl -X PUT http://localhost:8080/students/1 -H "Content-Type: application/json" -d $body3

# 6. Test 404 error
Write-Host "`n6. Testing 404 error (invalid ID)..."
curl -X GET http://localhost:8080/students/999

# 7. Test validation error
Write-Host "`n7. Testing validation error (empty name)..."
$body4 = @{ name = ""; email = "bad@test.com"; course = "" } | ConvertTo-Json
curl -X POST http://localhost:8080/students -H "Content-Type: application/json" -d $body4

# 8. Delete student
Write-Host "`n8. Deleting student 1..."
curl -X DELETE http://localhost:8080/students/1

# 9. Verify deletion
Write-Host "`n9. Verifying deletion..."
curl -X GET http://localhost:8080/students
```

---

## 7. Field Validation Rules

### Name Field
- ❌ Cannot be blank
- ❌ Cannot be whitespace only
- ✅ Max 100 characters
- ✅ Any alphanumeric characters and spaces

### Email Field
- ❌ Cannot be blank
- ❌ Must be in valid email format (user@domain.com)
- ❌ Must be unique (cannot duplicate existing email)
- ✅ Examples: john@example.com, test.user@domain.co.uk

### Course Field
- ❌ Cannot be blank
- ❌ Cannot be whitespace only
- ✅ Max 100 characters
- ✅ Examples: "Full Stack Development", "Data Science", "Mobile Dev"

---

## 8. HTTP Status Codes

| Code | Status | When Used |
|------|--------|-----------|
| **200** | OK | Successful GET, PUT request |
| **201** | Created | Successful POST request (new student) |
| **204** | No Content | Successful DELETE request |
| **400** | Bad Request | Invalid input, validation error |
| **404** | Not Found | Student ID doesn't exist |
| **500** | Server Error | Internal application error |

---

## 9. Response Headers

All successful responses include:
```
Content-Type: application/json; charset=UTF-8
```

---

## Tips for Testing

1. **Use a JSON formatter**: Response JSON is formatted for readability
2. **Note the ID**: Remember the ID returned from POST to use in subsequent requests
3. **Test edge cases**: Try empty strings, invalid emails, non-existent IDs
4. **Check status codes**: Always verify the HTTP status code, not just the response body
5. **Sequential testing**: Create resources before trying to update/delete them

---

## Alternative Testing Tools

Instead of cURL, you can also use:
- **Postman** - GUI REST client
- **Thunder Client** - VS Code extension
- **REST Client** - VS Code extension
- **Insomnia** - API testing GUI tool
- **swagger-ui.html** - Browser-based (built-in)

---

**Happy Testing!** 🚀
