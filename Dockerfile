# Build stage
FROM maven:3.9.0-eclipse-temurin-21 AS builder

WORKDIR /build

# Copy POM files
COPY pom.xml .
COPY gueut-core-domain/pom.xml gueut-core-domain/
COPY gueut-application/pom.xml gueut-application/
COPY gueut-infrastructure/pom.xml gueut-infrastructure/
COPY gueut-adapters/pom.xml gueut-adapters/
COPY gueut-boot/pom.xml gueut-boot/

# Copy source code
COPY gueut-core-domain gueut-core-domain
COPY gueut-application gueut-application
COPY gueut-infrastructure gueut-infrastructure
COPY gueut-adapters gueut-adapters
COPY gueut-boot gueut-boot

# Build the application
RUN mvn clean package -DskipTests

# Runtime stage
FROM eclipse-temurin:21-jre-alpine

WORKDIR /app

# Copy the JAR from builder
COPY --from=builder /build/gueut-boot/target/gueut-boot-1.0.0-SNAPSHOT.jar app.jar

# Create non-root user
RUN addgroup -g 1000 gueut && adduser -D -u 1000 -G gueut gueut
USER gueut

EXPOSE 8081

ENTRYPOINT ["java", "-jar", "app.jar"]
