# Estágio 1: compila o CSS (Tailwind) a partir dos templates
FROM node:22-alpine AS css
WORKDIR /app
RUN npm install -g tailwindcss@3.4.17
COPY frontend ./frontend
COPY src/main/resources/templates ./src/main/resources/templates
COPY src/main/resources/static/js ./src/main/resources/static/js
COPY src/main/java ./src/main/java
RUN tailwindcss -c frontend/tailwind.config.js -i frontend/css/app.css -o /out/app.css --minify

# Estágio 2: compila a aplicação com Maven + JDK 25
FROM maven:3-eclipse-temurin-25 AS build
WORKDIR /app
COPY pom.xml .
RUN mvn -B -q dependency:go-offline
COPY src ./src
COPY --from=css /out/app.css ./src/main/resources/static/css/app.css
RUN mvn -B -q package -DskipTests

# Estágio 3: roda só com o JRE 25
FROM eclipse-temurin:25-jre
RUN useradd --system --create-home app
WORKDIR /app
COPY --from=build /app/target/brzn-poo-*.jar /app/app.jar
USER app
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
