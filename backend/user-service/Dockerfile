FROM openjdk:17-jdk-slim

WORKDIR /app

# Copy the jar file
COPY target/user-service-1.0.0.jar user-service.jar

# Expose port
EXPOSE 8001

# Run the application
ENTRYPOINT ["java", "-jar", "user-service.jar"]

