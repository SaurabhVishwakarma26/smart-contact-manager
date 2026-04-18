# 📁 File Service

**Port:** 8004  
**Purpose:** File Upload/Import & Export (Excel/PDF)  
**Status:** ✅ COMPLETE

---

## 📋 Overview

The File Service handles file operations including Excel upload/import, and PDF/Excel export for contacts. It uses Apache POI for Excel and iText7 for PDF generation.

---

## 🚀 Quick Setup

### Prerequisites
- Java 17+
- Maven 3.8+
- PostgreSQL 15 (running via docker-compose)
- User Service running on 8001

### Build Service
```bash
cd file-service
mvn clean package -DskipTests
```

### Run Service
```bash
# Option 1: Maven
mvn spring-boot:run

# Option 2: Docker
docker build -t scm-file-service:1.0.0 .
docker run -p 8004:8004 scm-file-service:1.0.0

# Option 3: Docker Compose (from backend directory)
cd ..
docker-compose up -d file-service
```

### Configuration
```yaml
# application.yml
server.port: 8004
spring.datasource.url: jdbc:postgresql://localhost:5432/scm_file_db
spring.datasource.username: postgres
spring.datasource.password: postgres
spring.servlet.multipart.max-file-size: 50MB
spring.servlet.multipart.max-request-size: 50MB
```

---

## 📊 Database Tables

- `file_uploads` - File upload records and tracking
- `import_logs` - Error logs for failed imports

---

## 🔑 Authentication

All endpoints require JWT Bearer token:
```
Authorization: Bearer <JWT_TOKEN>
```

---

## 📡 API Endpoints (5 Total)

### 1. Upload Excel File
```
POST /api/v1/files/upload-excel
Authorization: Bearer <TOKEN>
Content-Type: multipart/form-data

Request:
- file: <Excel .xlsx file>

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
```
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
```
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
```
GET /api/v1/files/download-contacts
Authorization: Bearer <TOKEN>

Response: 200 OK
Content-Type: application/vnd.openxmlformats-officedocument.spreadsheetml.sheet
(Binary file: contacts.xlsx)
```

### 5. Export as PDF
```
GET /api/v1/files/export-pdf
Authorization: Bearer <TOKEN>

Response: 200 OK
Content-Type: application/pdf
(Binary file: contacts.pdf)
```

---

## ✨ Features

✅ Excel Upload & Import
✅ Excel Export with Formatting
✅ PDF Export
✅ Async Processing
✅ Upload History Tracking
✅ Error Logging
✅ File Size Validation (50MB limit)
✅ Multiple File Formats

---

## 📊 Supported File Formats

**Upload:**
- Excel (.xlsx) - Recommended
- Excel (.xls)
- CSV

**Export:**
- Excel (.xlsx) - Full formatting
- PDF - Printable format

---

## 🧪 Quick Test

```bash
# 1. Upload Excel File (replace TOKEN with actual JWT)
curl -X POST http://localhost:8004/api/v1/files/upload-excel \
  -H "Authorization: Bearer TOKEN" \
  -F "file=@contacts.xlsx"

# 2. Check Upload Status
curl -X GET http://localhost:8004/api/v1/files/1/status \
  -H "Authorization: Bearer TOKEN"

# 3. Download Contacts as Excel
curl -X GET http://localhost:8004/api/v1/files/download-contacts \
  -H "Authorization: Bearer TOKEN" \
  -o contacts_export.xlsx

# 4. Export as PDF
curl -X GET http://localhost:8004/api/v1/files/export-pdf \
  -H "Authorization: Bearer TOKEN" \
  -o contacts_export.pdf
```

---

## 📈 Project Statistics

- **Port:** 8004
- **Endpoints:** 5
- **Database Tables:** 2
- **Java Classes:** 8+
- **Status:** ✅ Production Ready

---

## 🛠️ Technology Used

- Apache POI 5.2.3 - Excel Processing
- iText7 7.2.5 - PDF Generation
- Async Processing
- Database Tracking

---

## 📚 Documentation

For complete API reference, see: `/backend/API_REFERENCE.md`
For setup guide, see: `/backend/README.md`

---

**Last Updated:** April 18, 2026  
**Version:** 1.0.0

