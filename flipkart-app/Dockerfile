# Stage 1: Build with Maven layer caching
FROM maven:3.9.6-eclipse-temurin-17-alpine AS builder
WORKDIR /workspace

# Copy POM files first so Maven dependencies are cached across code changes
COPY pom.xml .
COPY common-library/pom.xml common-library/pom.xml
COPY flipkart-app/pom.xml flipkart-app/pom.xml
RUN mvn -B -pl flipkart-app -am dependency:go-offline

# Copy source code and build the executable JAR
COPY common-library/src common-library/src
COPY flipkart-app/src flipkart-app/src
RUN mvn -B -pl flipkart-app -am package -DskipTests

# Stage 2: Lightweight JRE runtime (< 200MB)
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app

RUN addgroup -S appgroup && adduser -S appuser -G appgroup
COPY --from=builder /workspace/flipkart-app/target/*.jar app.jar
RUN chown appuser:appgroup app.jar

USER appuser
EXPOSE 8080

ENTRYPOINT ["java", "-XX:+UseContainerSupport", "-XX:MaxRAMPercentage=75.0", "-jar", "app.jar"]
