## Multi-stage Dockerfile for Notes API
## Build stage (optional) - builds the jar using Maven
FROM maven:3.10.1-eclipse-temurin-17 as builder
WORKDIR /workspace
COPY pom.xml mvnw .mvn/ ./
COPY src ./src
RUN mvn -B -DskipTests package

## Run stage
FROM eclipse-temurin:17-jre
WORKDIR /app
# copy the packaged jar from the builder stage
COPY --from=builder /workspace/target/*.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java","-jar","/app/app.jar"]
