# Employee CRUD API - Service Level Validation & Pagination

## 📋 Thay đổi

### 1. **Service Level Validation**

#### Email Duplicate Validation
- **CREATE**: Khi thêm employee mới, kiểm tra email có bị duplicate không
  - Exception: `EmailAlreadyExistsException` (409 Conflict)
- **UPDATE**: Khi update email, kiểm tra email có bị sử dụng bởi employee khác không
  - Exception: `EmailAlreadyExistsException` (409 Conflict)
- **DELETE**: Kiểm tra employee có tồn tại không
  - Exception: `ResponseStatusException` (404 Not Found)

#### Implementation
- **Repository**: Thêm `findByEmail(String email)` method
- **Service**: Thêm validation logic trong `save()` và `update()`
- **Exception Handler**: Xử lý `EmailAlreadyExistsException` → 409 Conflict

### 2. **Pagination Support**

**Endpoint**: `GET /api/employees/paginated?page=0&size=5&sort=id,desc`

**Parameters**:
- `page`: Số trang (bắt đầu từ 0)
- `size`: Số record trên 1 trang (mặc định 20)
- `sort`: Sắp xếp (format: `field,asc|field,desc`)

**Response Format**:
```json
{
  "content": [...],           // Danh sách employees
  "pageable": {
    "pageNumber": 0,
    "pageSize": 5
  },
  "totalElements": 10,        // Tổng record
  "totalPages": 2,            // Tổng trang
  "number": 0,
  "size": 5,
  "empty": false
}
```

### 3. **New Exception Class**

**File**: `exception/EmailAlreadyExistsException.java`
- Custom exception cho email duplicate
- Được handle bởi `GlobalExceptionHandler` → 409 Conflict

---

## 🧪 Test Cases (13 tests, all passing)

| Test Name | Purpose | Expected Result |
|-----------|---------|-----------------|
| `testGetAllEmployees` | Get all employees | 200 OK |
| `testGetAllEmployeesPaginated` | Get employees with pagination | 200 OK + Page object |
| `testCreateEmployee` | Create valid employee | 201 Created |
| `testCreateEmployeeWithDuplicateEmail` | Create with duplicate email | 409 Conflict |
| `testCreateEmployeeWithInvalidEmail` | Create with invalid email format | 400 Bad Request |
| `testCreateEmployeeWithMissingFields` | Create with missing required fields | 400 Bad Request |
| `testGetEmployeeById` | Get employee by id | 200 OK |
| `testUpdateEmployee` | Update employee | 200 OK |
| `testUpdateEmployeeWithDuplicateEmail` | Update with duplicate email | 409 Conflict |
| `testGetEmployeeByIdNotFound` | Get non-existent employee | 404 Not Found |
| `testUpdateEmployeeNotFound` | Update non-existent employee | 404 Not Found |
| `testDeleteEmployee` | Delete employee | 204 No Content |
| `testDeleteEmployeeNotFound` | Delete non-existent employee | 404 Not Found |

---

## 📌 API Examples

### 1. **Create Employee (Valid)**
```bash
curl -X POST http://localhost:8080/api/employees \
  -H "Content-Type: application/json" \
  -d '{
    "firstName":"Nguyen",
    "lastName":"An",
    "email":"an123@example.com",
    "position":"Developer",
    "salary":50000
  }'
```

**Response 201:**
```json
{
  "id": 1,
  "firstName": "Nguyen",
  "lastName": "An",
  "email": "an123@example.com",
  "position": "Developer",
  "salary": 50000
}
```

---

### 2. **Create Employee (Duplicate Email)**
```bash
curl -X POST http://localhost:8080/api/employees \
  -H "Content-Type: application/json" \
  -d '{
    "firstName":"Tran",
    "lastName":"Binh",
    "email":"an123@example.com",
    "position":"Tester",
    "salary":45000
  }'
```

**Response 409 (Conflict):**
```json
{
  "status": 409,
  "message": "Email conflict",
  "timestamp": "2026-05-08T22:35:00.000000",
  "path": "/api/employees",
  "errors": [
    "Email 'an123@example.com' đã tồn tại trong hệ thống"
  ]
}
```

---

### 3. **Get All Employees (Paginated)**
```bash
curl "http://localhost:8080/api/employees/paginated?page=0&size=3&sort=salary,desc"
```

