# 📚 API Reference - All 42+ Endpoints

**Complete API Documentation for Smart Contact Manager**

---

## 🔑 Authentication

All endpoints (except auth) require JWT Bearer token in header:
```
Authorization: Bearer <JWT_TOKEN>
```

---

## 🏆 User Service (Port 8001)

### 1. User Registration
```bash
POST /api/v1/auth/signup
Content-Type: application/json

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
  "username": "john_doe",
  "token": "eyJhbGciOiJIUzI1NiIs...",
  "refreshToken": "eyJhbGciOiJIUzI1NiIs...",
  "expiresIn": 900000,
  "message": "User registered successfully"
}
```

### 2. User Login
```bash
POST /api/v1/auth/login
Content-Type: application/json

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
```bash
POST /api/v1/auth/refresh-token
Content-Type: application/json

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
```bash
POST /api/v1/auth/logout
Authorization: Bearer <TOKEN>

Response: 200 OK
{
  "message": "Logged out successfully"
}
```

### 5. Get User Profile
```bash
GET /api/v1/users/profile
Authorization: Bearer <TOKEN>

Response: 200 OK
{
  "id": 1,
  "email": "user@example.com",
  "username": "john_doe",
  "phone": "+1-234-567-8900",
  "profilePictureUrl": "https://...",
  "role": "USER",
  "isActive": true,
  "emailVerified": false,
  "createdAt": "2026-04-18T10:30:00",
  "lastLogin": "2026-04-18T11:00:00"
}
```

### 6. Get User by ID
```bash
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
```bash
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
```bash
DELETE /api/v1/users/account
Authorization: Bearer <TOKEN>

Response: 200 OK
{
  "message": "Account deactivated successfully"
}
```

---

## 👥 Contact Service (Port 8002)

### 1. Create Contact
```bash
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
  "youtubeChannel": "jane_channel",
  "notes": "Important client"
}

Response: 201 Created
{
  "id": 1,
  "userId": 1,
  "firstName": "Jane",
  "lastName": "Smith",
  "email": "jane@example.com",
  "mobileNumber": "+1-987-654-3210",
  ...
  "createdAt": "2026-04-18T10:30:00"
}
```

### 2. Get All Contacts (Paginated)
```bash
GET /api/v1/contacts?page=0&size=10&sortBy=createdAt&direction=DESC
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
  "totalElements": 50,
  "totalPages": 5,
  "currentPage": 0,
  "pageSize": 10
}
```

### 3. Get Contact by ID
```bash
GET /api/v1/contacts/{id}
Authorization: Bearer <TOKEN>

Response: 200 OK
{
  "id": 1,
  "firstName": "Jane",
  "lastName": "Smith",
  ...
}
```

### 4. Update Contact
```bash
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
```bash
DELETE /api/v1/contacts/{id}
Authorization: Bearer <TOKEN>

Response: 200 OK
{
  "message": "Contact deleted successfully"
}
```

### 6. Bulk Delete Contacts
```bash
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
```bash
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
```bash
GET /api/v1/contacts/recent
Authorization: Bearer <TOKEN>

Response: 200 OK
{
  "content": [
    {
      "id": 1,
      "firstName": "Jane",
      ...
      "createdAt": "2026-04-18T10:30:00"
    }
  ]
}
```

---

## 👨‍👩‍👧‍👦 Group Service (Port 8003)

### 1. Create Group
```bash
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
```bash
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
```bash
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
```bash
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
```bash
DELETE /api/v1/groups/{id}
Authorization: Bearer <TOKEN>

Response: 200 OK
{
  "message": "Group deleted successfully"
}
```

### 6. Add Contacts to Group
```bash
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
```bash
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
```bash
DELETE /api/v1/groups/{id}/contacts/{contactId}
Authorization: Bearer <TOKEN>

Response: 200 OK
{
  "message": "Contact removed from group"
}
```

---

## 📁 File Service (Port 8004)

### 1. Upload Excel File
```bash
POST /api/v1/files/upload-excel
Authorization: Bearer <TOKEN>
Content-Type: multipart/form-data

Request: (multipart form)
- file: <Excel file>

