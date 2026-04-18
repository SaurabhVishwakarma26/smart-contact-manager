# 🌐 API Gateway

**Port:** 8080  
**Purpose:** Central API Gateway for Request Routing & Load Balancing  
**Status:** ✅ COMPLETE

---

## 📋 Overview

The API Gateway is the single entry point for all client requests. It routes requests to appropriate microservices, handles CORS, provides load balancing, and manages service discovery.

---

## 🚀 Quick Setup

### Prerequisites
- Java 21+
- Maven 3.9+
- All 6 microservices running (8001-8006)

### Build Service
```bash
cd api-gateway
mvn clean package -DskipTests
```

### Run Service
```bash
# Option 1: Maven
mvn spring-boot:run

# Option 2: Docker
docker build -t scm-api-gateway:1.0.0 .
docker run -p 8080:8080 scm-api-gateway:1.0.0

# Option 3: Docker Compose (from backend directory)
cd ..
docker-compose up -d api-gateway
```

### Configuration
```yaml
# application.yml
server.port: 8080
spring.cloud.gateway:
  routes:
    - id: user-service
      uri: http://localhost:8001
      predicates:
        - Path=/api/v1/auth/**, /api/v1/users/**
    
    - id: contact-service
      uri: http://localhost:8002
      predicates:
        - Path=/api/v1/contacts/**
    
    # ... other routes
```

---

## 🔄 Service Routing

All requests to API Gateway are routed to appropriate services:

```
API Gateway (8080)
    │
    ├─── /api/v1/auth/** → User Service (8001)
    ├─── /api/v1/users/** → User Service (8001)
    ├─── /api/v1/contacts/** → Contact Service (8002)
    ├─── /api/v1/groups/** → Group Service (8003)
    ├─── /api/v1/files/** → File Service (8004)
    ├─── /api/v1/messages/** → Message Service (8005)
    ├─── /api/v1/notifications/** → Notification Service (8006)
    └─── /ws/** → WebSocket Services
```

---

## 🔑 Authentication

All endpoints (except signup/login) require JWT Bearer token:
```
Authorization: Bearer <JWT_TOKEN>
```

---

## 📡 API Endpoints (All Routes)

### Routes to User Service
```
POST   /api/v1/auth/signup
POST   /api/v1/auth/login
POST   /api/v1/auth/refresh-token
POST   /api/v1/auth/logout
GET    /api/v1/users/profile
GET    /api/v1/users/{userId}
PUT    /api/v1/users/profile
DELETE /api/v1/users/account
```

### Routes to Contact Service
```
GET    /api/v1/contacts
POST   /api/v1/contacts
GET    /api/v1/contacts/{id}
PUT    /api/v1/contacts/{id}
DELETE /api/v1/contacts/{id}
POST   /api/v1/contacts/bulk-delete
GET    /api/v1/contacts/search
GET    /api/v1/contacts/recent
```

### Routes to Group Service
```
GET    /api/v1/groups
POST   /api/v1/groups
GET    /api/v1/groups/{id}
PUT    /api/v1/groups/{id}
DELETE /api/v1/groups/{id}
POST   /api/v1/groups/{id}/contacts
GET    /api/v1/groups/{id}/contacts
DELETE /api/v1/groups/{id}/contacts/{contactId}
```

### Routes to File Service
```
POST   /api/v1/files/upload-excel
GET    /api/v1/files/{uploadId}/status
GET    /api/v1/files/upload-history
GET    /api/v1/files/download-contacts
GET    /api/v1/files/export-pdf
```

### Routes to Message Service
```
POST   /api/v1/messages/bulk-email
POST   /api/v1/messages/bulk-sms
POST   /api/v1/messages/bulk-whatsapp
GET    /api/v1/messages/history
GET    /api/v1/messages/{messageId}/status
```

### Routes to Notification Service
```
GET    /api/v1/notifications
PUT    /api/v1/notifications/{id}/read
DELETE /api/v1/notifications/{id}
GET    /api/v1/notifications/unread/count
WS     /ws/notifications
```

---

## ✨ Features

✅ Centralized Request Routing
✅ Load Balancing
✅ CORS Configuration
✅ Service Discovery
✅ Request/Response Filtering
✅ Error Handling
✅ WebSocket Support
✅ Rate Limiting Ready

---

## 🧪 Quick Test

```bash
# 1. Signup via Gateway
curl -X POST http://localhost:8080/api/v1/auth/signup \
  -H "Content-Type: application/json" \
  -d '{
    "email":"test@example.com",
    "username":"testuser",
    "password":"Pass@1234"
  }'

# 2. Login via Gateway
curl -X POST http://localhost:8080/api/v1/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email":"test@example.com",
    "password":"Pass@1234"
  }'

# 3. Create Contact via Gateway
curl -X POST http://localhost:8080/api/v1/contacts \
  -H "Authorization: Bearer TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "firstName":"Jane",
    "lastName":"Smith",
    "email":"jane@example.com"
  }'

# 4. WebSocket Connection
ws://localhost:8080/ws/notifications?token=TOKEN
```

---

## 🔐 CORS Configuration

The API Gateway is configured to accept requests from:
```
http://localhost:3000      (React Frontend)
http://localhost:4200      (Angular Frontend)
```

Allowed methods:
```
GET, POST, PUT, DELETE, OPTIONS
```

---

## 📈 Project Statistics

- **Port:** 8080
- **Routes:** 42+ endpoints routed
- **Services:** 6 microservices
- **Java Classes:** 3+
- **Status:** ✅ Production Ready

---

## 🛠️ Technology Used

- Spring Cloud Gateway 4.0.0
- Netflix Zuul (integrated)
- Load Balancing
- Service Discovery

---

## 🌍 Frontend Integration

Connect your frontend to the API Gateway:

```javascript
// React/Angular Example
const API_BASE_URL = 'http://localhost:8080';

// Signup
fetch(`${API_BASE_URL}/api/v1/auth/signup`, {
  method: 'POST',
  headers: {
    'Content-Type': 'application/json'
  },
  body: JSON.stringify({
    email: 'user@example.com',
    username: 'john',
    password: 'Pass@1234'
  })
});

// API Request with Token
fetch(`${API_BASE_URL}/api/v1/contacts`, {
  method: 'GET',
  headers: {
    'Authorization': `Bearer ${token}`,
    'Content-Type': 'application/json'
  }
});
```

---

## 📚 Documentation

For complete API reference, see: `/backend/API_REFERENCE.md`
For setup guide, see: `/backend/README.md`

---

**Last Updated:** April 18, 2026  
**Version:** 1.0.0

