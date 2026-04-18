FROM eclipse-temurin:21-jdk-slim
WORKDIR /app
COPY target/message-service-1.0.0.jar message-service.jar
EXPOSE 8005
ENTRYPOINT ["java", "-XX:+UseVirtualThreads", "-jar", "message-service.jar"]
