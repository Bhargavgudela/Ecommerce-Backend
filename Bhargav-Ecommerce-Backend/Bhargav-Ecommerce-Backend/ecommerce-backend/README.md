Bhargav – E-Commerce Backend

A Java 17 and Spring Boot 3.4.2 REST API application for managing products, performing CRUD operations, and integrating with the FakeStore API.

Project Highlights

- Create, view, update, and delete products.
- Search products by title and category.
- Search products by title or category without case sensitivity.
- Filter products by price range and maximum price.
- Paginated product listing with sorting.
- Integrate with the external FakeStore API.
- Input validation using Jakarta Bean Validation.
- Centralized exception handling with structured API error responses.
- MySQL database integration.
- H2 in-memory database support for development and testing.

Technology Stack

- Java 17
- Spring Boot 3.4.2
- Spring Web
- Spring Data JPA
- Hibernate
- Jakarta Bean Validation
- MySQL 8
- H2 Database
- Maven
- Postman

Requirements

- JDK 17 or newer
- Maven 3.8+
- MySQL 8+ (optional when using H2)
- Postman (optional)

Run with H2 Database

From the project root directory, execute:

mvn spring-boot:run -Dspring-boot.run.profiles=h2

H2 Console:

http://localhost:8080/h2-console

JDBC URL:

jdbc:h2:mem:ecommerce_db

Username: "sa"

Password: Leave blank.

Run with MySQL Database

Create the "ecommerce_db" database or allow the application to create it.

Configure the following environment variables:

DB_URL=jdbc:mysql://localhost:3306/ecommerce_db?createDatabaseIfNotExist=true
DB_USERNAME=root
DB_PASSWORD=your_password
SPRING_PROFILES_ACTIVE=mysql

Start the application:

mvn spring-boot:run

Application URL:

http://localhost:8080

REST API Endpoints

Product Management

Method| Endpoint| Description
POST| "/api/products"| Create a product
GET| "/api/products"| Get all products
GET| "/api/products/{id}"| Get product by ID
PUT| "/api/products/{id}"| Update product
DELETE| "/api/products/{id}"| Delete product

Product Search

Method| Endpoint| Description
GET| "/api/products/search?keyword=phone"| Search by title or category

FakeStore Integration

Method| Endpoint| Description
GET| "/api/fakestore/products"| Get all external products
GET| "/api/fakestore/products/{id}"| Get external product by ID

Example Product Request

{
  "title": "Bluetooth Speaker",
  "price": 1899.00,
  "description": "Portable speaker with wireless connectivity.",
  "category": "electronics",
  "image": "https://example.com/speaker.jpg"
}

Query Examples

Get products with pagination and sorting:

GET /api/products?page=0&size=10&sortBy=price&direction=desc

Search products by keyword:

GET /api/products/search?keyword=electronics&page=0&size=10

Error Handling

The application provides centralized exception handling for:

- Product not found errors.
- Invalid request data.
- Invalid product IDs and request parameters.
- Unexpected server errors.

Validation errors return field-specific messages in the API response.

Run Tests

Execute:

mvn test

Project Structure

Bhargav-Ecommerce-Backend/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── bhargav/
│   │   │           └── ecommerce/
│   │   │               ├── client/
│   │   │               ├── controller/
│   │   │               ├── dto/
│   │   │               ├── entity/
│   │   │               ├── exception/
│   │   │               ├── repository/
│   │   │               ├── service/
│   │   │               └── EcommerceBackendApplication.java
│   │   │
│   │   └── resources/
│   │       ├── application.properties
│   │       ├── application-mysql.properties
│   │       └── application-h2.properties
│   │
│   └── test/
│       └── java/
│
├── postman/
├── pom.xml
└── README.md

Important Notes

- Product CRUD operations use the configured local database.
- FakeStore API data is fetched externally and is not saved in the local database.
- H2 is an in-memory database; its data is not persistent after the application stops.
- MySQL credentials should be configured through environment variables.
- Do not commit database passwords or other sensitive credentials to GitHub.
