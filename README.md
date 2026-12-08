# RedNorte — Authentication Service

Authentication microservice for the RedNorte healthcare management academic project.

## Tech stack

- Java 21 and Spring Boot 4.0.6
- Spring Data JPA, MySQL and Bean Validation
- Maven, Lombok and Swagger/OpenAPI

## Local development

Install JDK 21 and MySQL. Set the datasource configuration for your local environment. Never commit passwords or tokens.

```bash
./mvnw spring-boot:run
```

Windows: `mvnw.cmd spring-boot:run`.

Default port: 8086.

## Related repositories

- [Frontend](https://github.com/woewoof/ms-front)
- [BFF gateway](https://github.com/woewoof/bff)

Collaborative academic project · Duoc UC. The application has not been independently executed or security audited for this documentation.
