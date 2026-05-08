# AOP Logging & Internationalization (i18n)

## 📋 Overview

Added Aspect-Oriented Programming (AOP) for automatic logging of all API calls with support for multiple languages (English & Vietnamese).

---

## 🎯 Features

### 1. **Automatic API Logging with AOP**
- Logs every API call automatically (start & end)
- Captures HTTP method, URI, response time, and HTTP status
- Supports error handling with exception logging
- Tracks execution time in milliseconds

### 2. **Internationalization (i18n)**
- Two language support: **English** (en) and **Vietnamese** (vi)
- Language detection based on `Accept-Language` HTTP header
- Default to English if header not provided

### 3. **Message Management**
- Centralized message keys in `MessageKey` constant class
- Resource properties files for each language
- `MessageService` for retrieving and formatting messages

---

## 📁 Files Created

### 1. **Aspect Class**
**File**: `aspect/LoggingAspect.java`
- Intercepts all controller methods
- Logs API start, end, and errors
- Detects language from request header
- Measures response time

### 2. **Message Files**
**Files**: 
- `resources/messages_en.properties` - English messages
- `resources/messages_vi.properties` - Vietnamese messages

**Categories**:
- API Call Messages (start, end, error)
- HTTP Method Messages (GET, POST, PUT, DELETE)
- Success Messages (create, update, delete)
- Validation/Error Messages

### 3. **Utility Classes**
**File**: `constant/MessageKey.java`
- Contains all message key constants
- Centralized management of message references

**File**: `service/MessageService.java`
- Loads messages from resource bundles
- Provides methods for different locales
- Fallback to message key if translation not found

---

## 📝 Log Output Examples

### English Logs (Accept-Language: en)

```
2026-05-08 22:40:15.123  INFO 12345 --- [nio-8080-exec-1] c.e.e.aspect.LoggingAspect : API Call Started - Method: GET, URI: /api/employees, Timestamp: 2026-05-08 22:40:15
2026-05-08 22:40:15.456  INFO 12345 --- [nio-8080-exec-1] c.e.e.aspect.LoggingAspect : API Call Ended - Method: GET, URI: /api/employees, HTTP Status: 200, Response Time: 333ms, Timestamp: 2026-05-08 22:40:15
```

### Vietnamese Logs (Accept-Language: vi)

```
2026-05-08 22:40:20.123  INFO 12345 --- [nio-8080-exec-2] c.e.e.aspect.LoggingAspect : Yêu cầu API bắt đầu - Phương thức: GET, URI: /api/employees, Thời gian: 2026-05-08 22:40:20
2026-05-08 22:40:20.456  INFO 12345 --- [nio-8080-exec-2] c.e.e.aspect.LoggingAspect : Yêu cầu API kết thúc - Phương thức: GET, URI: /api/employees, HTTP Status: 200, Thời gian xử lý: 333ms, Thời gian: 2026-05-08 22:40:20
```

---

## 🧪 Testing API with Language Headers

### English Request (Default)
```bash
curl -X GET "http://localhost:8080/api/employees" \
  -H "Accept-Language: en"
```

**Log Output (English)**:
```
API Call Started - Method: GET, URI: /api/employees, Timestamp: 2026-05-08 22:40:15
API Call Ended - Method: GET, URI: /api/employees, HTTP Status: 200, Response Time: 50ms, Timestamp: 2026-05-08 22:40:15
```

---

### Vietnamese Request
```bash
curl -X GET "http://localhost:8080/api/employees" \
  -H "Accept-Language: vi"
```

**Log Output (Vietnamese)**:
```
Yêu cầu API bắt đầu - Phương thức: GET, URI: /api/employees, Thời gian: 2026-05-08 22:40:20
Yêu cầu API kết thúc - Phương thức: GET, URI: /api/employees, HTTP Status: 200, Thời gian xử lý: 50ms, Thời gian: 2026-05-08 22:40:20
```

---

### POST Request (Create Employee)
```bash
curl -X POST "http://localhost:8080/api/employees" \
  -H "Content-Type: application/json" \
  -H "Accept-Language: vi" \
  -d '{
    "firstName": "Nguyen",
    "lastName": "An",
    "email": "an@example.com",
    "position": "Developer",
    "salary": 50000
  }'
```

