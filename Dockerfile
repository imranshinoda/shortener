# Use lightweight Java 17 runtime
FROM eclipse-temurin:17-jre-alpine

# App directory inside container
WORKDIR /app

# Copy the built jar
COPY target/shortener-0.0.1-SNAPSHOT.jar app.jar

# Expose application port
EXPOSE 8080

# Run Spring Boot app
ENTRYPOINT ["java","-jar","/app/app.jar"]
