# Estágio 1: build dos assets (esbuild para o JS, Tailwind para o CSS) em assets/builds/
FROM node:22-alpine AS assets
WORKDIR /app
COPY package.json package-lock.json ./
RUN npm ci
COPY tailwind.config.js .
COPY src/main/resources/assets ./src/main/resources/assets
COPY src/main/resources/javascript ./src/main/resources/javascript
COPY src/main/resources/templates ./src/main/resources/templates
COPY src/main/java ./src/main/java
RUN npm run build

# Estágio 2: compila a aplicação com Maven + JDK 25
FROM maven:3-eclipse-temurin-25 AS build
WORKDIR /app
COPY pom.xml .
RUN mvn -B -q dependency:go-offline
COPY src ./src
COPY --from=assets /app/src/main/resources/assets/builds ./src/main/resources/assets/builds
RUN mvn -B -q package -DskipTests

# Estágio 3: roda só com o JRE 25
FROM eclipse-temurin:25-jre
RUN useradd --system --create-home app
WORKDIR /app
COPY --from=build /app/target/brzn-poo-*.jar /app/app.jar
USER app
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
