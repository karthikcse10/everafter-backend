# Stage 1: Build the Spring Boot application with Maven & Java 25
FROM maven:3.9.11-eclipse-temurin-25 AS build
WORKDIR /app

COPY pom.xml .
RUN mvn dependency:go-offline -B

COPY src ./src
RUN mvn clean package -DskipTests

# Stage 2: Lightweight runtime image with Java 25 JRE
FROM eclipse-temurin:25-jre-alpine
WORKDIR /app

COPY --from=build /app/target/everafter-backend-1.0.0.jar app.jar

EXPOSE 8181

ENTRYPOINT ["sh", "-c", "java -Dserver.port=${PORT:-8181} -jar app.jar"]
