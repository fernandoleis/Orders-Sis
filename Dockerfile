FROM eclipse-temurin:17-jdk


WORKDIR /app


COPY mvnw .
COPY .mvn .mvn
COPY pom.xml .
COPY src src


RUN ./mvnw -q -e -DskipTests package


CMD ["java", "-jar", "target/Orders-Sis-0.0.1-SNAPSHOT.jar"]