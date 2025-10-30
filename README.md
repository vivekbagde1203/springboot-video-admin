# Springboot Video Admin (Simple)

This is a minimal Spring Boot project where an admin can upload videos and authenticated users can view them via JWT tokens.

How to run locally:
1. mvn clean package -DskipTests
2. java -jar target/springboot-video-admin-0.0.1-SNAPSHOT.jar

Default DB: H2 (in-memory). Default storage: local (/data/videos inside container).

Security: change the JWT secret and store it in Kubernetes Secret before production.