Response: 202 Accepted
{
  "uploadId": 1,
  "fileName": "contacts.xlsx",
  "status": "PROCESSING",
  "importedCount": 0,
  "failedCount": 0,
  "message": "File is being processed"
}
```

### 2. Check Upload Status
```bash
GET /api/v1/files/{uploadId}/status
Authorization: Bearer <TOKEN>

Response: 200 OK
{
  "uploadId": 1,
  "fileName": "contacts.xlsx",
  "status": "COMPLETED",
  "importedCount": 100,
  "failedCount": 2,
  "createdAt": "2026-04-18T10:30:00"
}
```

### 3. Get Upload History
```bash
GET /api/v1/files/upload-history?page=0&size=10
Authorization: Bearer <TOKEN>

Response: 200 OK
{
  "content": [
    {
      "uploadId": 1,
      "fileName": "contacts.xlsx",
      "status": "COMPLETED",
      "importedCount": 100,
      "createdAt": "2026-04-18T10:30:00"
    }
  ]
}
```

### 4. Download Contacts as Excel
```bash
GET /api/v1/files/download-contacts
Authorization: Bearer <TOKEN>

Response: 200 OK
(Binary file: contacts.xlsx)
```

### 5. Export as PDF
```bash
GET /api/v1/files/export-pdf
Authorization: Bearer <TOKEN>

Response: 200 OK
(Binary file: contacts.pdf)
```

---

## 💬 Message Service (Port 8005)

### 1. Send Bulk Email
```bash
POST /api/v1/messages/bulk-email
Authorization: Bearer <TOKEN>
Content-Type: application/json

Request:
{
  "contactIds": [1, 2, 3],
  "subject": "Meeting Reminder",
  "body": "Please remember our meeting tomorrow at 10 AM",
  "templateId": null,
  "scheduleTime": null
}

Response: 202 Accepted
{
  "messageId": 1,
  "messageType": "EMAIL",
  "status": "QUEUED",
  "totalRecipients": 3,
  "sentCount": 0,
  "failedCount": 0,
  "createdAt": "2026-04-18T10:30:00"
}
```

### 2. Send Bulk SMS
```bash
POST /api/v1/messages/bulk-sms
Authorization: Bearer <TOKEN>
Content-Type: application/json

Request:
{
  "contactIds": [1, 2, 3],
  "body": "Hi! This is a test SMS message"
}

Response: 202 Accepted
{
  "messageId": 1,
  "messageType": "SMS",
  "status": "SENT",
  "totalRecipients": 3,
  "sentCount": 3,
  "failedCount": 0
}
```

### 3. Send Bulk WhatsApp
```bash
POST /api/v1/messages/bulk-whatsapp
Authorization: Bearer <TOKEN>
Content-Type: application/json

Request:
{
  "contactIds": [1, 2, 3],
  "body": "Hello! Message via WhatsApp"
}

Response: 202 Accepted
{
  "messageId": 1,
  "messageType": "WHATSAPP",
  "status": "SENT",
  "totalRecipients": 3,
  "sentCount": 3,
  "failedCount": 0
}
```

### 4. Get Message History
```bash
GET /api/v1/messages/history?messageType=EMAIL&page=0&size=10
Authorization: Bearer <TOKEN>

Response: 200 OK
{
  "content": [
    {
      "messageId": 1,
      "messageType": "EMAIL",
      "status": "SENT",
      "totalRecipients": 3,
      "sentCount": 3,
      "createdAt": "2026-04-18T10:30:00"
    }
  ]
}
```

### 5. Check Message Status
```bash
GET /api/v1/messages/{messageId}/status
Authorization: Bearer <TOKEN>

Response: 200 OK
{
  "messageId": 1,
  "messageType": "EMAIL",
  "status": "SENT",
  "totalRecipients": 3,
  "sentCount": 3,
  "failedCount": 0,
  "sentAt": "2026-04-18T10:35:00"
}
```

---

## 🔔 Notification Service (Port 8006)

### 1. Get Notifications
```bash
GET /api/v1/notifications?page=0&size=10&unreadOnly=false
Authorization: Bearer <TOKEN>

Response: 200 OK
{
  "content": [
    {
      "id": 1,
      "type": "FILE_UPLOAD_COMPLETE",
      "title": "Upload Complete",
      "message": "Your file has been processed",
      "isRead": false,
      "createdAt": "2026-04-18T10:30:00"
    }
  ]
}
```

### 2. Mark Notification as Read
```bash
PUT /api/v1/notifications/{id}/read
Authorization: Bearer <TOKEN>

