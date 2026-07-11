# 📖 Journal Application

A secure **RESTful Journal Management API** built using **Spring Boot** and **MongoDB Atlas**. The application enables users to securely create and manage personal journal entries while implementing **authentication**, **authorization**, and **role-based access control** using **Spring Security Basic Authentication**.

This project demonstrates backend development concepts including REST APIs, Spring Security, MongoDB integration, layered architecture, and unit testing.

---

## 🚀 Features

### User Features

* User Registration
* Secure Login using Spring Security Basic Authentication
* Create Journal Entries
* View Personal Journal Entries
* Update Existing Journal Entries
* Delete Journal Entries
* Users can access only their own journal entries

### Admin Features

* View All Users
* Delete Users
* View All Journal Entries
* Role-Based Access Control (`ROLE_USER`, `ROLE_ADMIN`)

### Security

* Spring Security Basic Authentication
* Authentication & Authorization
* Protected REST APIs
* User-specific resource access

### Database

* MongoDB Atlas Cloud Database
* Spring Data MongoDB

### Additional Features

* Weather API Integration
* Redis Caching
* Email Service
* Scheduled Tasks
* Unit Testing with JUnit

---

# 🛠️ Tech Stack

| Technology          | Purpose                        |
| ------------------- | ------------------------------ |
| Java 17             | Programming Language           |
| Spring Boot 2.7.18  | Backend Framework              |
| Spring Security     | Authentication & Authorization |
| MongoDB Atlas       | Cloud Database                 |
| Spring Data MongoDB | Database Access                |
| Redis               | Caching                        |
| Maven               | Build Tool                     |
| Lombok              | Boilerplate Reduction          |
| JUnit 5             | Unit Testing                   |

---

# 🏗️ Architecture

```
Client
   │
   ▼
Spring Security
   │
   ▼
Controllers
   │
   ▼
Services
   │
   ▼
Repositories
   │
   ▼
MongoDB Atlas
```

---

# 📂 Project Structure

```text
journal-application
│
├── src
│   ├── main
│   │   ├── controller
│   │   ├── service
│   │   ├── repository
│   │   ├── entity
│   │   ├── config
│   │   ├── filter
│   │   ├── scheduler
│   │   └── apiResponse
│   │
│   └── test
│
├── pom.xml
├── README.md
└── .gitignore
```

---

# 🔌 REST API Overview

| Method | Description       | Access        |
| ------ | ----------------- | ------------- |
| POST   | Register User     | Public        |
| GET    | Login             | Authenticated |
| POST   | Create Journal    | User          |
| GET    | View Journals     | User          |
| PUT    | Update Journal    | User          |
| DELETE | Delete Journal    | User          |
| GET    | View All Users    | Admin         |
| DELETE | Delete User       | Admin         |
| GET    | View All Journals | Admin         |

> **Note:** Endpoint paths may vary depending on your controller mappings.

---

# ⚙️ Installation

Clone the repository:

```bash
git clone https://github.com/MOKSHITH096/journal-application.git
```

Navigate to the project:

```bash
cd journal-application
```

Build the project:

```bash
mvn clean install
```

Run the application:

```bash
mvn spring-boot:run
```

The application starts on:

```
http://localhost:8081
```

---

# 🔐 Configuration

The project uses environment variables for sensitive credentials.

Required variables:

* `MONGODB_URI`
* `REDIS_URL`
* `MAIL_USERNAME`
* `MAIL_PASSWORD`
* `WEATHER_API_KEY`

---

# 🧪 Testing

Run the test suite:

```bash
mvn test
```

---

# 📸 API Screenshots

Create a `screenshots/` folder and add images for:

* User Registration
* User Login
* Create Journal
* View Journals
* Update Journal
* Delete Journal
* Admin APIs
* Weather API

---

# 🚀 Future Enhancements

* JWT Authentication
* Swagger/OpenAPI Documentation
* Docker Support
* Global Exception Handling
* Request Validation
* Pagination & Sorting
* CI/CD Pipeline

---

## 👨‍💻 Author

**Mokshith**

If you found this project useful, consider giving it a ⭐ on GitHub.
