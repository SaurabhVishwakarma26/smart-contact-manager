# 🔐 User Service

**Port:** 8001  
**Purpose:** Authentication & User Management  
**Status:** ✅ COMPLETE

---

## 📋 Overview

The User Service handles all authentication-related operations including user registration, login, profile management, and JWT token generation/refresh.

---

## 🚀 Quick Setup

### Prerequisites
- Java 21+
- Maven 3.9+
- PostgreSQL 15 (running via docker-compose)

### Build Service
```bash
cd user-service
mvn clean package -DskipTests
```

### Run Service
```bash
# Option 1: Maven
mvn spring-boot:run

# Option 2: Docker (build locally)
docker build -t scm-user-service:1.0.0 .
docker run -p 8001:8001 scm-user-service:1.0.0

# Option 3: Docker Compose (from backend directory)
cd ..
docker-compose up -d user-service
```

### Configuration
```yaml
# application.yml
server.port: 8001
spring.datasource.url: jdbc:postgresql://localhost:5432/scm_user_db
spring.datasource.username: postgres
spring.datasource.password: postgres
spring.data.redis.host: localhost
spring.data.redis.port: 6379
jwt.secret: your-secret-key
jwt.expiry: 900000  # 15 minutes
```

---

## 📊 Database Tables

- `users` - User accounts with all profile information
- `refresh_tokens` - JWT refresh token management

---

## 🔑 Authentication

All endpoints (except /auth/signup and /auth/login) require JWT Bearer token:
```
Authorization: Bearer <JWT_TOKEN>
```

---

## 📡 API Endpoints (8 Total)

### 1. User Registration
```
POST /api/v1/auth/signup
Content-Type: application/json
No Authorization Required

Request:
{
  "email": "user@example.com",
  "username": "john_doe",
  "password": "SecurePass@123",
  "phone": "+1-234-567-8900"
}

Response: 201 Created
{
  "id": 1,
  "email": "user@example.com",
  "token": "eyJhbGciOiJIUzI1NiIs...",
  "refreshToken": "eyJhbGciOiJIUzI1NiIs...",
  "expiresIn": 900000
}
```

### 2. User Login
```
POST /api/v1/auth/login
Content-Type: application/json
No Authorization Required

Request:
{
  "email": "user@example.com",
  "password": "SecurePass@123"
}

Response: 200 OK
{
  "id": 1,
  "email": "user@example.com",
  "token": "eyJhbGciOiJIUzI1NiIs...",
  "refreshToken": "eyJhbGciOiJIUzI1NiIs...",
  "expiresIn": 900000
}
```

### 3. Refresh Token
```
POST /api/v1/auth/refresh-token
Content-Type: application/json
Authorization: Bearer <TOKEN>

Request:
{
  "refreshToken": "eyJhbGciOiJIUzI1NiIs..."
}

Response: 200 OK
{
  "token": "eyJhbGciOiJIUzI1NiIs...",
  "refreshToken": "eyJhbGciOiJIUzI1NiIs...",
  "expiresIn": 900000
}
```

### 4. Logout
```
POST /api/v1/auth/logout
Authorization: Bearer <TOKEN>

Response: 200 OK
{
  "message": "Logged out successfully"
}
```

### 5. Get User Profile
```
GET /api/v1/users/profile
Authorization: Bearer <TOKEN>

Response: 200 OK
{
  "id": 1,
  "email": "user@example.com",
  "username": "john_doe",
  "phone": "+1-234-567-8900",
  "role": "USER",
  "isActive": true,
  "createdAt": "2026-04-18T10:30:00"
}
```

### 6. Get User by ID
```
GET /api/v1/users/{userId}
Authorization: Bearer <TOKEN>

Response: 200 OK
{
  "id": 1,
  "email": "user@example.com",
  "username": "john_doe",
  ...
}
```

### 7. Update User Profile
```
PUT /api/v1/users/profile
Authorization: Bearer <TOKEN>
Content-Type: application/json

Request:
{
  "phone": "+1-987-654-3210",
  "profilePictureUrl": "https://..."
}

Response: 200 OK
{
  "id": 1,
  "email": "user@example.com",
  "phone": "+1-987-654-3210",
  ...
}
```

### 8. Deactivate Account
```
DELETE /api/v1/users/account
Authorization: Bearer <TOKEN>

Response: 200 OK
{
  "message": "Account deactivated successfully"
}
```

---

## 🔐 Security Features

✅ JWT Authentication (15 min expiry)
✅ Refresh Tokens (7 day expiry)
✅ bcrypt Password Hashing (10 rounds)
✅ Spring Security Integration
✅ CORS Configuration
✅ Input Validation

---

## 🧪 Quick Test

```bash
# 1. Signup
curl -X POST http://localhost:8001/api/v1/auth/signup \
  -H "Content-Type: application/json" \
  -d '{
    "email":"test@example.com",
    "username":"testuser",
    "password":"Pass@1234"
  }'

# 2. Login
curl -X POST http://localhost:8001/api/v1/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email":"test@example.com",
    "password":"Pass@1234"
  }'

# 3. Get Profile (replace TOKEN with actual JWT)
curl -X GET http://localhost:8001/api/v1/users/profile \
  -H "Authorization: Bearer TOKEN"
```

---

## 📈 Project Statistics

- **Port:** 8001
- **Endpoints:** 8
- **Database Tables:** 2
- **Java Classes:** 15+
- **Status:** ✅ Production Ready

---

## 📚 Documentation

For complete API reference, see: `/backend/API_REFERENCE.md`
For setup guide, see: `/backend/README.md`

---

