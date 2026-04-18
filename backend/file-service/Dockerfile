FROM openjdk:17-jdk-slim
WORKDIR /app
COPY target/file-service-1.0.0.jar file-service.jar
EXPOSE 8004
ENTRYPOINT ["java", "-jar", "file-service.jar"]

