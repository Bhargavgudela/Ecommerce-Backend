# Bhargav – E-Commerce Backend

A Java 17 and Spring Boot REST API for managing a local product catalogue and reading sample products from FakeStore API.

## Project highlights

- Create, view, edit, and delete products in a local database.
- Paginated product listing with sorting.
- Search products by title or category (case-insensitive).
- Read product data from the external FakeStore API.
- Request validation and consistent API error responses.
- MySQL configuration plus an in-memory H2 profile for local practice.

## Technology stack

Java 17 · Spring Boot 3.4.2 · Spring Web · Spring Data JPA · Bean Validation · Maven · MySQL 8 / H2 · Postman

## Requirements

- JDK 17 or newer
- Maven 3.8+
- MySQL 8+ (optional if using H2)
- Postman (optional)

## Run with H2

From the `ecommerce-backend` directory:

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=h2
```

H2 console: `http://localhost:8080/h2-console`  
JDBC URL: `jdbc:h2:mem:ecommerce_db`

## Run with MySQL

Create or allow the application to create the `ecommerce_db` database, then configure credentials using environment variables:

```text
DB_URL=jdbc:mysql://localhost:3306/ecommerce_db?createDatabaseIfNotExist=true
DB_USERNAME=root
DB_PASSWORD=your_password
SPRING_PROFILES_ACTIVE=mysql
```

Start the application:

```bash
mvn spring-boot:run
```

## REST endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/products` | Add a product |
| GET | `/api/products` | List products with pagination and sorting |
| GET | `/api/products/{id}` | Get one local product |
| GET | `/api/products/search?keyword=phone` | Search title or category |
| PUT | `/api/products/{id}` | Update a product |
| DELETE | `/api/products/{id}` | Remove a product |
| GET | `/api/fakestore/products` | Read all FakeStore products |
| GET | `/api/fakestore/products/{id}` | Read one FakeStore product |

### Example create/update body

```json
{
  "title": "Bluetooth Speaker",
  "price": 1899.00,
  "description": "Portable speaker with wireless connectivity.",
  "category": "electronics",
  "image": "https://example.com/speaker.jpg"
}
```

### Useful query examples

```text
GET /api/products?page=0&size=10&sortBy=price&direction=desc
GET /api/products/search?keyword=electronics&page=0&size=10
```

The search endpoint matches the keyword against both product title and category, ignoring letter case.

## Run tests

```bash
mvn test
```

## Project layout

```text
ecommerce-backend/
  src/main/java/com/bhargav//ecommerce/
    client/
    controller/
    dto/
    entity/
    exception/
    repository/
    service/
  src/main/resources/
  src/test/
  postman/
```

## Notes

- Local CRUD data is stored in the configured database.
- FakeStore endpoints fetch external sample data and do not save it locally.
- Do not commit real database passwords to source control.
