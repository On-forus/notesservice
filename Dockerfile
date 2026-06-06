ARG IMAGE_TAG_MAVEN=library/maven:3.9.1-eclipse-temurin-17 AS build
ARG IMAGE_TAG_JRE=bellsoft/liberica-runtime-container:jre-17-slim-musl

#Build stage
FROM $IMAGE_TAG_MAVEN AS build
WORKDIR /build/
COPY pom.xml .
RUN mvn dependency:go-offline
COPY src /build/src/
RUN mvn package -DskipTests clean package

#Run stage
FROM $IMAGE_TAG_JRE
LABEL authors="forus"
RUN mkdir -p /opt/noteservice
COPY --from=build /build/target/*.jar /opt/noteservice/app.jar
ENTRYPOINT ["java", "-jar", "/opt/noteservice/app.jar"]
