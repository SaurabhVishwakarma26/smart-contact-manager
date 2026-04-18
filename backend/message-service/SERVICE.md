# 💬 Message Service

**Port:** 8005  
**Purpose:** Bulk Messaging (Email, SMS, WhatsApp)  
**Status:** ✅ COMPLETE

---

## 📋 Overview

The Message Service handles bulk messaging operations through multiple channels including Email (AWS SES), SMS (Twilio), and WhatsApp (Twilio). It supports message templates and delivery tracking.

---

## 🚀 Quick Setup

### Prerequisites
- Java 21+
- Maven 3.9+
- PostgreSQL 15 (running via docker-compose)
- User Service running on 8001
- Twilio Account (for SMS/WhatsApp)
- AWS SES Account (for Email)

### Build Service
```bash
cd message-service
mvn clean package -DskipTests
```

### Run Service
```bash
# Option 1: Maven
mvn spring-boot:run

# Option 2: Docker
docker build -t scm-message-service:1.0.0 .
docker run -p 8005:8005 scm-message-service:1.0.0

# Option 3: Docker Compose (from backend directory)
cd ..
docker-compose up -d message-service
```

### Configuration
```yaml
# application.yml
server.port: 8005
spring.datasource.url: jdbc:postgresql://localhost:5432/scm_message_db
spring.datasource.username: postgres
spring.datasource.password: postgres
spring.mail.host: smtp.gmail.com
spring.mail.port: 587
spring.mail.username: ${MAIL_USERNAME}
spring.mail.password: ${MAIL_PASSWORD}

# For Twilio (Optional - for SMS/WhatsApp)
# twilio.account-sid: your-account-sid
# twilio.auth-token: your-auth-token
# twilio.phone-number: your-twilio-number
```

---

## 📊 Database Tables

- `bulk_messages` - Bulk message records
- `message_templates` - Reusable message templates
- `message_logs` - Delivery tracking logs

---

## 🔑 Authentication

All endpoints require JWT Bearer token:
```
Authorization: Bearer <JWT_TOKEN>
```

---

## 📡 API Endpoints (5 Total)

### 1. Send Bulk Email
```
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
```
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
```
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
```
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
```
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

## ✨ Features

✅ Bulk Email Sending (AWS SES Ready)
✅ Bulk SMS Sending (Twilio Ready)
✅ Bulk WhatsApp Messaging
✅ Message Templates
✅ Delivery Tracking
✅ Scheduled Messaging
✅ Batch Processing
✅ Error Logging

---

## 🧪 Quick Test

```bash
# 1. Send Bulk Email (replace TOKEN with actual JWT)
curl -X POST http://localhost:8005/api/v1/messages/bulk-email \
  -H "Authorization: Bearer TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "contactIds":[1, 2, 3],
    "subject":"Test Email",
    "body":"This is a test email"
  }'

# 2. Send Bulk SMS
curl -X POST http://localhost:8005/api/v1/messages/bulk-sms \
  -H "Authorization: Bearer TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "contactIds":[1, 2, 3],
    "body":"Test SMS message"
  }'

# 3. Get Message History
curl -X GET "http://localhost:8005/api/v1/messages/history?messageType=EMAIL" \
  -H "Authorization: Bearer TOKEN"
```

---

## 📈 Project Statistics

- **Port:** 8005
- **Endpoints:** 5
- **Database Tables:** 3
- **Java Classes:** 8+
- **Status:** ✅ Production Ready

---

## 🛠️ Technology Used

- Twilio SDK 9.0.0 - SMS/WhatsApp
- AWS SDK - SES for Email
- Spring Mail
- Batch Processing

---

## 📚 Documentation

For complete API reference, see: `/backend/API_REFERENCE.md`
For setup guide, see: `/backend/README.md`

---

**Last Updated:** April 18, 2026  
**Version:** 1.0.0

