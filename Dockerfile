# ===== Stage 1: build =====
FROM maven:3.9.6-eclipse-temurin-17 AS build

WORKDIR /app

COPY pom.xml .
RUN mvn -B dependency:go-offline

COPY src ./src
RUN mvn -B clean package -DskipTests


# ===== Stage 2: runtime =====
FROM eclipse-temurin:17-jre-alpine

LABEL maintainer="Alexander Kuziv <makklays@gmail.com>"

WORKDIR /app

RUN addgroup -S spring && adduser -S spring -G spring
COPY --from=build --chown=spring:spring /app/target/*.jar app.jar
USER spring:spring

EXPOSE 8093

ENTRYPOINT ["java", "-jar", "app.jar"]

