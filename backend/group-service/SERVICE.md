# 👨‍👩‍👧‍👦 Group Service

**Port:** 8003  
**Purpose:** Contact Grouping & Organization  
**Status:** ✅ COMPLETE

---

## 📋 Overview

The Group Service manages contact groups, allowing users to organize contacts into groups and perform bulk operations on group members.

---

## 🚀 Quick Setup

### Prerequisites
- Java 17+
- Maven 3.8+
- PostgreSQL 15 (running via docker-compose)
- User Service running on 8001

### Build Service
```bash
cd group-service
mvn clean package -DskipTests
```

### Run Service
```bash
# Option 1: Maven
mvn spring-boot:run

# Option 2: Docker
docker build -t scm-group-service:1.0.0 .
docker run -p 8003:8003 scm-group-service:1.0.0

# Option 3: Docker Compose (from backend directory)
cd ..
docker-compose up -d group-service
```

### Configuration
```yaml
# application.yml
server.port: 8003
spring.datasource.url: jdbc:postgresql://localhost:5432/scm_group_db
spring.datasource.username: postgres
spring.datasource.password: postgres
spring.data.redis.host: localhost
spring.data.redis.port: 6379
```

---

## 📊 Database Tables

- `contact_groups` - Group definitions
- `group_contacts` - Group membership associations (composite key)

---

## 🔑 Authentication

All endpoints require JWT Bearer token:
```
Authorization: Bearer <JWT_TOKEN>
```

---

## 📡 API Endpoints (7 Total)

### 1. Create Group
```
POST /api/v1/groups
Authorization: Bearer <TOKEN>
Content-Type: application/json

Request:
{
  "groupName": "Work Contacts",
  "description": "All work-related contacts"
}

Response: 201 Created
{
  "id": 1,
  "groupName": "Work Contacts",
  "description": "All work-related contacts",
  "memberCount": 0,
  "createdAt": "2026-04-18T10:30:00"
}
```

### 2. Get All Groups
```
GET /api/v1/groups?page=0&size=10
Authorization: Bearer <TOKEN>

Response: 200 OK
{
  "content": [
    {
      "id": 1,
      "groupName": "Work Contacts",
      "memberCount": 5,
      ...
    }
  ]
}
```

### 3. Get Group by ID
```
GET /api/v1/groups/{id}
Authorization: Bearer <TOKEN>

Response: 200 OK
{
  "id": 1,
  "groupName": "Work Contacts",
  "memberCount": 5,
  "memberIds": [1, 2, 3, 4, 5],
  ...
}
```

### 4. Update Group
```
PUT /api/v1/groups/{id}
Authorization: Bearer <TOKEN>
Content-Type: application/json

Request:
{
  "groupName": "Updated Group Name",
  "description": "Updated description"
}

Response: 200 OK
{
  "id": 1,
  "groupName": "Updated Group Name",
  ...
}
```

### 5. Delete Group
```
DELETE /api/v1/groups/{id}
Authorization: Bearer <TOKEN>

Response: 200 OK
{
  "message": "Group deleted successfully"
}
```

### 6. Add Contacts to Group
```
POST /api/v1/groups/{id}/contacts
Authorization: Bearer <TOKEN>
Content-Type: application/json

Request:
{
  "contactIds": [1, 2, 3, 4, 5]
}

Response: 200 OK
{
  "id": 1,
  "groupName": "Work Contacts",
  "memberCount": 5,
  "memberIds": [1, 2, 3, 4, 5]
}
```

### 7. Get Group Members
```
GET /api/v1/groups/{id}/contacts
Authorization: Bearer <TOKEN>

Response: 200 OK
{
  "id": 1,
  "groupName": "Work Contacts",
  "memberCount": 5,
  "memberIds": [1, 2, 3, 4, 5]
}
```

### 8. Remove Contact from Group
```
DELETE /api/v1/groups/{id}/contacts/{contactId}
Authorization: Bearer <TOKEN>

Response: 200 OK
{
  "message": "Contact removed from group"
}
```

---

## ✨ Features

✅ Group Management (CRUD)
✅ Member Management
✅ Bulk Member Operations
✅ Pagination & Sorting
✅ User Data Isolation
✅ Group Listing

---

## 🧪 Quick Test

```bash
# 1. Create Group (replace TOKEN with actual JWT)
curl -X POST http://localhost:8003/api/v1/groups \
  -H "Authorization: Bearer TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "groupName":"Work Contacts",
    "description":"All work-related contacts"
  }'

# 2. Add Members to Group
curl -X POST http://localhost:8003/api/v1/groups/1/contacts \
  -H "Authorization: Bearer TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "contactIds":[1, 2, 3]
  }'

# 3. Get Group Members
curl -X GET http://localhost:8003/api/v1/groups/1/contacts \
  -H "Authorization: Bearer TOKEN"
```

---

## 📈 Project Statistics

- **Port:** 8003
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

