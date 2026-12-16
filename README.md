# Student Management System

A REST API for managing students and departments, built with Spring Boot.

## Tech Stack
- Java 21
- Spring Boot, Spring Data JPA (Hibernate)
- MySQL
- Maven
- Lombok

## Features
- CRUD operations for students and departments
- Request validation using `@Valid`
- Pagination and sorting for students
- Custom exception handling with a consistent error response

## Getting Started

### Prerequisites
- JDK 21
- MySQL running on `localhost:3306`

### Setup
1. Create the database:
   ```sql
   CREATE DATABASE studentmanagementdb;
   ```
2. Set these environment variables (never commit credentials):
   - `DB_USERNAME`
   - `DB_PASSWORD`
3. Run the application:
   ```bash
   mvn spring-boot:run
   ```
   Tables are created automatically on startup (`ddl-auto=update`).
4. The API is available at `http://localhost:8080/api`.

## Project Structure
```
controller/   REST endpoints
service/      business logic
repository/   Spring Data JPA interfaces
entity/       Student, Department (JPA entities)
dto/          request/response objects, ErrorResponse
exception/    custom exceptions + GlobalExceptionHandler
```

## Error Response Format
Every error returns the same shape:
```json
{
  "timestamp": "2026-12-16T10:30:00",
  "status": 404,
  "error": "Not Found",
  "message": "Department not found with id: 999"
}
```
Validation errors (400) also include a `fieldErrors` map.

## API Endpoints

### Departments
| Method | URL | Description | Success | Errors |
|---|---|---|---|---|
| POST | `/api/departments` | Create department | 201 | 400, 409 |
| GET | `/api/departments` | List all departments | 200 | |
| GET | `/api/departments/{id}` | Get one department | 200 | 404 |
| PUT | `/api/departments/{id}` | Update department | 200 | 400, 404, 409 |
| DELETE | `/api/departments/{id}` | Delete department | 204 | 404, 409 |

### Students
| Method | URL | Description | Success | Errors |
|---|---|---|---|---|
| POST | `/api/students` | Create student | 201 | 400, 404, 409 |
| GET | `/api/students` | List students (paged, sorted) | 200 | 400 |
| GET | `/api/students/{id}` | Get one student | 200 | 404 |
| PUT | `/api/students/{id}` | Update student | 200 | 400, 404, 409 |
| DELETE | `/api/students/{id}` | Delete student | 204 | 404 |

## API Testing (Postman)
Tested in this order, since students need an existing department.

### 1. Departments

#### Create department (201 Created)
`POST /api/departments`

Request:
```json
{ "deptName": "Computer Science" }
```
Response:
```json
{ "deptId": 1, "deptName": "Computer Science" }
```
<img src="docs/screenshots/01-create-department-201.png" alt="Create department" width="700">
![Create department](docs/screenshots/01-create-department-201.png)

#### Duplicate department (409 Conflict)
Sending the same name again is rejected.

![Duplicate department](docs/screenshots/02-create-department-duplicate-409.png)
