<div align="center">

# 🎓 STUDENT MANAGEMENT SYSTEM

### A RESTful Backend Application Built with Java & Spring Boot

![Java](https://img.shields.io/badge/Java-17-orange?style=for-the-badge&logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.1.2-brightgreen?style=for-the-badge&logo=springboot)
![MySQL](https://img.shields.io/badge/MySQL-Database-blue?style=for-the-badge&logo=mysql)
![Maven](https://img.shields.io/badge/Maven-Build-red?style=for-the-badge&logo=apachemaven)
![Docker](https://img.shields.io/badge/Docker-Containerization-blue?style=for-the-badge&logo=docker)
![JWT](https://img.shields.io/badge/JWT-Authentication-black?style=for-the-badge&logo=jsonwebtokens)

<br>

**A backend-focused Student Management System developed to demonstrate real-world REST API development, database management, authentication, testing, and containerization.**

<br>

</div>

---

## 📌 About the Project

Student Management System is a Java-based backend application developed using Spring Boot.

The application provides REST APIs to manage student records, validate incoming data, handle exceptions, implement pagination, and secure endpoints using JWT-based authentication.

The project follows a layered architecture to maintain separation of responsibilities between controllers, services, repositories, entities, and DTOs.

### 🎯 Project Objectives

- Build RESTful APIs using Spring Boot.
- Perform CRUD operations using Spring Data JPA.
- Integrate MySQL for persistent data storage.
- Implement request validation.
- Handle exceptions globally.
- Use DTOs for structured API communication.
- Implement pagination and custom database queries.
- Write unit and integration tests.
- Implement Spring Security and JWT authentication.
- Containerize the application using Docker Compose.
- Deploy the backend application to the cloud.

---

## 🛠️ Technology Stack

| Technology | Purpose |
|---|---|
| Java 17 | Programming Language |
| Spring Boot | Backend Framework |
| Spring Web | REST API Development |
| Spring Data JPA | Database Operations |
| Hibernate | ORM |
| MySQL | Relational Database |
| Spring Validation | Request Validation |
| Spring Security | Application Security |
| JWT | Token-Based Authentication |
| BCrypt | Password Hashing |
| Maven | Dependency Management |
| JUnit 5 | Unit Testing |
| Mockito | Mocking Dependencies |
| MockMvc | API Testing |
| H2 Database | Integration Testing |
| Swagger / OpenAPI | API Documentation |
| Docker | Containerization |
| Docker Compose | Multi-Container Management |
| Git & GitHub | Version Control |

---

## ⚙️ Spring Initializr Configuration

| Setting | Value |
|---|---|
| Project | Maven |
| Language | Java |
| Spring Boot | 4.1.2 |
| Group | com.student |
| Artifact | student-management-system |
| Name | student-management-system |
| Package | com.student.management |
| Packaging | Jar |
| Java | 17 |

### Initial Dependencies

1. Spring Web
2. Spring Data JPA
3. MySQL Driver
4. Validation
5. Spring Boot DevTools

Additional dependencies were introduced as the project evolved.

---

## 🏗️ Project Architecture

The application follows a layered architecture.

```text
             CLIENT
                |
                v
          REST CONTROLLER
                |
                v
           SERVICE LAYER
                |
                v
          REPOSITORY LAYER
                |
                v
             MYSQL DB
```

### Main Layers

| Layer | Responsibility |
|---|---|
| Controller | Handles HTTP requests and responses |
| Service | Contains application business logic |
| Repository | Communicates with the database |
| Entity | Represents database tables |
| DTO | Transfers structured request and response data |
| Mapper | Converts DTOs and entities |
| Exception | Handles application errors |
| Security | Configures authentication and authorization |
| Config | Contains application configuration |

---

## 📂 Project Structure

```text
student-management-system/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/student/management/
│   │   │       │
│   │   │       ├── config/
│   │   │       │   └── SecurityConfig.java
│   │   │       │
│   │   │       ├── controller/
│   │   │       │   ├── StudentController.java
│   │   │       │   └── AuthController.java
│   │   │       │
│   │   │       ├── entity/
│   │   │       │   ├── Student.java
│   │   │       │   └── User.java
│   │   │       │
│   │   │       ├── repository/
│   │   │       │   ├── StudentRepository.java
│   │   │       │   └── UserRepository.java
│   │   │       │
│   │   │       ├── service/
│   │   │       │   ├── StudentService.java
│   │   │       │   └── UserService.java
│   │   │       │
│   │   │       ├── dto/
│   │   │       │   ├── StudentRequestDTO.java
│   │   │       │   └── StudentResponseDTO.java
│   │   │       │
│   │   │       ├── mapper/
│   │   │       │   └── StudentMapper.java
│   │   │       │
│   │   │       └── exception/
│   │   │           ├── StudentNotFoundException.java
│   │   │           └── GlobalExceptionHandler.java
│   │   │
│   │   └── resources/
│   │       └── application.properties
│   │
│   └── test/
│       └── java/
│
├── Dockerfile
├── docker-compose.yml
├── pom.xml
└── README.md
```

*The structure above represents the intended organization; individual filenames may differ from your actual repository.*

---

# 🚀 Features Implemented

## 1. Student CRUD Operations

Implemented REST APIs to manage student records.

- Create a student.
- Retrieve all students.
- Retrieve a student using ID.
- Update student information.
- Delete a student.
- Check whether a student exists.
- Count student records.

### HTTP Methods

| HTTP Method | Operation |
|---|---|
| POST | Create Student |
| GET | Retrieve Students |
| GET | Retrieve Student by ID |
| PUT | Update Student |
| DELETE | Delete Student |

---

## 2. Spring Data JPA & MySQL

Integrated Spring Data JPA with MySQL.

Used repository methods such as:

```java
save()
findAll()
findById()
deleteById()
existsById()
count()
```

These methods simplify database operations without requiring manual SQL for basic CRUD functionality.

---

## 3. Request Validation

Implemented validation using Spring Boot Validation.

Annotations used:

- `@NotBlank`
- `@Email`
- `@Min`
- `@Max`
- `@Valid`

Validation ensures that invalid student information is rejected before processing.

---

## 4. Global Exception Handling

Implemented centralized exception handling using:

- `@RestControllerAdvice`
- `@ExceptionHandler`
- `MethodArgumentNotValidException`
- `StudentNotFoundException`

Handled scenarios include:

- Invalid student information.
- Student not found.
- Validation failures.
- Illegal argument errors.

### HTTP Error Responses

| Status Code | Meaning |
|---|---|
| 400 | Bad Request |
| 404 | Not Found |
| 500 | Internal Server Error |

---

## 5. DTO & Mapper Implementation

Implemented Data Transfer Objects to separate API communication from database entities.

| DTO | Purpose |
|---|---|
| StudentRequestDTO | Receives student information |
| StudentResponseDTO | Returns student information |

### Data Flow

```text
CLIENT
  |
  v
StudentRequestDTO
  |
  v
StudentMapper
  |
  v
Student Entity
  |
  v
DATABASE
```

For responses, the conversion happens in the opposite direction.

---

## 6. Pagination & Stream API

Implemented pagination using Spring Data JPA.

Concepts covered:

- `Page<Student>`
- `Pageable`
- `PageRequest.of()`
- `findAll(pageable)`

Also used Java Stream API for collection processing.

Methods explored:

- `stream()`
- `map()`
- `filter()`
- `sorted()`
- `toList()`
- `count()`

Implemented custom repository query methods for filtering students by age range.

---

## 7. Swagger / OpenAPI Documentation

Integrated Springdoc OpenAPI for interactive REST API documentation.

**Swagger UI:**

```text
http://localhost:8081/swagger-ui/index.html
```

**OpenAPI JSON:**

```text
http://localhost:8081/v3/api-docs
```

Swagger makes it possible to explore and test API endpoints through a browser.

---

# 🧪 Testing

Implemented backend testing using JUnit 5, Mockito, MockMvc, and H2.

### Unit Testing

Used:

- `@ExtendWith(MockitoExtension.class)`
- `@Mock`
- `@InjectMocks`
- Mockito `when()`
- Mockito `verify()`

Tested service and controller logic using mocked dependencies.

### Controller Testing

Used MockMvc to simulate HTTP requests without starting the complete application server.

Example:

```java
mockMvc.perform(get("/students/1"))
```

Used JSONPath to verify individual response properties.

### Integration Testing

Used:

- `@SpringBootTest`
- `@AutoConfigureMockMvc`
- `@Transactional`
- H2 in-memory database

Integration tests verify the interaction between actual Spring application components.

Run tests:

```bash
./mvnw test
```

On Windows:

```powershell
.\mvnw.cmd test
```

---

# 🔐 Spring Security & JWT Authentication

Implemented Spring Security with stateless JWT-based authentication.

### Security Features

- User registration.
- User login.
- Password hashing using BCrypt.
- JWT token generation.
- JWT token validation.
- RSA public/private key configuration.
- Stateless authentication.
- Protected API endpoints.

### Authentication Flow

```text
          USER
            |
            v
        REGISTER
            |
            v
     PASSWORD HASHING
          BCrypt
            |
            v
        LOGIN
            |
            v
   VERIFY CREDENTIALS
            |
            v
      JWT GENERATION
            |
            v
      RECEIVE TOKEN
            |
            v
   SEND TOKEN WITH API
            |
            v
     JWT VALIDATION
            |
            v
      ACCESS GRANTED
```

### Security Technologies

| Component | Purpose |
|---|---|
| Spring Security | Security framework |
| BCryptPasswordEncoder | Password hashing |
| JwtEncoder | Generates JWT |
| JwtDecoder | Validates JWT |
| RSA | Digital signature algorithm |
| SecurityFilterChain | Configures security rules |
| STATELESS | Disables session-based authentication |

### Authentication Endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/auth/register` | Register user |
| POST | `/auth/login` | Authenticate user and generate JWT |

*The endpoint paths should match the actual controller mappings in the repository.*

---

# 🐳 Docker & Containerization

Containerized the application using Docker.

Used Docker Compose to manage multiple services.

### Services

| Service | Purpose |
|---|---|
| app | Spring Boot backend |
| mysql | MySQL database |

### Docker Concepts Implemented

- Dockerfile configuration.
- Docker image building.
- Container creation.
- Environment variables.
- Port mapping.
- Persistent database volumes.
- Service dependencies.
- MySQL health checks.
- Docker Compose orchestration.

### Run Application

Build and start containers:

```bash
docker compose up --build -d
```

Check running containers:

```bash
docker compose ps
```

View application logs:

```bash
docker compose logs -f app
```

Stop containers:

```bash
docker compose down
```

---

# 🌐 API Overview

### Student Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/students` | Add student |
| GET | `/students` | Get all students |
| GET | `/students/{id}` | Get student by ID |
| PUT | `/students/{id}` | Update student |
| DELETE | `/students/{id}` | Delete student |
| GET | `/students` | Get students with pagination |

### Example Student JSON

```json
{
  "name": "Arun",
  "email": "arun@example.com",
  "age": 21
}
```

*Actual request fields depend on the DTO implementation.*

---

# 🧰 Installation & Setup

### Prerequisites

Install the following:

- Java 17
- Maven
- MySQL
- Git
- Docker Desktop (for containerized execution)

### 1. Clone Repository

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

### 2. Navigate to Project

```bash
cd student-management-system
```

### 3. Configure Database

Update `application.properties` or provide environment variables.

Example:

```properties
spring.datasource.url=${DB_URL}
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### 4. Run Application

```bash
./mvnw spring-boot:run
```

Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

### 5. Access Application

```text
http://localhost:8081
```

Swagger:

```text
http://localhost:8081/swagger-ui/index.html
```

---

# ☁️ Cloud Deployment

The backend application was prepared for cloud deployment with external database connectivity.

Deployment considerations:

- Production environment variables.
- External MySQL database.
- Database connection configuration.
- Cloud application hosting.
- Production API testing.

**Production API:** Add your deployed backend URL here.

---

# 📚 Concepts Learned

This project covers the following backend development concepts:

| Category | Concepts |
|---|---|
| Java | OOP, Collections, Optional, Streams, Method References |
| Spring Boot | Dependency Injection, Beans, Configuration |
| REST API | HTTP Methods, Status Codes, ResponseEntity |
| JPA | Entities, Repositories, ORM |
| Database | MySQL, SQL, Relationships |
| Validation | Bean Validation, Custom Messages |
| Exception Handling | Custom Exceptions, Global Handlers |
| Architecture | Layered Architecture, DTO, Mapper |
| Pagination | Page, Pageable, PageRequest |
| Documentation | Swagger, OpenAPI |
| Testing | JUnit, Mockito, MockMvc |
| Security | Spring Security, BCrypt |
| Authentication | JWT, RSA, Stateless Authentication |
| DevOps | Docker, Docker Compose |
| Deployment | Environment Variables, Cloud Hosting |
| Version Control | Git, GitHub |

---

# 🎯 Project Outcome

Through this project, I gained practical experience in developing a backend application using Java and Spring Boot.

Rather than focusing only on basic CRUD operations, I extended the application with validation, exception handling, DTO mapping, pagination, testing, security, JWT authentication, and Docker containerization.

The project helped me understand how different backend components interact to build a structured REST API application.

---

## 👩‍💻 Developer

<div align="center">

### Tamilarasi G

**Java Backend Developer | Spring Boot Developer**

B.E. Computer Science and Engineering

KCG College of Technology

[![GitHub](https://img.shields.io/badge/GitHub-181717?style=for-the-badge&logo=github&logoColor=white)](https://github.com/TamilarasiG3)

</div>

---

<div align="center">

### ⭐ If you find this project interesting, consider giving it a star!

**Built with Java, Spring Boot & a focus on Backend Development.**

</div>
