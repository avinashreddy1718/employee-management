# Employee Management System

A Java Spring Boot REST API application for managing employee records, with PostgreSQL database integration and JWT-based authentication.

## Technologies Used

- Java 17
- Spring Boot 3.4.5
- Spring Security
- JWT Authentication
- Spring Data JPA / Hibernate
- PostgreSQL
- Maven
- JUnit 5 and Mockito
- IntelliJ IDEA

## Features

- Employee management REST APIs
- Create, retrieve, update, and delete employee records
- JWT-based user authentication
- Role-based authorization
- Employee search by role and department
- Pagination and sorting
- Global exception handling and input validation
- Asynchronous employee operations
- Scheduled tasks
- Unit and integration testing

## Project Structure

```text
employee-management/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── org/example/
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       ├── java/
│       └── resources/
├── pom.xml
└── README.md
```

## Prerequisites

- JDK 17
- PostgreSQL
- Maven
- IntelliJ IDEA or another Java IDE

## Configuration

Configure the following environment variables before running the application:

| Variable | Purpose |
|---|---|
| `DB_PASSWORD` | PostgreSQL password |
| `JWT_SECRET` | Base64-encoded JWT signing secret |
| `ADMIN_PASSWORD` | Admin account password |
| `USER_PASSWORD` | User account password |

Update the database URL and username in `application.properties` if your local PostgreSQL configuration differs.

## Running the Application

1. Clone the repository.
2. Open the project in IntelliJ IDEA.
3. Configure the required environment variables.
4. Create the PostgreSQL database configured in `application.properties`.
5. Run `EmployeeManagementApplication.java`.

The backend runs on:

`http://localhost:8080`

## API

Base URL: `/api`

| Endpoint | Purpose |
|---|---|
| `POST /api/auth/login` | Authenticate and obtain a JWT |
| `/api/employees` | Employee management APIs |

Protected endpoints require a valid JWT in the Authorization header:

`Authorization: Bearer <your-token>`

## Testing

Run the automated tests using:

```bash
mvn test
```

## Security

- Passwords are configured through environment variables.
- JWT authentication protects secured endpoints.
- Role-based authorization controls access.
- Secrets and local configuration files should not be committed to Git.

## Author

Java Full Stack Developer
    