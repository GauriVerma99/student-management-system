# Student Management System

A simple CRUD web application for managing student records, built with Spring Boot, Spring Data JPA, Thymeleaf, and MySQL.

## Features

- View all students
- Add a new student
- Edit an existing student
- Delete a student

## Tech Stack

- Java 21
- Spring Boot 4
- Spring Data JPA / Hibernate
- Thymeleaf
- MySQL

## Getting Started

### Prerequisites

- Java 21+
- Maven (or use the included `mvnw` wrapper)
- MySQL running locally (or reachable via a connection URL)

### 1. Create the database

```sql
CREATE DATABASE student_management;
```

Tables are auto-created by Hibernate (`spring.jpa.hibernate.ddl-auto=update`), so no manual schema setup is needed.

### 2. Configure the database connection

Database credentials are read from environment variables, with local defaults:

| Variable      | Default                                            |
|---------------|-----------------------------------------------------|
| `DB_URL`      | `jdbc:mysql://localhost:3306/student_management`   |
| `DB_USERNAME` | `root`                                              |
| `DB_PASSWORD` | *(empty)*                                           |

Set them before running, e.g.:

```bash
export DB_URL=jdbc:mysql://localhost:3306/student_management
export DB_USERNAME=root
export DB_PASSWORD=your_password
```

(On Windows, use `set VAR=value` or configure them in your IDE's run configuration.)

### 3. Run the app

```bash
./mvnw spring-boot:run
```

The app will start on `http://localhost:8080`. Visit `http://localhost:8080/students` to see the student list.

## Project Structure

```
src/main/java/.../
├── controller/     # Web/MVC controllers
├── entity/         # JPA entities
├── repository/      # Spring Data JPA repositories
├── service/        # Service interfaces
└── serviceImpl/     # Service implementations

src/main/resources/
├── templates/       # Thymeleaf HTML views
└── application.properties
```

## License

No license specified yet — add one (e.g. MIT) if you intend for others to reuse this code.
