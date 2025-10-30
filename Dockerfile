FROM eclipse-temurin:17-jdk-jammy
WORKDIR /app
ARG JAR_FILE=target/springboot-video-admin-0.0.1-SNAPSHOT.jar
COPY ${JAR_FILE} app.jar
EXPOSE 8080
USER 1000:1000
ENTRYPOINT ["java","-jar","/app/app.jar"]