**Response 200:**
```json
{
  "content": [
    {
      "id": 2,
      "firstName": "Tran",
      "lastName": "Binh",
      "email": "binh.tran@example.com",
      "position": "Manager",
      "salary": 70000
    },
    {
      "id": 1,
      "firstName": "Nguyen",
      "lastName": "An",
      "email": "an.nguyen@example.com",
      "position": "Developer",
      "salary": 50000
    }
  ],
  "pageable": {
    "sort": {
      "sorted": true,
      "unsorted": false
    },
    "offset": 0,
    "pageNumber": 0,
    "pageSize": 3,
    "paged": true,
    "unpaged": false
  },
  "totalElements": 5,
  "totalPages": 2,
  "last": false,
  "size": 3,
  "number": 0,
  "sort": {
    "sorted": true,
    "unsorted": false
  },
  "numberOfElements": 3,
  "first": true,
  "empty": false
}
```

---

### 4. **Update Employee (Valid)**
```bash
curl -X PUT http://localhost:8080/api/employees/1 \
  -H "Content-Type: application/json" \
  -d '{
    "firstName":"Nguyen",
    "lastName":"An",
    "email":"an.updated@example.com",
    "position":"Senior Developer",
    "salary":75000
  }'
```

**Response 200:**
```json
{
  "id": 1,
  "firstName": "Nguyen",
  "lastName": "An",
  "email": "an.updated@example.com",
  "position": "Senior Developer",
  "salary": 75000
}
```

---

### 5. **Update Employee (Not Found)**
```bash
curl -X PUT http://localhost:8080/api/employees/999 \
  -H "Content-Type: application/json" \
  -d '{
    "firstName":"John",
    "lastName":"Doe",
    "email":"john@example.com",
    "position":"Engineer",
    "salary":60000
  }'
```

**Response 404:**
```json
{
  "status": 404,
  "message": "Employee với id 999 không tồn tại",
  "timestamp": "2026-05-08T22:35:00.000000",
  "path": "/api/employees/999"
}
```

---

### 6. **Delete Employee (Not Found)**
```bash
curl -X DELETE http://localhost:8080/api/employees/999
```

**Response 404:**
```json
{
  "status": 404,
  "message": "Employee với id 999 không tồn tại",
  "timestamp": "2026-05-08T22:35:00.000000",
  "path": "/api/employees/999"
}
```

---

## 🏗️ Project Structure

```
src/
├── main/java/com/example/employee/
│   ├── controller/EmployeeController.java
│   │   ├── GET /api/employees → getAll()
│   │   ├── GET /api/employees/paginated → getAllPaginated(Pageable)
│   │   ├── GET /api/employees/{id} → getById()
│   │   ├── POST /api/employees → create()
│   │   ├── PUT /api/employees/{id} → update()
│   │   └── DELETE /api/employees/{id} → delete()
│   ├── service/EmployeeService.java
│   │   ├── findAll() → List<Employee>
│   │   ├── findAllWithPaging(Pageable) → Page<Employee>
│   │   ├── findById(Long) → Optional<Employee>
│   │   ├── save(Employee) → Employee (with email validation)
│   │   ├── update(Long, Employee) → Employee (with email & existence check)
│   │   └── deleteById(Long) → void (with existence check)
│   ├── repository/EmployeeRepository.java
│   │   ├── findByEmail(String) → Optional<Employee>
│   │   └── findAll(Pageable) → Page<Employee>
│   ├── model/Employee.java
│   ├── dto/
│   │   ├── EmployeeRequest.java (validation)
│   │   └── ErrorResponse.java
│   ├── exception/
│   │   ├── GlobalExceptionHandler.java
│   │   └── EmailAlreadyExistsException.java
│   └── EmployeeApplication.java
└── test/
    ├── java/com/example/employee/controller/EmployeeControllerTest.java (13 tests)
    └── resources/test-data.sql
```

---

## 🔧 Build & Run

```powershell
# Build
C:\gradle\gradle-8.4\bin\gradle.bat build

# Run
C:\gradle\gradle-8.4\bin\gradle.bat bootRun

# Test + Coverage
C:\gradle\gradle-8.4\bin\gradle.bat test jacocoTestReport

# View Coverage
# Mở: build\reports\jacoco\test\html\index.html
```

---

## ✨ Features Summary

✅ **Email Duplicate Validation** - Prevents duplicate emails in database
✅ **Not Found Detection** - Validates existence before update/delete
✅ **Pagination Support** - Efficient large dataset handling
✅ **Global Exception Handler** - Consistent error responses
✅ **Comprehensive Test Coverage** - 13 test cases covering all scenarios
✅ **Lombok** - No boilerplate getter/setter code
✅ **Jacoco** - Code coverage reporting

---

**All tests passing! Ready for production! 🚀**

