# Employee System

A simple Spring Boot employee CRUD application using:

- Spring MVC
- Thymeleaf
- Spring Data JPA
- H2 in-memory database
- Embedded Tomcat

## Requirements

- Java 17 or newer
- Maven 3.9 or newer

## Run

```bash
mvn spring-boot:run
```

Then open:

http://localhost:8080

The H2 database console is available at:

http://localhost:8080/h2-console

JDBC URL: `jdbc:h2:mem:employees`
Username: `sa`
Password: leave blank

Note: The H2 database is in memory, so changes are reset when the application stops.
