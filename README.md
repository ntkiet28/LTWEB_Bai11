# Spring Security 6 + JWT Demo

Demo ứng dụng Spring Security 6 với JWT, database authentication và role-based authorization.

## Công nghệ

- **Spring Boot 3.5.6** + **Spring Security 6.x**
- **JWT (Json Web Token)** - Stateless authentication
- **MySQL Database** - User storage
- **Thymeleaf** - Web interface
- **Bootstrap 5** - UI styling
- **Lombok** - Code generation

## Chạy ứng dụng

### 1. Setup Database:
```sql
CREATE DATABASE springb3_security6;
-- Ứng dụng sẽ tự động tạo tables và sample data
```

### 2. Cấu hình database trong `application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/springb3_security6
spring.datasource.username=root
spring.datasource.password=pass123
```

### 3. Chạy:
```bash
mvn spring-boot:run
```

### 4. Truy cập:
- **Web Interface:** http://localhost:8080
- **JWT Test Page:** http://localhost:8080/jwt-test

## Demo Users

| Username | Password | Role    | Quyền truy cập |
|----------|----------|---------|----------------|
| admin    | 123      | ADMIN   | Toàn quyền     |
| editor   | 123      | EDITOR  | Xem + Chỉnh sửa |
| creator  | 123      | CREATOR | Xem + Tạo mới  |
| user     | 123      | USER    | Chỉ xem        |

## Endpoints

### Web Interface:
- **`/`** - Dashboard (cần USER+ role)
- **`/new`** - Tạo mới (cần ADMIN/CREATOR)
- **`/edit/**`** - Chỉnh sửa (cần ADMIN/EDITOR)
- **`/delete/**`** - Xóa (chỉ ADMIN)

### JWT APIs:
- **`POST /api/auth/login`** - Login và nhận JWT token
- **`POST /api/auth/validate`** - Validate token
- **`GET /api/auth/me`** - Thông tin user

## Test JWT với cURL

### 1. Login và lấy token:
```bash
curl -X POST http://localhost:8080/api/auth/login \
-H "Content-Type: application/json" \
-d '{"username":"admin","password":"123"}'
```

### 2. Sử dụng token:
```bash
curl -X GET http://localhost:8080/api/auth/me \
-H "Authorization: Bearer YOUR_JWT_TOKEN"
```