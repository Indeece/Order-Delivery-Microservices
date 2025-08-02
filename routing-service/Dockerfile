FROM openjdk:21-jdk-slim
WORKDIR /app
COPY target/routing-service-0.0.1-SNAPSHOT.jar routing-service.jar
EXPOSE 8081
ENTRYPOINT ["java", "-jar", "routing-service.jar"]