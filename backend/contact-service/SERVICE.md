# 👥 Contact Service

**Port:** 8002  
**Purpose:** Contact Management (CRUD Operations)  
**Status:** ✅ COMPLETE

---

## 📋 Overview

The Contact Service handles all contact-related operations including creating, reading, updating, deleting, searching, and bulk operations on contacts.

---

## 🚀 Quick Setup

### Prerequisites
- Java 21+
- Maven 3.9+
- PostgreSQL 15 (running via docker-compose)
- User Service running on 8001

### Build Service
```bash
cd contact-service
mvn clean package -DskipTests
```

### Run Service
```bash
# Option 1: Maven
mvn spring-boot:run

# Option 2: Docker
docker build -t scm-contact-service:1.0.0 .
docker run -p 8002:8002 scm-contact-service:1.0.0

# Option 3: Docker Compose (from backend directory)
cd ..
docker-compose up -d contact-service
```

### Configuration
```yaml
# application.yml
server.port: 8002
spring.datasource.url: jdbc:postgresql://localhost:5432/scm_contact_db
spring.datasource.username: postgres
spring.datasource.password: postgres
spring.data.redis.host: localhost
spring.data.redis.port: 6379
```

---

## 📊 Database Tables

- `contacts` - Contact information (soft delete enabled)
- `contact_audit` - Audit logging for changes

---

## 🔑 Authentication

All endpoints require JWT Bearer token:
```
Authorization: Bearer <JWT_TOKEN>
```

---

## 📡 API Endpoints (8 Total)

### 1. Create Contact
```
POST /api/v1/contacts
Authorization: Bearer <TOKEN>
Content-Type: application/json

Request:
{
  "firstName": "Jane",
  "lastName": "Smith",
  "email": "jane@example.com",
  "mobileNumber": "+1-987-654-3210",
  "gender": "FEMALE",
  "dateOfBirth": "1990-05-15",
  "linkedinUrl": "https://linkedin.com/in/jane",
  "instagramHandle": "jane_smith",
  "youtubeChannel": "jane_channel"
}

Response: 201 Created
{
  "id": 1,
  "firstName": "Jane",
  "lastName": "Smith",
  "email": "jane@example.com",
  "createdAt": "2026-04-18T10:30:00"
}
```

### 2. Get All Contacts (Paginated)
```
GET /api/v1/contacts?page=0&size=10&sortBy=createdAt&direction=DESC
Authorization: Bearer <TOKEN>

Response: 200 OK
{
  "content": [
    {
      "id": 1,
      "firstName": "Jane",
      "lastName": "Smith",
      "email": "jane@example.com",
      ...
    }
  ],
  "totalElements": 50,
  "totalPages": 5,
  "currentPage": 0,
  "pageSize": 10
}
```

### 3. Get Contact by ID
```
GET /api/v1/contacts/{id}
Authorization: Bearer <TOKEN>

Response: 200 OK
{
  "id": 1,
  "firstName": "Jane",
  "lastName": "Smith",
  "email": "jane@example.com",
  ...
}
```

### 4. Update Contact
```
PUT /api/v1/contacts/{id}
Authorization: Bearer <TOKEN>
Content-Type: application/json

Request:
{
  "firstName": "Jane",
  "lastName": "Doe",
  "email": "jane.doe@example.com",
  "mobileNumber": "+1-987-654-3210"
}

Response: 200 OK
{
  "id": 1,
  "firstName": "Jane",
  "lastName": "Doe",
  ...
}
```

### 5. Delete Contact
```
DELETE /api/v1/contacts/{id}
Authorization: Bearer <TOKEN>

Response: 200 OK
{
  "message": "Contact deleted successfully"
}
```

### 6. Bulk Delete Contacts
```
POST /api/v1/contacts/bulk-delete
Authorization: Bearer <TOKEN>
Content-Type: application/json

Request:
[1, 2, 3, 4, 5]

Response: 200 OK
{
  "message": "5 contacts deleted successfully"
}
```

### 7. Search Contacts
```
GET /api/v1/contacts/search?query=jane&page=0&size=10
Authorization: Bearer <TOKEN>

Response: 200 OK
{
  "content": [
    {
      "id": 1,
      "firstName": "Jane",
      "lastName": "Smith",
      ...
    }
  ],
  "totalElements": 5,
  "totalPages": 1
}
```

### 8. Get Recent Contacts
```
GET /api/v1/contacts/recent
Authorization: Bearer <TOKEN>

Response: 200 OK
{
  "content": [
    {
      "id": 1,
      "firstName": "Jane",
      "createdAt": "2026-04-18T10:30:00"
    }
  ]
}
```

---

## ✨ Features

✅ Full CRUD Operations
✅ Advanced Search
✅ Pagination & Sorting
✅ Bulk Operations
✅ Soft Delete (data recovery)
✅ User Data Isolation
✅ Duplicate Detection
✅ Audit Logging

---

## 🧪 Quick Test

```bash
# 1. Create Contact (replace TOKEN with actual JWT)
curl -X POST http://localhost:8002/api/v1/contacts \
  -H "Authorization: Bearer TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "firstName":"Jane",
    "lastName":"Smith",
    "email":"jane@example.com",
    "mobileNumber":"+1-987-654-3210"
  }'

# 2. Get All Contacts
curl -X GET http://localhost:8002/api/v1/contacts \
  -H "Authorization: Bearer TOKEN"

# 3. Search Contacts
curl -X GET "http://localhost:8002/api/v1/contacts/search?query=jane" \
  -H "Authorization: Bearer TOKEN"
```

---

## 📈 Project Statistics

- **Port:** 8002
- **Endpoints:** 8
- **Database Tables:** 2
- **Java Classes:** 10+
- **Status:** ✅ Production Ready

---

## 📚 Documentation

For complete API reference, see: `/backend/API_REFERENCE.md`
For setup guide, see: `/backend/README.md`

---

**Last Updated:** April 18, 2026  
**Version:** 1.0.0

