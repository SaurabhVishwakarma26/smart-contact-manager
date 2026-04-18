FROM eclipse-temurin:21-jdk-slim
WORKDIR /app
COPY target/api-gateway-1.0.0.jar api-gateway.jar
EXPOSE 8080
ENTRYPOINT ["java", "-XX:+UseVirtualThreads", "-jar", "api-gateway.jar"]
