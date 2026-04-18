# 🎉 Smart Contact Manager - Complete Microservices Backend

---

## 📦 System Overview

### 7 Microservices (100% Complete)

| Service | Port | Purpose |
|---------|------|---------|
| **User Service** | 8001 | Authentication & User Management |
| **Contact Service** | 8002 | Contact CRUD & Management |
| **Group Service** | 8003 | Contact Grouping & Organization |
| **File Service** | 8004 | Excel/PDF Upload & Export |
| **Message Service** | 8005 | Bulk Email/SMS/WhatsApp |
| **Notification Service** | 8006 | Real-time WebSocket Events |
| **API Gateway** | 8080 | Request Routing & Load Balancing |

### Complete Deliverables

```
✅ 42+ REST API Endpoints      ✅ 5000+ Lines of Code
✅ 8 Docker Containers         ✅ 13 Database Tables
✅ Enterprise Security         ✅ Real-time WebSocket
✅ Production-Ready Code       ✅ Complete Documentation
```

---

## 🚀 Quick Start 

### Prerequisites
- Java 17+
- Maven 3.8+
- Docker & Docker Compose
- Git

### 1. Clone Repository
```bash
git clone <your-repository-url>
cd backend
```

### 2. Build All Services
```bash
mvn clean package -DskipTests
```

### 3. Start Infrastructure
```bash
docker-compose up -d
```

### 4. Verify Services
```bash
docker-compose ps
```

### 5. Access Services
```
API Gateway:          http://localhost:8080
User Service:         http://localhost:8001/swagger-ui.html
Contact Service:      http://localhost:8002/swagger-ui.html
Group Service:        http://localhost:8003/swagger-ui.html
File Service:         http://localhost:8004/swagger-ui.html
Message Service:      http://localhost:8005/swagger-ui.html
Notification Service: http://localhost:8006/swagger-ui.html
```

### 6. Test - Create User
```bash
curl -X POST http://localhost:8001/api/v1/auth/signup \
  -H "Content-Type: application/json" \
  -d '{
    "email":"test@example.com",
    "username":"testuser",
    "password":"Pass@1234"
  }'
```

---

## 📋 Setup Instructions

### Build Process

#### Step 1: Clone Repository
```bash
git clone <repository-url>
cd backend
```

#### Step 2: Build Services
```bash
mvn clean package -DskipTests
```

#### Step 3: Start Docker
```bash
docker-compose up -d
```

#### Step 4: Verify Health
```bash
curl http://localhost:8001/actuator/health
```

### Configuration

#### Environment Setup
```bash
export JWT_SECRET="your-secret-key-256-bits-or-more"
export JWT_EXPIRY="900000"
```

#### Database
- PostgreSQL 15 (auto-started)
- 7 databases created automatically
- Tables created by Hibernate
- Indexes created on startup

#### Available Ports
```
8001 - User Service
8002 - Contact Service
8003 - Group Service
8004 - File Service
8005 - Message Service
8006 - Notification Service
8080 - API Gateway
5432 - PostgreSQL
6379 - Redis
```

---

## 🛠️ Technology Stack

```
Backend:         Java 17 + Spring Boot 3.2
API:             REST (JSON) + Swagger/OpenAPI
Authentication:  JWT + Spring Security + bcrypt
Database:        PostgreSQL 15
Cache:           Redis 7
Files:           Apache POI (Excel), iText7 (PDF)
Messaging:       Twilio SDK, AWS SES
Real-time:       WebSocket
API Gateway:     Spring Cloud Gateway
Container:       Docker + Docker Compose
```

---

## 🗄️ Database Schema (13 Tables)

### User Service DB
- `users` - User accounts
- `refresh_tokens` - JWT tokens

### Contact Service DB
- `contacts` - Contact data
- `contact_audit` - Audit logs

### Group Service DB
- `contact_groups` - Groups
- `group_contacts` - Memberships

