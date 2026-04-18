FROM eclipse-temurin:21-jdk-slim
WORKDIR /app
COPY target/group-service-1.0.0.jar group-service.jar
EXPOSE 8003
ENTRYPOINT ["java", "-XX:+UseVirtualThreads", "-jar", "group-service.jar"]
