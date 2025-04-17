FROM maven:3.8.3-jdk-11 AS build

ARG JAR_FILE=/app/target/*.jar
COPY . /app
WORKDIR /app
RUN mvn package -DskipTests

FROM openjdk:11-jre-slim
COPY --from=build ${JAR_FILE} /app.jar
ENTRYPOINT ["java", "-jar", "/app.jar"]