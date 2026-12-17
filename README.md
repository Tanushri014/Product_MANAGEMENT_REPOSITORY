# Product Management System

A RESTful backend application built with **Spring Boot** for managing products. It supports full CRUD operations, request validation, pagination, sorting, category-wise search and structured error responses.

## Features

- Create, read, update and delete products
- Input validation using Jakarta Bean Validation
- Pagination and sorting on product listings
- Category-wise product search
- DTO pattern (separate request and response objects)
- Consistent JSON error responses with field-level validation errors
- Proper HTTP status codes (`201`, `204`, `400`, `404`, `409`)
- Database credentials kept out of source code using environment variables

## Tech Stack

| Layer       | Technology                  |
|-------------|-----------------------------|
| Language    | Java 17+                    |
| Framework   | Spring Boot                 |
| Persistence | Spring Data JPA (Hibernate) |
| Validation  | Jakarta Bean Validation     |
| Database    | MySQL                       |
| Utilities   | Lombok                      |
| Build Tool  | Maven                       |
| API Testing | Postman                     |

## Getting Started

### Prerequisites

- JDK 17 or higher
- Maven 3.8+
- MySQL Server
- Git

### 1. Clone the repository

```bash
git clone https://github.com/Tanushri014/Product_MANAGEMENT_REPOSITORY.git
cd Product_MANAGEMENT_REPOSITORY
```

### 2. Create the database

```sql
CREATE DATABASE productmanagementdb;
```

### 3. Set environment variables

The app reads database credentials from environment variables.

**Windows (Command Prompt)**
```cmd
set DB_USERNAME=your_mysql_username
set DB_PASSWORD=your_mysql_password
```

### 4. Run the application

```bash
mvn spring-boot:run
```

The server starts at `http://localhost:8080`. Tables are created automatically (`spring.jpa.hibernate.ddl-auto=update`).

## Configuration

`src/main/resources/application.properties`

```properties
spring.application.name=productsys
spring.datasource.url=jdbc:mysql://localhost:3306/productmanagementdb
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
spring.jpa.open-in-view=false
```

## API Endpoints

**Base URL:** `http://localhost:8080/api/products`

| Method | Endpoint                            | Description                          | Success Response |
|--------|-------------------------------------|--------------------------------------|------------------|
| POST   | `/api/products`                     | Create a new product                 | `201 Created`    |
| GET    | `/api/products`                     | Get all products (paginated)         | `200 OK`         |
| GET    | `/api/products/{id}`                | Get a product by ID                  | `200 OK`         |
| PUT    | `/api/products/{id}`                | Update a product by ID               | `200 OK`         |
| DELETE | `/api/products/{id}`                | Delete a product by ID               | `204 No Content` |
| GET    | `/api/products/category/{category}` | Get products by category (paginated) | `200 OK`         |

### Pagination and Sorting

Supported on `GET /api/products` and `GET /api/products/category/{category}`.

| Parameter   | Default     | Description                     |
|-------------|-------------|---------------------------------|
| `page`      | `0`         | Page number (zero-based)        |
| `size`      | `10`        | Records per page                |
| `sortBy`    | `productId` | Field to sort by                |
| `direction` | `asc`       | Sort direction: `asc` or `desc` |

Example:

```
GET /api/products?page=0&size=5&sortBy=price&direction=desc
```

## Request and Response Examples

### Create Product

<img width="1920" height="1080" alt="image" src="https://github.com/user-attachments/assets/fa2a59a6-8a7e-4302-92c1-b1ef603e29e4" />

### Get All Products (paginated)

<img width="1920" height="1080" alt="image" src="https://github.com/user-attachments/assets/f1779f2a-78b4-4aec-844c-3ab6ee14f204" />

### Get  Product by id

<img width="1920" height="1080" alt="image" src="https://github.com/user-attachments/assets/d8620ef1-b02b-43a8-ab4d-cfa0cedce875" />

### Update Product
<img width="1920" height="1080" alt="image" src="https://github.com/user-attachments/assets/4183107f-2359-4fc8-9dac-4389eadc4e39" />

### Delete Product

<img width="1920" height="1080" alt="image" src="https://github.com/user-attachments/assets/325bf5a0-c347-4126-9502-3f3ab5234508" />


## Validation Rules

| Field         | Rules                                    |
|---------------|------------------------------------------|
| `productName` | Required, 2 to 100 characters            |
| `category`    | Required, maximum 50 characters          |
| `price`       | Required, minimum 0.01                   |
| `quantity`    | Required, cannot be negative (minimum 0) |

## Error Handling

All errors return a consistent JSON structure. The `fieldErrors` property appears only for validation errors.


| Status            | When it occurs                               |
|-------------------|----------------------------------------------|
| `400 Bad Request` | Validation fails (invalid or missing fields) |
| `404 Not Found`   | Product with the given ID does not exist     |
| `409 Conflict`    | Duplicate product                            |

## Testing with Postman

Endpoints tested in the `Product_Management_system` Postman collection:
## Author

**Tanushri**
GitHub: [@Tanushri014](https://github.com/Tanushri014)
