# Employee CRUD API - Request Validation & Exception Handling

## Tóm tắt thay đổi

### 1. **EmployeeRequest DTO**
- File: `src/main/java/com/example/employee/dto/EmployeeRequest.java`
- Chứa validation annotations (JSR-303):
  - `@NotBlank`: Không được để trống
  - `@Email`: Email phải hợp lệ
  - `@Size`: Kích thước ký tự
  - `@Positive`: Salary phải > 0
  - `@NotNull`: Không được null

### 2. **Global Exception Handler**
- File: `src/main/java/com/example/employee/exception/GlobalExceptionHandler.java`
- Xử lý tất cả exception trên ứng dụng:
  - Validation errors → HTTP 400 (Bad Request)
  - Not found errors → HTTP 404 (Not Found)
  - General errors → HTTP 500 (Internal Server Error)

### 3. **ErrorResponse DTO**
- File: `src/main/java/com/example/employee/dto/ErrorResponse.java`
- Định dạng response đối với lỗi:
  - `status`: HTTP status code
  - `message`: Thông báo lỗi
  - `timestamp`: Thời gian lỗi
  - `path`: API path
  - `errors`: Danh sách detailed error messages

---

## Test Cases

**Run tests:**
```powershell
C:\gradle\gradle-8.4\bin\gradle.bat test jacocoTestReport
```

**Test validators:**
1. ✅ `testCreateEmployee` - Create with valid data
2. ✅ `testCreateEmployeeWithInvalidEmail` - Invalid email format
3. ✅ `testCreateEmployeeWithMissingFields` - Missing required fields
4. ✅ `testGetEmployeeByIdNotFound` - Employee không tồn tại
5. ✅ `testUpdateEmployee`, `testDeleteEmployee` - Other CRUD operations

---

## API Examples

### 1. **Create Employee (Valid)**
```bash
curl -X POST http://localhost:8080/api/employees \
  -H "Content-Type: application/json" \
  -d '{
    "firstName":"Nguyen",
    "lastName":"An",
    "email":"an@example.com",
    "position":"Developer",
    "salary":50000
  }'
```

**Response 201 (Created):**
```json
{
  "id": 6,
  "firstName": "Nguyen",
  "lastName": "An",
  "email": "an@example.com",
  "position": "Developer",
  "salary": 50000
}
```

---

### 2. **Create Employee (Invalid Email)**
```bash
curl -X POST http://localhost:8080/api/employees \
  -H "Content-Type: application/json" \
  -d '{
    "firstName":"John",
    "lastName":"Doe",
    "email":"invalid-email",
    "position":"Engineer",
    "salary":60000
  }'
```

**Response 400 (Bad Request):**
```json
{
  "status": 400,
  "message": "Validation failed",
  "timestamp": "2026-05-08T22:30:45.123456",
  "path": "/api/employees",
  "errors": [
    "email: Email phải hợp lệ"
  ]
}
```

---

### 3. **Create Employee (Missing Required Fields)**
```bash
curl -X POST http://localhost:8080/api/employees \
  -H "Content-Type: application/json" \
  -d '{
    "firstName":"John"
  }'
```

**Response 400 (Bad Request):**
```json
{
  "status": 400,
  "message": "Validation failed",
  "timestamp": "2026-05-08T22:30:45.123456",
  "path": "/api/employees",
  "errors": [
    "lastName: Last name không được để trống",
    "email: Email không được để trống",
    "position: Position không được để trống",
    "salary: Salary không được để trống"
  ]
}
```

---

### 4. **Get Employee (Not Found)**
```bash
curl http://localhost:8080/api/employees/999
```

**Response 404 (Not Found):**
```json
{
  "status": 404,
  "message": "Employee not found",
  "timestamp": "2026-05-08T22:30:45.123456",
  "path": "/api/employees/999"
}
```

---

### 5. **Update Employee**
```bash
curl -X PUT http://localhost:8080/api/employees/1 \
  -H "Content-Type: application/json" \
  -d '{
    "firstName":"Jan",
    "lastName":"Smith",
    "email":"jan@example.com",
    "position":"Senior Developer",
    "salary":75000
  }'
```

---

### 6. **Delete Employee**
```bash
curl -X DELETE http://localhost:8080/api/employees/1
```

---

## Validation Rules

| Field | Rules |
|-------|-------|
| firstName | Bắt buộc, 2-50 ký tự |
| lastName | Bắt buộc, 2-50 ký tự |
| email | Bắt buộc, phải hợp lệ (format email) |
| position | Bắt buộc, 2-100 ký tự |
| salary | Bắt buộc, > 0 |

---

## Build & Run

```powershell
# Build
C:\gradle\gradle-8.4\bin\gradle.bat build

# Run
C:\gradle\gradle-8.4\bin\gradle.bat bootRun

# Test + Coverage
C:\gradle\gradle-8.4\bin\gradle.bat test jacocoTestReport

# View Jacoco Report
# Mở file: build\reports\jacoco\test\html\index.html
```

---

## Project Structure

```
src/
├── main/java/com/example/employee/
│   ├── controller/EmployeeController.java (sử dụng @Valid EmployeeRequest)
│   ├── service/EmployeeService.java
│   ├── model/Employee.java
│   ├── repository/EmployeeRepository.java
│   ├── dto/
│   │   ├── EmployeeRequest.java (validation)
│   │   └── ErrorResponse.java (error format)
│   ├── exception/GlobalExceptionHandler.java (global error handling)
│   └── EmployeeApplication.java
├── resources/
│   ├── application.properties
│   └── data.sql
└── test/
    ├── java/com/example/employee/controller/EmployeeControllerTest.java (8 test cases)
    └── resources/test-data.sql
```

---

## Dependency Added

- `spring-boot-starter-validation` - JSR-303 validation

---

**All tests passed! ✅**