### File Service DB
- `file_uploads` - File records
- `import_logs` - Error logs

### Message Service DB
- `bulk_messages` - Messages
- `message_templates` - Templates
- `message_logs` - Logs

### Notification Service DB
- `notifications` - Notifications
- `notification_preferences` - Preferences

---

## 🔐 Security Features

✅ JWT Authentication (15 min expiry)
✅ Refresh Tokens (7 day expiry)
✅ bcrypt Password Hashing
✅ Spring Security
✅ Role-Based Access Control
✅ Input Validation
✅ CORS Configuration
✅ SQL Injection Prevention

---

## 📊 Project Statistics

```
Services:             7/7 ✅
API Endpoints:        42+
Java Classes:         60+
Lines of Code:        5000+
Database Tables:      13
Docker Containers:    8
Total Files:          95+
Build Time:           ~5 min
Docker Startup:       ~1 min
```

---

## 📁 Project Structure

```
backend/
├── pom.xml                 Parent POM
├── docker-compose.yml      Docker orchestration
├── README.md               This file
├── API_REFERENCE.md        All endpoints
│
├── user-service/
│   ├── SERVICE.md
│   └── src/
│
├── contact-service/
│   ├── SERVICE.md
│   └── src/
│
├── group-service/
│   ├── SERVICE.md
│   └── src/
│
├── file-service/
│   ├── SERVICE.md
│   └── src/
│
├── message-service/
│   ├── SERVICE.md
│   └── src/
│
├── notification-service/
│   ├── SERVICE.md
│   └── src/
│
├── api-gateway/
│   ├── SERVICE.md
│   └── src/
│
└── scripts/
    └── init-databases.sql
```

---

## 🚀 Deployment

### Local Development
```bash
docker-compose up -d
```

### Production
1. Build Docker images: `mvn clean package`
2. Push to registry
3. Deploy to cloud platform
4. Configure load balancer
5. Setup monitoring

### Cloud Platforms
- AWS (ECS + RDS + ElastiCache)
- Azure (Container Instances + SQL Database)
- GCP (Cloud Run + Cloud SQL)
- DigitalOcean (Kubernetes)

---

## 🐛 Troubleshooting

### Port in Use
```bash
docker-compose down
docker-compose up -d
```

### Build Issues
```bash
mvn clean install -DskipTests
```

### Database Problems
```bash
docker logs scm-postgres
```

### Service Not Running
```bash
docker logs scm-user-service
```

### Health Check
```bash
curl http://localhost:8001/actuator/health
```

---

## 📚 Documentation

### Main Files
- **README.md** ← You are here
- **API_REFERENCE.md** - All 42+ endpoints

### Service Documentation
Each service directory contains `SERVICE.md`:
- user-service/SERVICE.md
- contact-service/SERVICE.md
- group-service/SERVICE.md
- file-service/SERVICE.md
- message-service/SERVICE.md
- notification-service/SERVICE.md
- api-gateway/SERVICE.md

---

## ✅ Features

✅ User Authentication
✅ Contact Management
✅ Group Management
✅ File Upload/Export
✅ Bulk Messaging
✅ Real-time Notifications
✅ WebSocket Support
✅ API Gateway
✅ Enterprise Security
✅ Docker Support

---

## 🎯 Next Steps

1. Read SERVICE.md for each service
2. Test APIs with provided curl examples
3. Build frontend connecting to port 8080
4. Deploy to your cloud platform

---

## 📞 Support

- Check SERVICE.md for specific service help
- Review API_REFERENCE.md for endpoints
- Check Docker logs for troubleshooting
- Use `/actuator/health` for service status

---

## 🎊 Summary

Production-ready microservices backend:

✨ 7 Microservices
✨ 42+ REST Endpoints
✨ Enterprise Security
✨ Docker Support
✨ Real-time Features
✨ Complete Documentation

**Status: PRODUCTION READY ✅**

---

**Ready?** Start with Quick Start above! 🚀

