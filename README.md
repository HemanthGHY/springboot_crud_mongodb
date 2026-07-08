# 🚀 Employee Management System

A production-ready **Employee Management System** built using **Spring Boot**, **MongoDB**, and **Java**. This project demonstrates clean architecture, RESTful API development, DTO pattern, validation, exception handling, pagination, sorting, Swagger API documentation, and MongoDB integration.

---

## ✨ Features

* Employee CRUD Operations
* RESTful API Design
* DTO Pattern (Request & Response)
* Service Layer Architecture
* MongoDB Integration
* Validation using Jakarta Validation
* Global Exception Handling
* Pagination & Sorting
* Duplicate Email Validation
* Swagger/OpenAPI Documentation
* CORS Configuration
* Logging using SLF4J
* Standardized API Responses
* MongoDB Indexing
* Auditing (`createdAt`, `updatedAt`)

---

## 🛠️ Tech Stack

* Java
* Spring Boot 3.5.3
* Spring Data MongoDB
* MongoDB
* Maven
* Lombok
* SpringDoc OpenAPI (Swagger)
* Jakarta Validation
* SLF4J

---

## 📂 Project Structure

```text
employee_management_system
│
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com.ghy.springboot_crud_mongodb
│   │   │       ├── config
│   │   │       ├── constants
│   │   │       ├── controller
│   │   │       ├── dto
│   │   │       ├── exception
│   │   │       ├── mapper
│   │   │       ├── model
│   │   │       ├── repository
│   │   │       ├── service
│   │   │       ├── util
│   │   │       └── SpringbootCrudMongodbApplication.java
│   │   │
│   │   └── resources
│   │       └── application.properties
│   │
│   └── test
│
├── pom.xml
├── README.md
└── .gitignore
```

---

## ⚙️ Prerequisites

* Java 21 or Java 25
* Maven 3.9+
* MongoDB Community Server

---

## 🚀 Getting Started

### Clone the Repository

```bash
git clone https://github.com/HemanthGHY/employee_management_system.git
```

### Navigate to the Project

```bash
cd employee_management_system
```

### Build the Project

```bash
mvn clean install
```

### Run the Application

```bash
mvn spring-boot:run
```

The application starts at:

```text
http://localhost:8080
```

---

## 🗄️ MongoDB Configuration

Default configuration:

```properties
spring.data.mongodb.uri=mongodb://localhost:27017/employee_db
```

---

## 📖 Swagger Documentation

Once the application is running, open:

```text
http://localhost:8080/swagger-ui/index.html
```

---

## 📡 API Endpoints

| Method | Endpoint                 | Description        |
| ------ | ------------------------ | ------------------ |
| POST   | `/api/v1/employees`      | Create Employee    |
| GET    | `/api/v1/employees`      | Get All Employees  |
| GET    | `/api/v1/employees/{id}` | Get Employee by ID |
| PUT    | `/api/v1/employees/{id}` | Update Employee    |
| DELETE | `/api/v1/employees/{id}` | Delete Employee    |

---

## 📥 Sample Request

```json
{
  "name": "John Doe",
  "email": "john@example.com",
  "department": "IT",
  "salary": 65000
}
```

---

## 📤 Sample Response

```json
{
  "success": true,
  "message": "Employee created successfully",
  "data": {
    "id": "686d11f8d3d7cb12c45ab123",
    "name": "John Doe",
    "email": "john@example.com",
    "department": "IT",
    "salary": 65000.0
  }
}
```

---

## 📌 Future Enhancements

* JWT Authentication
* Role-Based Authorization
* Search & Filter APIs
* Docker & Docker Compose
* Unit & Integration Testing
* GitHub Actions CI/CD
* Cloud Deployment (AWS / Azure)

---

## 👨‍💻 Author

**Hemanth G**

GitHub: https://github.com/HemanthGHY

---

## ⭐ If you found this project helpful, consider giving it a star.
