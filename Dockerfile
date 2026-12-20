# Build stage
FROM maven:3.9.9-eclipse-temurin-21 AS build
WORKDIR /app
ARG REVISION
COPY pom.xml ./
COPY src ./src
COPY mvnw ./
COPY mvnw.cmd ./
RUN echo "Docker revision: [${REVISION}]"
RUN mvn  -DskipTests -Drevision="${REVISION}"  clean package

# Runtime stage
FROM eclipse-temurin:21-jre
WORKDIR /app

COPY --from=build /app/target/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]