**Log Output (Vietnamese)**:
```
Yêu cầu API bắt đầu - Phương thức: POST, URI: /api/employees, Thời gian: 2026-05-08 22:40:25
Yêu cầu API kết thúc - Phương thức: POST, URI: /api/employees, HTTP Status: 201, Thời gian xử lý: 124ms, Thời gian: 2026-05-08 22:40:25
```

---

### Error Scenario (Duplicate Email)
```bash
curl -X POST "http://localhost:8080/api/employees" \
  -H "Content-Type: application/json" \
  -H "Accept-Language: vi" \
  -d '{
    "firstName": "Tran",
    "lastName": "Binh",
    "email": "an@example.com",
    "position": "Tester",
    "salary": 45000
  }'
```

**Log Output (Vietnamese)**:
```
Yêu cầu API bắt đầu - Phương thức: POST, URI: /api/employees, Thời gian: 2026-05-08 22:40:30
Lỗi API - Phương thức: POST, URI: /api/employees, Lỗi: Email an@example.com đã tồn tại trong hệ thống, Thời gian: 2026-05-08 22:40:30
Yêu cầu API kết thúc - Phương thức: POST, URI: /api/employees, HTTP Status: 409, Thời gian xử lý: 85ms, Thời gian: 2026-05-08 22:40:30
```

---

## 🔐 Message Keys Reference

### API Call Messages
| Key | English | Vietnamese |
|-----|---------|------------|
| `api.start` | API Call Started | Yêu cầu API bắt đầu |
| `api.end` | API Call Ended | Yêu cầu API kết thúc |
| `api.error` | API Call Error | Lỗi API |

### HTTP Methods
| Key | Value |
|-----|-------|
| `method.get` | GET |
| `method.post` | POST |
| `method.put` | PUT |
| `method.delete` | DELETE |

### Success Messages
| Key | English | Vietnamese |
|-----|---------|------------|
| `employee.create.success` | Employee created successfully | Employee được tạo thành công |
| `employee.update.success` | Employee updated successfully | Employee được cập nhật thành công |
| `employee.delete.success` | Employee deleted successfully | Employee được xóa thành công |

### Validation Messages
| Key | English | Vietnamese |
|-----|---------|------------|
| `employee.not.found` | Employee with id {0} not found | Employee với id {0} không tồn tại |
| `employee.email.duplicate` | Email {0} already exists | Email {0} đã tồn tại trong hệ thống |

---

## 🔧 Configuration

### application.properties

```properties
# AOP Configuration
spring.aop.auto=true
spring.aop.proxy-target-class=true

# Logging Levels
logging.level.com.example.employee.aspect.LoggingAspect=INFO
logging.level.com.example.employee=DEBUG
```

### Supported Languages

- **English**: Default, use `Accept-Language: en`
- **Vietnamese**: Use `Accept-Language: vi`

---

## 🏗️ Project Structure

```
src/main/
├── java/com/example/employee/
│   ├── aspect/
│   │   └── LoggingAspect.java (AOP interceptor)
│   ├── service/
│   │   └── MessageService.java (i18n message loader)
│   ├── constant/
│   │   └── MessageKey.java (message key constants)
│   └── ...
└── resources/
    ├── messages_en.properties (English messages)
    ├── messages_vi.properties (Vietnamese messages)
    └── application.properties (config with AOP settings)
```

---

## 📊 Dependencies

- **spring-boot-starter-aop** - AspectJ AOP support
- **Lombok** - Annotation processing with @Slf4j
- **ResourceBundleMessageSource** - Built-in i18n support

---

## 🚀 Build & Run

```powershell
# Build
C:\gradle\gradle-8.4\bin\gradle.bat build

# Run with bootRun (logs visible in console)
C:\gradle\gradle-8.4\bin\gradle.bat bootRun

# Run JAR
java -jar build\libs\employee-crud-0.0.1-SNAPSHOT.jar
```

---

## ✨ Summary

✅ **AOP Logging** - Automatic start/end/error logging for all APIs
✅ **Internationalization** - English & Vietnamese support
✅ **Message Management** - Centralized message keys and resources
✅ **Language Detection** - Automatic language selection from HTTP headers
✅ **Response Time Tracking** - Logs request duration in milliseconds
✅ **Graceful Error Handling** - Exception logging with status codes

**All tests passing! Ready for production! 🚀**

