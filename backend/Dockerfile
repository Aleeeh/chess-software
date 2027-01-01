# Primera etapa: compila el proyecto con Maven
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /project
COPY . .
RUN --mount=type=cache,target=/root/.m2 mvn --batch-mode package -pl backend -DskipTests

# Segunda etapa: solo Java, el programa y sus librerías
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY --from=build /project/backend/target/libs libs
COPY --from=build /project/backend/target/backend.jar .
EXPOSE 7070
CMD ["java", "-cp", "backend.jar:libs/*", "software.ulpgc.chess.backend.Main"]
