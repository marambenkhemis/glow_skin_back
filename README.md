# GlowSkin – Backend

## Project Overview

GlowSkin is a beauty and skincare e-commerce application developed using Spring Boot.

The backend provides REST APIs to manage users, products, categories, shopping carts and orders.

It handles the main business logic of the application and communicates with a PostgreSQL database.

## Technologies Used

- Java 17
- Spring Boot 4.0.6
- Spring Data JPA
- Hibernate
- PostgreSQL
- Maven
- Lombok
- REST API

## Main Features

### Authentication
- User registration.
- User login.
- Management of different user roles.

### Product Management
- Retrieve all products.
- Retrieve a product by ID.
- Search products by name.
- Filter products by category.
- Add, update and delete products.

### Category Management
- Retrieve categories.
- Add categories.
- Update categories.
- Delete categories.

### Order Management
- Create orders.
- Retrieve orders.
- Retrieve orders by client, preparateur or delivery person.
- Assign orders to preparateurs.
- Manage order preparation.
- Assign orders to delivery personnel.
- Manage delivery status.
- Validate, refuse or cancel orders.

### User Management
- Retrieve users.
- Retrieve clients, preparateurs and delivery personnel.
- Add and update preparateurs and delivery personnel.
- Activate or deactivate user accounts.

## Project Structure

```text
src/
└── main/
    ├── java/com/glowskin/
    │   ├── controllers/
    │   ├── dto/
    │   ├── entities/
    │   ├── enums/
    │   ├── repositories/
    │   ├── services/
    │   └── GlowSkinApplication.java
    │
    └── resources/
        └── application.properties
```

## Database Configuration

The application uses PostgreSQL.

Create a database named:

```sql
CREATE DATABASE glowskin;
```

Configure the database connection using environment variables or your local application configuration.

Example configuration:

```properties
spring.application.name=GlowSkin
server.port=8081

spring.datasource.url=${DB_URL:jdbc:postgresql://localhost:5432/glowskin}
spring.datasource.username=${DB_USERNAME:postgres}
spring.datasource.password=${DB_PASSWORD}

spring.jpa.hibernate.ddl-auto=update
```

## Installation and Execution

### Prerequisites
- JDK 17
- Maven
- PostgreSQL

### 1. Clone the repository

```bash
git clone https://github.com/marambenkhemis/glow_skin_back
```

### 2. Navigate to the project

```bash
cd glow_skin_backend
```

### 3. Configure the database

Create the PostgreSQL database and configure the connection credentials.

### 4. Run the application

On Windows:

```bash
mvnw.cmd spring-boot:run
```

Or with Maven installed:

```bash
mvn spring-boot:run
```

The backend runs by default at:

http://localhost:8081

## REST API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/auth/login` | User login |
| POST | `/api/auth/register` | Client registration |
| GET | `/api/produits/all` | Retrieve products |
| GET | `/api/produits/{id}` | Retrieve product details |
| GET | `/api/produits/nom?nom=` | Search products |
| GET | `/api/categories` | Retrieve categories |
| POST | `/api/commandes` | Create an order |
| GET | `/api/commandes` | Retrieve orders |
| GET | `/api/users` | Retrieve users |

## Project Architecture

The backend follows a layered architecture:

- **Controllers:** Handle HTTP requests and responses.
- **Services:** Contain business logic.
- **Repositories:** Manage database operations.
- **Entities:** Represent database tables.
- **DTOs:** Transfer data between application layers.

## Project

GlowSkin – E-commerce Web Application