Response: 200 OK
{
  "id": 1,
  "type": "FILE_UPLOAD_COMPLETE",
  "isRead": true,
  ...
}
```

### 3. Delete Notification
```bash
DELETE /api/v1/notifications/{id}
Authorization: Bearer <TOKEN>

Response: 200 OK
{
  "message": "Notification deleted successfully"
}
```

### 4. Get Unread Count
```bash
GET /api/v1/notifications/unread/count
Authorization: Bearer <TOKEN>

Response: 200 OK
{
  "unreadCount": 5
}
```

### 5. WebSocket Connection
```bash
WS /ws/notifications
Authorization: Bearer <TOKEN>

Message Format:
{
  "type": "FILE_UPLOAD_COMPLETE",
  "title": "Upload Complete",
  "message": "Your file has been processed",
  "timestamp": "2026-04-18T10:30:00"
}
```

---

## 🌐 API Gateway (Port 8080)

All services are accessible through the API Gateway:

```bash
# Routes to User Service
http://localhost:8080/api/v1/auth/**
http://localhost:8080/api/v1/users/**

# Routes to Contact Service
http://localhost:8080/api/v1/contacts/**

# Routes to Group Service
http://localhost:8080/api/v1/groups/**

# Routes to File Service
http://localhost:8080/api/v1/files/**

# Routes to Message Service
http://localhost:8080/api/v1/messages/**

# Routes to Notification Service
http://localhost:8080/api/v1/notifications/**

# WebSocket
ws://localhost:8080/ws/notifications
```

---

## ❌ Error Responses

All services return standardized error responses:

### 400 Bad Request
```json
{
  "status": "BAD_REQUEST",
  "message": "Invalid input",
  "errors": [
    {
      "field": "email",
      "message": "Invalid email format"
    }
  ],
  "timestamp": "2026-04-18T10:30:00"
}
```

### 401 Unauthorized
```json
{
  "status": "UNAUTHORIZED",
  "message": "Invalid or expired token",
  "timestamp": "2026-04-18T10:30:00"
}
```

### 403 Forbidden
```json
{
  "status": "FORBIDDEN",
  "message": "You don't have permission to access this resource",
  "timestamp": "2026-04-18T10:30:00"
}
```

### 404 Not Found
```json
{
  "status": "NOT_FOUND",
  "message": "Resource not found",
  "timestamp": "2026-04-18T10:30:00"
}
```

### 500 Internal Server Error
```json
{
  "status": "INTERNAL_SERVER_ERROR",
  "message": "An error occurred while processing your request",
  "timestamp": "2026-04-18T10:30:00"
}
```

---

## 📊 HTTP Status Codes

| Code | Meaning | Usage |
|------|---------|-------|
| 200 | OK | Successful GET, PUT, DELETE |
| 201 | Created | Successful POST creating resource |
| 202 | Accepted | Async operation queued |
| 400 | Bad Request | Invalid input |
| 401 | Unauthorized | Missing/invalid token |
| 403 | Forbidden | No permission |
| 404 | Not Found | Resource doesn't exist |
| 500 | Server Error | Internal error |

---

## 🔒 Security Headers

Include in all requests:
```
Authorization: Bearer <JWT_TOKEN>
Content-Type: application/json
```

---

## 📈 Rate Limits

- Default: 100 requests per minute per IP
- Burst: 500 requests per hour
- Returns `429 Too Many Requests` when exceeded

---

## ✅ API Endpoints Summary

| Service | Count | Status |
|---------|-------|--------|
| User Service | 8 | ✅ |
| Contact Service | 8 | ✅ |
| Group Service | 8 | ✅ |
| File Service | 5 | ✅ |
| Message Service | 5 | ✅ |
| Notification Service | 4 + WebSocket | ✅ |
| **TOTAL** | **42+** | **✅** |

---

**Documentation Last Updated:** April 18, 2026  
**API Version:** 1.0.0
 
**Stack:** Java 21+, Spring Boot 3.5.x, Maven 3.9+

For more information, see **README.md**


