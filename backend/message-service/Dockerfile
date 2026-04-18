FROM openjdk:17-jdk-slim
WORKDIR /app
COPY target/message-service-1.0.0.jar message-service.jar
EXPOSE 8005
ENTRYPOINT ["java", "-jar", "message-service.jar"]

