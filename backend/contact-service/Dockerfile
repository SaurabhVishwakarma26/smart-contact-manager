FROM eclipse-temurin:21-jdk-slim

WORKDIR /app

COPY target/contact-service-1.0.0.jar contact-service.jar

EXPOSE 8002

ENTRYPOINT ["java", "-XX:+UseVirtualThreads", "-jar", "contact-service.jar"]
