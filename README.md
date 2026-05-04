# 💳 Digital Wallet System

<div align="center">

![Java](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.0.6-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-3.8+-C71A36?style=for-the-badge&logo=apache-maven&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-8.0+-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![License](https://img.shields.io/badge/License-MIT-green?style=for-the-badge)

A comprehensive RESTful API for managing digital wallets with support for user registration, fund transfers, and transaction history tracking.

[Features](#-features) • [Prerequisites](#-prerequisites) • [Installation](#-installation) • [API Documentation](#-api-documentation) • [Project Structure](#-project-structure)

</div>

---

## 📋 Overview

**Digital Wallet System** is a modern Spring Boot application that provides a complete solution for managing digital wallets. It enables users to register accounts, create wallets, deposit and withdraw funds, transfer money between wallets, and track their transaction history with comprehensive reporting capabilities.

The application is built with enterprise-grade architecture patterns, comprehensive error handling, and industry-standard security practices.

---

## ✨ Features

### 👤 User Management
- **User Registration**: Create new user accounts with unique credentials
- **Profile Management**: Retrieve and manage user profile information
- **Automatic Wallet Creation**: Automatically generates a wallet upon user registration
- **Email Validation**: Ensures unique email addresses across the system

### 💰 Wallet Operations
- **Deposit Funds**: Add money to wallets with validation
- **Withdraw Funds**: Safely remove funds with balance verification
- **Transfer Money**: Send funds between wallets with transaction tracking
- **Real-time Balance**: Get current wallet balance at any time
- **Transaction Status**: Track the status of all transactions

### 📊 Transaction Management
- **Comprehensive History**: View complete transaction history with pagination
- **Transaction Types**: Support for deposits, withdrawals, and transfers
- **Transaction Details**: Detailed information including timestamps and amounts
- **Sort & Filter**: Query transactions with flexible sorting and pagination options
- **Audit Trail**: Complete record of all financial activities

### 🔒 Security & Validation
- **Input Validation**: Comprehensive validation using Jakarta Validation
- **Exception Handling**: Global exception handler with meaningful error messages
- **Resource Protection**: Proper authorization and resource validation
- **Error Responses**: Standardized error response format

### 📚 API Documentation
- **Swagger UI**: Interactive API documentation with OpenAPI 3.0
- **Endpoint Documentation**: Detailed descriptions for all endpoints
- **Request/Response Examples**: Clear examples of data structures

---

## 🛠️ Prerequisites

Before you begin, ensure you have the following installed:

- **Java Development Kit (JDK)**: Version 21 or higher
  ```bash
  java -version
  ```

- **Apache Maven**: Version 3.8 or higher
  ```bash
  mvn -version
  ```

- **MySQL Database**: Version 8.0 or higher
  ```bash
  mysql --version
  ```

- **Git**: For cloning the repository
  ```bash
  git --version
  ```

---

## 🚀 Installation & Setup

### Step 1: Clone the Repository

```bash
git clone https://github.com/abdallahesham012/Digital-Wallet-API.git
cd "Digital Wallet System"
```

### Step 2: Configure Database

Create a MySQL database:

```sql
CREATE DATABASE digital_wallet;
```

Update the database configuration in `src/main/resources/application.properties`:

```properties
# Database Configuration
spring.datasource.url=jdbc:mysql://localhost:3306/digital_wallet?useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=your_password
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# JPA Configuration
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=false
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL8Dialect
spring.jpa.properties.hibernate.format_sql=true

# Application Configuration
server.port=8080
server.servlet.context-path=/api
```

### Step 3: Build the Project

```bash
mvn clean install
```

### Step 4: Run the Application

```bash
mvn spring-boot:run
```

Or run the JAR file directly:

```bash
java -jar target/digital-wallet-0.0.1-SNAPSHOT.jar
```

The application will start on `http://localhost:8080`

---

## 📖 API Documentation

### Interactive Swagger UI

Once the application is running, access the Swagger UI at:

```
http://localhost:8080/swagger-ui.html
```

### API Base URL

```
http://localhost:8080/api
```

### User Endpoints

#### Register a New User

```http
POST /api/users/register
Content-Type: application/json

{
  "userName": "john_doe",
  "email": "john@example.com"
}
```

**Response (201 Created):**
```json
{
  "id": 1,
  "userName": "john_doe",
  "email": "john@example.com",
  "wallet": {
    "id": 1,
    "balance": 0.0,
    "createdAt": "2024-05-04T10:00:00"
  }
}
```

#### Get User Details

```http
GET /api/users/{id}
```

**Response (200 OK):**
```json
{
  "id": 1,
  "userName": "john_doe",
  "email": "john@example.com",
  "wallet": {
    "id": 1,
    "balance": 1500.50,
    "createdAt": "2024-05-04T10:00:00"
  }
}
```

### Wallet Endpoints

#### Get Wallet Details

```http
GET /api/wallets/{id}
```

#### Deposit Funds

```http
POST /api/wallets/{id}/deposit
Content-Type: application/json

{
  "amount": 500.00
}
```

**Response (200 OK):**
```json
{
  "walletId": 1,
  "message": "Deposit successful",
  "newBalance": 500.00,
  "transactionId": 1
}
```

#### Withdraw Funds

```http
POST /api/wallets/{id}/withdraw
Content-Type: application/json

{
  "amount": 100.00
}
```

#### Transfer Funds

```http
POST /api/wallets/transfer
Content-Type: application/json

{
  "fromWalletId": 1,
  "toWalletId": 2,
  "amount": 250.00
}
```

**Response (200 OK):**
```json
{
  "message": "Transfer successful",
  "transactionId": 5,
  "fromWalletBalance": 250.00,
  "toWalletBalance": 750.00
}
```

### Transaction Endpoints

#### Get Transaction History

```http
GET /api/wallets/{walletId}/transactions?page=0&size=10&sort=createdAt,desc
```

**Response (200 OK):**
```json
{
  "content": [
    {
      "id": 5,
      "walletId": 1,
      "type": "TRANSFER",
      "amount": 250.00,
      "description": "Transfer to Wallet #2",
      "status": "COMPLETED",
      "createdAt": "2024-05-04T11:30:00"
    },
    {
      "id": 1,
      "walletId": 1,
      "type": "DEPOSIT",
      "amount": 500.00,
      "description": "Initial deposit",
      "status": "COMPLETED",
      "createdAt": "2024-05-04T10:00:00"
    }
  ],
  "totalElements": 5,
  "totalPages": 1,
  "currentPage": 0
}
```

---

## 🏗️ Project Structure

```
digital-wallet-system/
├── src/
│   ├── main/
│   │   ├── java/com/abdallah/wallet/
│   │   │   ├── DigitalWalletApplication.java          # Application entry point
│   │   │   ├── controllers/                           # REST Controllers
│   │   │   │   ├── UserController.java                # User endpoints
│   │   │   │   └── WalletController.java              # Wallet & transaction endpoints
│   │   │   ├── services/                              # Business logic
│   │   │   │   ├── UserService.java                   # User operations
│   │   │   │   ├── WalletService.java                 # Wallet operations
│   │   │   │   └── TransactionService.java            # Transaction operations
│   │   │   ├── repositories/                          # Data access layer
│   │   │   │   ├── UserRepository.java                # User data access
│   │   │   │   ├── WalletRepository.java              # Wallet data access
│   │   │   │   └── TransactionRepository.java         # Transaction data access
│   │   │   ├── entities/                              # JPA entities
│   │   │   │   ├── User.java                          # User entity
│   │   │   │   ├── Wallet.java                        # Wallet entity
│   │   │   │   ├── Transaction.java                   # Transaction entity
│   │   │   │   └── TransactionType.java               # Transaction type enum
│   │   │   ├── dtos/                                  # Data Transfer Objects
│   │   │   │   ├── UserRegistrationRequest.java       # User registration DTO
│   │   │   │   ├── WalletRequest.java                 # Wallet request DTO
│   │   │   │   └── TransferRequest.java               # Transfer request DTO
│   │   │   └── exceptions/                            # Exception handling
│   │   │       ├── GlobalExceptionHandler.java        # Global exception handler
│   │   │       ├── ResourceNotFoundException.java     # Resource not found exception
│   │   │       └── UserAlreadyExistsException.java    # User exists exception
│   │   └── resources/
│   │       ├── application.properties                 # Application configuration
│   │       ├── static/                                # Static resources
│   │       └── templates/                             # HTML templates
│   └── test/
│       └── java/com/abdallah/wallet/
│           └── DigitalWalletApplicationTests.java     # Integration tests
├── pom.xml                                            # Maven configuration
├── mvnw                                               # Maven wrapper (Unix/Linux/Mac)
├── mvnw.cmd                                           # Maven wrapper (Windows)
├── HELP.md                                            # Help documentation
└── README.md                                          # This file
```

---

## 💾 Database Schema

### Users Table
```sql
CREATE TABLE users (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  user_name VARCHAR(100) NOT NULL UNIQUE,
  email VARCHAR(100) NOT NULL UNIQUE,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

### Wallets Table
```sql
CREATE TABLE wallets (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  user_id BIGINT NOT NULL UNIQUE,
  balance DECIMAL(15, 2) DEFAULT 0.0,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);
```

### Transactions Table
```sql
CREATE TABLE transactions (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  wallet_id BIGINT NOT NULL,
  type VARCHAR(50) NOT NULL,
  amount DECIMAL(15, 2) NOT NULL,
  description VARCHAR(255),
  status VARCHAR(50) DEFAULT 'COMPLETED',
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (wallet_id) REFERENCES wallets(id) ON DELETE CASCADE
);
```

### Entity Relationships
- **One-to-One**: User ↔ Wallet (each user has one wallet)
- **One-to-Many**: Wallet → Transactions (each wallet has multiple transactions)

---

## 🔧 Technology Stack

| Component | Technology | Version |
|-----------|-----------|---------|
| **Language** | Java | 21 |
| **Framework** | Spring Boot | 4.0.6 |
| **Build Tool** | Maven | 3.8+ |
| **Database** | MySQL | 8.0+ |
| **ORM** | Spring Data JPA | 4.0.6 |
| **Validation** | Jakarta Validation | 4.0+ |
| **API Documentation** | Springdoc OpenAPI | 2.0+ |
| **Lombok** | Lombok | 1.18+ |

---

## 🧪 Testing

Run the test suite:

```bash
mvn test
```

Run specific test class:

```bash
mvn test -Dtest=DigitalWalletApplicationTests
```

Generate test coverage report:

```bash
mvn test jacoco:report
```

---

## 📝 Error Handling

The application implements comprehensive error handling with standardized error responses:

```json
{
  "timestamp": "2024-05-04T10:30:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Invalid amount. Amount must be greater than 0",
  "path": "/api/wallets/1/deposit"
}
```

### Common HTTP Status Codes

| Status | Meaning |
|--------|---------|
| `200` | Success - Request processed successfully |
| `201` | Created - New resource created successfully |
| `400` | Bad Request - Invalid input or validation error |
| `404` | Not Found - Resource not found |
| `409` | Conflict - Resource already exists |
| `500` | Internal Server Error - Server-side error |

---

## 🚦 Running with Maven Wrapper

For convenience, use the Maven wrapper (no Maven installation required):

**On Windows:**
```bash
mvnw.cmd clean install
mvnw.cmd spring-boot:run
```

**On Linux/Mac:**
```bash
./mvnw clean install
./mvnw spring-boot:run
```

---

## 🐛 Troubleshooting

### Database Connection Error
- Verify MySQL is running: `mysql -u root -p`
- Check database credentials in `application.properties`
- Ensure database `digital_wallet` exists

### Port Already in Use
- Change the port in `application.properties`:
  ```properties
  server.port=8081
  ```

### Build Failures
- Clear Maven cache: `mvn clean`
- Rebuild: `mvn install`
- Check Java version: `java -version` (should be 21+)

---

## 📚 Additional Resources

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring Data JPA Documentation](https://spring.io/projects/spring-data-jpa)
- [MySQL Documentation](https://dev.mysql.com/doc/)
- [REST API Best Practices](https://restfulapi.net/)
- [OpenAPI/Swagger Documentation](https://swagger.io/)

---

## 🤝 Contributing

We welcome contributions! Please follow these steps:

1. **Fork** the repository
2. **Create** a feature branch (`git checkout -b feature/amazing-feature`)
3. **Commit** your changes (`git commit -m 'Add some amazing feature'`)
4. **Push** to the branch (`git push origin feature/amazing-feature`)
5. **Open** a Pull Request

### Contribution Guidelines
- Follow Java coding conventions
- Write meaningful commit messages
- Add tests for new features
- Update documentation as needed
- Keep code clean and well-documented

---

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

```
MIT License

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.
```

---

## 👨‍💻 Author

**Abdallah Hesham** - Java Backend Developer

---

## 📊 Project Status

- ✅ Core Features Implemented
- ✅ API Documentation Complete
- ✅ Error Handling System
- 🔄 In Progress: Advanced Features
- 📋 Planned: Mobile App Integration

---

<div align="center">

**[⬆ back to top](#-digital-wallet-system)**

Made with ❤️ by Abdallah

</div>
