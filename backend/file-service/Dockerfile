FROM eclipse-temurin:21-jdk-slim
WORKDIR /app
COPY target/file-service-1.0.0.jar file-service.jar
EXPOSE 8004
ENTRYPOINT ["java", "-XX:+UseVirtualThreads", "-jar", "file-service.jar"]
