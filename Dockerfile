
FROM maven:3.8.8-eclipse-temurin-17-alpine AS build
WORKDIR /app
COPY . .
RUN mvn clean package -DskipTests



FROM openjdk:17-alpine
# Crear directorio para la app
WORKDIR /app
# Copiar el JAR generado al contenedor
COPY target/*.jar app.jar
# Exponer el puerto en el que tu app corre (por defecto 8080)
EXPOSE 8080
# Comando para ejecutar la aplicación
ENTRYPOINT ["java", "-jar", "app.jar"]