FROM eclipse-temurin:21-jdk-slim
WORKDIR /app
COPY target/notification-service-1.0.0.jar notification-service.jar
EXPOSE 8006
ENTRYPOINT ["java", "-XX:+UseVirtualThreads", "-jar", "notification-service.jar"]
