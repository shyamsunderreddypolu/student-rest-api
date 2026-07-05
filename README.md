# Student REST API (CRUD Mini-Project)

A professional, robust, and clean Spring Boot RESTful API designed to manage Student records in a MySQL database. This project is built using modern Java development practices and showcases a clean layered architecture (Controller, Service, Repository, Entity).

It serves as a perfect portfolio mini-project demonstrating CRUD (Create, Read, Update, Delete) operations, exception handling, data mapping, and Spring Data JPA integration.

---

## 🚀 Features

- **Full CRUD Support**: Manage student records (Create, Read, Update, Delete) via HTTP requests.
- **Robust Validation**: Business logic checks, such as preventing duplicate email addresses during creation and update operations.
- **Clean Layered Architecture**:
  - **Controller Layer**: Handles HTTP requests, routes, mappings, and REST responses.
  - **Service Layer**: Implements business rules and transactional logic.
  - **Repository Layer**: Interacts with MySQL database using Spring Data JPA.
  - **Entity Layer**: Defines the database schema and structure using Hibernate JPA annotations.
- **Auto-Database Creation**: Automatically bootstrap database tables using Hibernate DDL Auto.
- **Standard HTTP Responses**: Proper use of HTTP status codes (`200 OK`, `201 Created`, `400 Bad Request`, `404 Not Found`).

---

## 🛠️ Tech Stack

- **Backend Framework**: Spring Boot 3.3.4
- **Language**: Java 17
- **Database**: MySQL 8.x
- **ORM & Data Access**: Spring Data JPA / Hibernate
- **Build Tool**: Maven

---

## ⚙️ Configuration & Database Setup

### 1. Create the Database
The application is configured to automatically create the database if it doesn't exist, but you can also create it manually in your MySQL Server:
```sql
CREATE DATABASE student_db;
```

### 2. Configure Database Credentials
Open the `src/main/resources/application.properties` file and update the username and password to match your local MySQL configuration:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/student_db?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
spring.datasource.username=YOUR_MYSQL_USERNAME
spring.datasource.password=YOUR_MYSQL_PASSWORD
```

---

## 🏃 How to Run the Application

You can run the application using Maven from the terminal:

1. **Clean and Build the project**:
   ```bash
   mvn clean package
   ```
2. **Run the Spring Boot App**:
   ```bash
   mvn spring-boot:run
   ```
The application will start on port `8080`. You can access it at `http://localhost:8080`.

---

## 📡 API Endpoints & Usage

### Base URL: `http://localhost:8080/students`

| HTTP Method | Endpoint | Description | Status Code (Success / Error) |
|---|---|---|---|
| **POST** | `/students` | Create a new student | `201 Created` / `400 Bad Request` |
| **GET** | `/students` | Get all students | `200 OK` |
| **GET** | `/students/{id}` | Get student details by ID | `200 OK` / `404 Not Found` |
| **PUT** | `/students/{id}` | Update student details by ID | `200 OK` / `400 Bad Request` |
| **DELETE** | `/students/{id}` | Delete a student by ID | `200 OK` / `404 Not Found` |

---

### Endpoints Detailed Examples

#### 1. Create a New Student
- **Request Method**: `POST`
- **URL**: `/students`
- **Request Body (JSON)**:
```json
{
  "firstName": "John",
  "lastName": "Doe",
  "email": "john.doe@example.com",
  "age": 21
}
```
- **Response Body (JSON - 201 Created)**:
```json
{
  "id": 1,
  "firstName": "John",
  "lastName": "Doe",
  "email": "john.doe@example.com",
  "age": 21
}
```
- **Response Body (JSON - 400 Bad Request if Email exists)**:
```text
Email already taken: john.doe@example.com
```

---

#### 2. Get All Students
- **Request Method**: `GET`
- **URL**: `/students`
- **Response Body (JSON - 200 OK)**:
```json
[
  {
    "id": 1,
    "firstName": "John",
    "lastName": "Doe",
    "email": "john.doe@example.com",
    "age": 21
  }
]
```

---

#### 3. Get Student by ID
- **Request Method**: `GET`
- **URL**: `/students/1`
- **Response Body (JSON - 200 OK)**:
```json
{
  "id": 1,
  "firstName": "John",
  "lastName": "Doe",
  "email": "john.doe@example.com",
  "age": 21
}
```
- **Response Body (JSON - 404 Not Found if ID does not exist)**:
```text
Student not found with ID: 1
```

---

#### 4. Update Student Details
- **Request Method**: `PUT`
- **URL**: `/students/1`
- **Request Body (JSON)**:
```json
{
  "firstName": "John",
  "lastName": "Smith",
  "email": "john.smith@example.com",
  "age": 22
}
```
- **Response Body (JSON - 200 OK)**:
```json
{
  "id": 1,
  "firstName": "John",
  "lastName": "Smith",
  "email": "john.smith@example.com",
  "age": 22
}
```

---

#### 5. Delete a Student
- **Request Method**: `DELETE`
- **URL**: `/students/1`
- **Response (200 OK)**:
```text
Student deleted successfully with ID: 1
```

---

## 🧪 Testing the API
You can test the API endpoints using **Postman** by creating requests with the details provided above, or by using **cURL** in your command line.

### Example cURL command to create a student:
```bash
curl -X POST http://localhost:8080/students \
  -H "Content-Type: application/json" \
  -d '{"firstName":"Jane","lastName":"Smith","email":"jane.smith@example.com","age":20}'
```
