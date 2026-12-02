# E-Commerce Backend Application

A RESTful E-Commerce backend application built using **Java, Spring Boot, Spring Data JPA, and PostgreSQL**. The application provides backend functionality for managing users, products, shopping carts, and orders.

## Tech Stack

- **Language:** Java
- **Framework:** Spring Boot
- **Database:** PostgreSQL
- **ORM:** Spring Data JPA / Hibernate
- **Build Tool:** Maven
- **Containerization:** Docker and Docker Compose
- **API Testing:** Postman

## Features

- User registration and management
- Product management
- Product search and availability filtering
- Shopping cart management
- Add and remove cart items
- Order creation and management
- DTO-based request and response handling
- Entity relationships using JPA
- Transaction management
- Centralized exception handling

*Note: Only retain features that are implemented and working in the current codebase.*

## Project Structure

```text
src/
└── main/
    ├── java/
    │   └── com/e_com/e_com/app/
    │       ├── controller/
    │       ├── service/
    │       ├── repositories/
    │       ├── entity/
    │       ├── dto/
    │       └── ...
    └── resources/
        └── application.properties

docker-compose.yml
pom.xml
README.md
```

## Database

The application uses PostgreSQL as its relational database.

Docker Compose is provided to run PostgreSQL and pgAdmin.

## Getting Started

### 1. Clone the repository

```bash
git clone https://github.com/parminder05/e-commerce-backend.git
cd e-commerce-backend
```

### 2. Configure environment variables

Configure the following environment variables before running the application:

```env
DB_URL=jdbc:postgresql://localhost:5432/your_database
DB_USERNAME=your_username
DB_PASSWORD=your_password
```

### 3. Start PostgreSQL

```bash
docker compose up -d
```

### 4. Run the application

```bash
./mvnw spring-boot:run
```

The application runs on:

```text
http://localhost:8080
```

## Future Enhancements

-Spring Security and JWT authentication

-Role-based authorization

-Swagger / OpenAPI documentation

-Unit and integration testing

-Product image uploads

-Payment gateway integration

-Cloud deployment

Author

Parminder Pall Singh

GitHub: @parminder05

This project is being developed to strengthen practical knowledge of Java backend development, Spring Boot, REST APIs, database management, and application architecture.
