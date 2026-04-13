# 📚 Bookstore REST API

A RESTful API for managing a bookstore's inventory, built with Spring Boot and MySQL.

## 🛠️ Technologies Used
- Java 17
- Spring Boot 3.1.5
- Spring Data JPA
- MySQL 8.0
- Maven
- Postman (for testing)

## 🚀 How to Run Locally

### Prerequisites
- JDK 17+
- MySQL 8.0+
- Maven

### Setup
1. Clone the repository
2. Create MySQL database: `CREATE DATABASE bookstore_db;`
3. Update `application.properties` with your MySQL credentials
4. Run: `mvn spring-boot:run`

## 📡 API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/books` | Create a new book |
| GET | `/api/books` | Get all books (paginated) |
| GET | `/api/books/{id}` | Get book by ID |
| PUT | `/api/books/{id}` | Update a book |
| DELETE | `/api/books/{id}` | Delete a book |
| GET | `/api/books/search` | Search books (Bonus) |

## 📝 Sample API Calls

### Create Book
```bash
POST http://localhost:8080/api/books
Content-Type: application/json

{
    "title": "The Alchemist",
    "author": "Paulo Coelho",
    "price": 15.99,
    "isbn": "9780062502173",
    "publishedDate": "1988-01-01"
}