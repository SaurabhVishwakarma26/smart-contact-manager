# Contributing to Smart Contact Manager

## Prerequisites

- Java 17+
- Maven 3.8+
- Docker & Docker Compose
- Git

## Setup Instructions

1. **Clone the Repository**
   ```bash
   git clone https://github.com/your-username/smart-contact-manager.git
   cd backend
   ```

2. **Create Environment File**
   ```bash
   cp .env.example .env
   ```
   
   Edit `.env` and set your values:
   ```bash
   DATABASE_HOST=localhost
   DATABASE_PORT=5432
   DATABASE_USERNAME=postgres
   DATABASE_PASSWORD=postgres
   REDIS_HOST=localhost
   REDIS_PORT=6379
   JWT_SECRET=your-secret-key-min-256-bits
   ```

3. **Build the Project**
   ```bash
   mvn clean package -DskipTests
   ```

4. **Start Services**
   ```bash
   docker-compose up -d
   ```

5. **Verify Setup**
   ```bash
   docker-compose ps
   curl http://localhost:8001/actuator/health
   ```

## Project Structure

- `user-service/` - User authentication (Port 8001)
- `contact-service/` - Contact management (Port 8002)
- `group-service/` - Group management (Port 8003)
- `file-service/` - File upload/export (Port 8004)
- `message-service/` - Bulk messaging (Port 8005)
- `notification-service/` - Real-time notifications (Port 8006)
- `api-gateway/` - API Gateway (Port 8080)

## Code Style

- Follow Spring Boot best practices
- Use meaningful variable/method names
- Add JavaDoc for public methods
- Keep methods small and focused
- Use constructor injection

## Testing

Run tests before submitting PR:
```bash
mvn test
```

## Committing Code

1. Create a feature branch:
   ```bash
   git checkout -b feature/your-feature-name
   ```

2. Make your changes and commit:
   ```bash
   git commit -m "Add description of changes"
   ```

3. Push to your fork:
   ```bash
   git push origin feature/your-feature-name
   ```

4. Create a Pull Request

## Common Tasks

### Add a New Endpoint

1. Create controller in `{service}/src/main/java/com/scm/{service}/controller/`
2. Add service logic in `{service}/src/main/java/com/scm/{service}/service/`
3. Create DTOs if needed in `{service}/src/main/java/com/scm/{service}/dto/`
4. Add tests
5. Update SERVICE.md documentation

### Modify Database

1. Update entity in `{service}/src/main/java/com/scm/{service}/entity/`
2. Hibernate will auto-create/migrate tables via `ddl-auto: update`
3. Test locally before pushing

### Add Dependencies

1. Add to `pom.xml` in the service module
2. Run `mvn clean install`
3. Test thoroughly

## Troubleshooting

### Port Already in Use
```bash
docker-compose down
docker-compose up -d
```

### Build Failures
```bash
mvn clean install -DskipTests
```

### Database Issues
```bash
docker logs scm-postgres
docker exec scm-postgres psql -U postgres -l
```

## Documentation

- Update relevant `SERVICE.md` files
- Update `API_REFERENCE.md` for endpoint changes
- Keep `README.md` current

## Questions?

- Check existing documentation
- Review similar code patterns
- Open an issue for discussion

---

Thank you for contributing! 🎉

