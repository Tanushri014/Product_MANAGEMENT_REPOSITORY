# Student Management System

A REST API for managing students and departments, built with Spring Boot.

## Tech Stack
- Java 21
- Spring Boot, Spring Data JPA (Hibernate)
- MySQL
- Maven

## Features (planned)
- CRUD operations for students and departments
- Request validation using `@Valid`
- Pagination and sorting
- Custom exception handling with meaningful error responses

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
