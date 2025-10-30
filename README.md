# Lost & Found Backend (Spring Boot)

This is a starter Spring Boot backend for the Lost & Found application required in the course work.

## Features
- Spring Boot (2.7.x) with Java 17
- Spring Data JPA
- Spring Security with JWT (basic implementation)
- MySQL datasource (configure in application.properties)
- Entities: User, Item, Request
- REST controllers for auth, items, requests

## How to run

### Prerequisites
- Java 17+
- Maven
- MySQL (or run with H2 by changing `spring.datasource.url`)

### Run with Maven
1. Configure `src/main/resources/application.properties` for your MySQL instance.
2. Build:
   ```
   mvn clean package
   ```
3. Run:
   ```
   mvn spring-boot:run
   ```
   or
   ```
   java -jar target/lost-and-found-backend-0.0.1-SNAPSHOT.jar
   ```

## Docker
Build image:
```
docker build -t laf-backend .
```
Run (ensure MySQL is accessible or use environment variables):
```
docker run -p 8080:8080 --env-file .env laf-backend
```

## Notes
- JWT secret is in `application.properties` — change to a secure secret for production.
- This project is a starter scaffold: authentication and authorization have minimal roles handling. Expand as needed.
