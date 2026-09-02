# Zest India - Product REST API

Technical assessment solution using Java 17, Spring Boot, Spring Data JPA, MySQL, Spring Security JWT, refresh-token rotation, JUnit 5, Mockito, Swagger/OpenAPI and Docker.

## Architecture

Controller -> Service -> Repository -> MySQL

Security:
Client -> JWT Authentication Filter -> Spring Security -> Controller

The application uses DTOs at the API boundary, service-layer business logic, repositories for persistence, global exception handling and role-based authorization.

## Roles

- USER: read products and product items
- ADMIN: create, read, update and delete products

## Endpoints

### Authentication

- `POST /api/v1/auth/register`
- `POST /api/v1/auth/login`
- `POST /api/v1/auth/refresh`
- `POST /api/v1/auth/logout`

### Products

- `GET /api/v1/products?page=0&size=10`
- `GET /api/v1/products/{id}`
- `POST /api/v1/products`
- `PUT /api/v1/products/{id}`
- `DELETE /api/v1/products/{id}`
- `GET /api/v1/products/{id}/items`

## Run locally

1. Start MySQL:
   `docker compose up db -d`
2. Run:
   `mvn spring-boot:run`
3. Swagger:
   `http://localhost:8080/swagger-ui.html`

## Run fully in Docker

```bash
mvn clean package -DskipTests
docker compose up --build
```

## Example

Register:
```json
POST /api/v1/auth/register
{
  "username": "admin",
  "password": "password123"
}
```

Login:
```json
POST /api/v1/auth/login
{
  "username": "admin",
  "password": "password123"
}
```

Use the returned access token:
`Authorization: Bearer <access-token>`

For assessment/demo purposes, the registered user receives USER role. To test ADMIN endpoints, change the database user role to ADMIN or seed an admin account through a controlled initialization mechanism. Do not expose an arbitrary public endpoint for assigning ADMIN privileges.

## Tests

```bash
mvn test
```

Tests include Mockito-based service unit tests and a Spring Boot integration test using H2.

## Security notes

Refresh tokens are stored server-side and rotated on refresh; the previous token is revoked before a new refresh token is issued.

HTTPS is enforced in production behind a TLS reverse proxy/load balancer using `X-Forwarded-Proto`. Local development intentionally uses HTTP on port 8080 so Swagger can be tested without committing certificates. Do not commit private keys or certificates to GitHub.

## GitHub submission

Create a **PUBLIC** repository and push the complete project. Do not submit a ZIP file. The assessment asks for the GitHub repository URL, plus README, Dockerfile and docker-compose.yml.
