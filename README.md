# 🎓 Student Management System

### A RESTful Backend Application Built with Java & Spring Boot

A backend application designed to manage student records through REST APIs. It provides student registration, record management, searching, filtering, sorting, and pagination, with validation and exception handling.

---

## 🚀 Features

- **Student Management** – Create, retrieve, update, and delete student records.
- **Pagination** – Retrieve student records in manageable pages.
- **Sorting** – Sort records by ID, name, email, or age.
- **Search** – Find students by name, ignoring case.
- **Age Filtering** – Filter students by exact age or age range.
- **Input Validation** – Validate incoming student data.
- **Exception Handling** – Centralized error handling with meaningful responses.
- **API Documentation** – Explore and test endpoints using Swagger UI.
- **Automated Testing** – Unit, controller, and database integration tests.

---

## 🛠️ Tech Stack

| Technology | Purpose |
|---|---|
| Java 17 | Programming language |
| Spring Boot | Backend framework |
| Spring Data JPA | Database operations |
| MySQL | Main database |
| H2 Database | Integration testing |
| Maven | Dependency management and build |
| JUnit 5 | Unit testing |
| Mockito | Mocking dependencies |
| MockMvc | Controller testing |
| Swagger / OpenAPI | API documentation |

---

## 🏗️ Project Architecture

The application follows a layered architecture:

```text
src/main/java/com/student/student_management_system
│
├── controller
│   └── StudentController.java
│
├── service
│   └── StudentService.java
│
├── repository
│   └── StudentRepository.java
│
├── entity
│   └── Student.java
│
├── dto
│   ├── StudentRequestDto.java
│   └── StudentResponseDTO.java
│
├── mapper
│   └── StudentMapper.java
│
└── exception
    ├── StudentNotFoundException.java
    └── GlobalExceptionHandler.java
```

**Request flow:**

`Client → Controller → Service → Repository → Database`

---

## 📡 REST API Endpoints

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/students` | Register a student |
| GET | `/students` | Retrieve all students |
| GET | `/students/{id}` | Retrieve student by ID |
| PUT | `/students/{id}` | Update student details |
| DELETE | `/students/delete/{id}` | Delete a student |
| GET | `/students/page` | Retrieve paginated records |
| GET | `/students/sort` | Sort student records |
| GET | `/students/search?name=Arun` | Search by name |
| GET | `/students/age?age=20` | Filter by age |
| GET | `/students/age-range?minAge=18&maxAge=22` | Filter by age range |

---

## ⚙️ Getting Started

### Prerequisites

Make sure you have installed:

- Java 17 or later
- MySQL 8+
- Git

### 1. Clone the repository

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

### 2. Navigate to the project

```bash
cd student-management-system
```

### 3. Configure the database

Create a MySQL database:

```sql
CREATE DATABASE student_management;
```

Update your `application.properties` with your MySQL credentials.

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/student_management
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
```

Do not commit real database passwords to GitHub.

### 4. Run the application

On Windows:

```bash
.\mvnw.cmd spring-boot:run
```

The application runs at:

`http://localhost:8081`

---

## 📖 API Documentation

Swagger UI:

`http://localhost:8081/swagger-ui.html`

Use Swagger UI to explore endpoints, send requests, and inspect API responses.

---

## 🧪 Testing

The project includes three testing levels:

| Testing Type | Tools |
|---|---|
| Service Unit Testing | JUnit 5 + Mockito |
| Controller Testing | MockMvc |
| Integration Testing | Spring Boot + H2 |

Run all tests:

```bash
.\mvnw.cmd test
```

---

## 📚 Concepts Practiced

- REST API development
- Layered architecture
- Dependency injection
- DTO pattern
- Object mapping
- Spring Data JPA
- Database integration
- Bean validation
- Global exception handling
- Pagination and sorting
- Unit and integration testing

---

## 👨‍💻 Author

**Tamilarasi G**

Computer Science & Engineering Student

Interested in Java Backend Development and Software Engineering.

---

⭐ If you find this project useful, consider giving it a star!