# 🔔 Notification Service

**Port:** 8006  
**Purpose:** Real-time Notifications & WebSocket Events  
**Status:** ✅ COMPLETE

---

## 📋 Overview

The Notification Service handles real-time notifications through WebSocket, event publishing, notification history, and real-time event streaming to connected clients.

---

## 🚀 Quick Setup

### Prerequisites
- Java 17+
- Maven 3.8+
- PostgreSQL 15 (running via docker-compose)
- User Service running on 8001

### Build Service
```bash
cd notification-service
mvn clean package -DskipTests
```

### Run Service
```bash
# Option 1: Maven
mvn spring-boot:run

# Option 2: Docker
docker build -t scm-notification-service:1.0.0 .
docker run -p 8006:8006 scm-notification-service:1.0.0

# Option 3: Docker Compose (from backend directory)
cd ..
docker-compose up -d notification-service
```

### Configuration
```yaml
# application.yml
server.port: 8006
spring.datasource.url: jdbc:postgresql://localhost:5432/scm_notification_db
spring.datasource.username: postgres
spring.datasource.password: postgres
spring.data.redis.host: localhost
spring.data.redis.port: 6379
```

---

## 📊 Database Tables

- `notifications` - User notifications
- `notification_preferences` - User notification preferences

---

## 🔑 Authentication

All endpoints require JWT Bearer token:
```
Authorization: Bearer <JWT_TOKEN>
```

WebSocket also requires token in query parameter or header.

---

## 📡 API Endpoints (4 + WebSocket)

### 1. Get Notifications
```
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
```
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
```
DELETE /api/v1/notifications/{id}
Authorization: Bearer <TOKEN>

Response: 200 OK
{
  "message": "Notification deleted successfully"
}
```

### 4. Get Unread Count
```
GET /api/v1/notifications/unread/count
Authorization: Bearer <TOKEN>

Response: 200 OK
{
  "unreadCount": 5
}
```

### 5. WebSocket Connection
```
WS /ws/notifications
Authorization: Bearer <TOKEN> (in header or query)

Connection:
ws://localhost:8006/ws/notifications?token=TOKEN

Real-time Message Format:
{
  "type": "FILE_UPLOAD_COMPLETE",
  "title": "Upload Complete",
  "message": "Your file has been processed",
  "timestamp": "2026-04-18T10:30:00"
}

Event Types:
- FILE_UPLOAD_COMPLETE
- MESSAGE_SENT
- CONTACT_ADDED
- GROUP_CREATED
- BULK_OPERATION_COMPLETE
- SYSTEM_ALERT
```

---

## ✨ Features

✅ Real-time WebSocket Notifications
✅ Event Publishing & Streaming
✅ Notification History
✅ Mark as Read Functionality
✅ Unread Count Tracking
✅ Delete Notifications
✅ Notification Preferences
✅ Multiple Event Types

---

## 🧪 Quick Test

```bash
# 1. Get Unread Count (replace TOKEN with actual JWT)
curl -X GET http://localhost:8006/api/v1/notifications/unread/count \
  -H "Authorization: Bearer TOKEN"

# 2. Get Notifications
curl -X GET http://localhost:8006/api/v1/notifications \
  -H "Authorization: Bearer TOKEN"

# 3. Mark as Read
curl -X PUT http://localhost:8006/api/v1/notifications/1/read \
  -H "Authorization: Bearer TOKEN"

# 4. WebSocket Connection (using WebSocket client)
ws://localhost:8006/ws/notifications?token=TOKEN
```

---

## 📝 WebSocket Examples

### JavaScript WebSocket Client
```javascript
const token = 'your-jwt-token';
const ws = new WebSocket(`ws://localhost:8006/ws/notifications?token=${token}`);

ws.onopen = () => {
  console.log('Connected to notifications');
};

ws.onmessage = (event) => {
  const notification = JSON.parse(event.data);
  console.log('New notification:', notification);
};

ws.onerror = (error) => {
  console.error('WebSocket error:', error);
};

ws.onclose = () => {
  console.log('Disconnected from notifications');
};
```

---

## 📈 Project Statistics

- **Port:** 8006
- **Endpoints:** 4 REST + 1 WebSocket
- **Database Tables:** 2
- **Java Classes:** 8+
- **Status:** ✅ Production Ready

---

## 🛠️ Technology Used

- WebSocket Support
- Spring WebSocket
- Real-time Event Streaming
- Redis Pub/Sub Ready

---

## 📚 Documentation

For complete API reference, see: `/backend/API_REFERENCE.md`
For setup guide, see: `/backend/README.md`

---

**Last Updated:** April 18, 2026  
**Version:** 1.0.0

