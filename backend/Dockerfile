# Image d'execution du backend Spring Boot.
# Le jar est produit avant par l'etape Maven du pipeline (mvnw clean package).
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY target/backend-1.0.0.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
