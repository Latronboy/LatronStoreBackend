# LatronStore Backend

LatronStore is a Spring Boot REST API for product catalogues, user accounts, carts, orders, and simulated payments.

## Stack

- Java 17 and Spring Boot 3.3
- Spring Security with stateless JWT authentication
- Spring Data JPA and PostgreSQL
- OpenAPI/Swagger UI
- Maven and Render deployment configuration

## Run locally

1. Install Java 17 and set a PostgreSQL connection URL.
2. Set the required variables:

```powershell
$env:DATABASE_URL = "jdbc:postgresql://localhost:5432/latron_store"
$env:JWT_SECRET = "replace-with-a-long-random-secret-at-least-32-bytes"
```

3. Start the API:

```powershell
.\mvnw.cmd spring-boot:run
```

The API listens on port `8080` by default. Swagger UI is available at `/swagger-ui/index.html`.

## Security model

- Registration always creates a `USER` account. Administrator access must be provisioned through a trusted operational process.
- Product and category mutation endpoints require `ADMIN`.
- Cart and order endpoints require a bearer token.
- `GET /api/orders` returns only the authenticated user’s orders.

## Important endpoints

| Method | Endpoint | Access |
| --- | --- | --- |
| POST | `/api/auth/register` | Public |
| POST | `/api/auth/login` | Public |
| GET | `/api/products` | Public |
| GET | `/api/categories` | Public |
| GET, POST, PUT, DELETE | `/api/cart/...` | Authenticated |
| GET, POST | `/api/orders` | Authenticated |

## Deployment

`render.yaml` provisions the web service and PostgreSQL database. Ensure the supplied database value is a JDBC URL accepted by the PostgreSQL driver (`jdbc:postgresql://...`), and configure `CORS_ALLOWED_ORIGINS` with the deployed frontend origin.

## Tests

```powershell
.\mvnw.cmd test
```

Tests use an isolated H2 database; the running application uses PostgreSQL.
