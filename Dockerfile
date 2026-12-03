# Етап 1: збірка jar через Maven Wrapper
FROM eclipse-temurin:21-jdk AS build
WORKDIR /app

# спершу лише pom і wrapper — залежності кешуються окремим шаром
COPY mvnw pom.xml ./
COPY .mvn .mvn
RUN chmod +x mvnw && ./mvnw -q dependency:go-offline

COPY src src
RUN ./mvnw -q -DskipTests package

# Етап 2: легкий образ лише з JRE і готовим jar
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
