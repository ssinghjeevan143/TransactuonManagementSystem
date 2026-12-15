# Transaction Management System

<div align="center">

![Java](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.0.2-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Bootstrap](https://img.shields.io/badge/Bootstrap-5-7952B3?style=for-the-badge&logo=bootstrap&logoColor=white)

**A clean full-stack banking demo for managing accounts, recording transactions, transferring funds, and monitoring spending.**

[Features](#-features) • [Tech Stack](#-tech-stack) • [Getting Started](#-getting-started) • [API Reference](#-api-reference) • [Project Structure](#-project-structure)

</div>

---

## Overview

Transaction Management System (TMS) is a Spring Boot application that demonstrates REST API development, JPA persistence, account management, and financial transaction workflows. It includes a lightweight Bootstrap web dashboard and a MySQL-backed service layer.

> The application tracks account status, debit/credit transactions, balances, transfer history, and a simple spending threshold.

## Features

- **Account management** — Create accounts with an initial balance and view active accounts.
- **Soft deletion** — Deactivate accounts while retaining their records and transaction history.
- **Debit and credit entries** — Add typed transactions for an account.
- **Fund transfers** — Move money between accounts and automatically record both sides of the transfer.
- **Transaction history** — Retrieve all transactions associated with an account.
- **Spending alerts** — Identify accounts whose cumulative debit amount exceeds `5000`.
- **Responsive dashboard** — Interact with the API through a Bootstrap 5 interface.
- **Centralized exceptions** — Handle missing accounts, insufficient balances, invalid inputs, and inactive accounts consistently.

## Tech Stack

| Layer | Technology |
| --- | --- |
| Language | Java 21 |
| Framework | Spring Boot 4.0.2 |
| Persistence | Spring Data JPA / Hibernate |
| Database | MySQL |
| Frontend | HTML5, Bootstrap 5, vanilla JavaScript |
| Build Tool | Maven Wrapper |
| Utilities | Lombok |

## Architecture

```mermaid
flowchart LR
    UI["Bootstrap Web Dashboard"]
    API["Spring REST Controllers"]
    SERVICE["Service Layer"]
    JPA["Spring Data JPA"]
    DB[(MySQL)]

    UI -->|HTTP / JSON| API
    API --> SERVICE
    SERVICE --> JPA
    JPA --> DB
```

The application follows a controller → service → repository → database flow:

- **Controllers** expose REST endpoints.
- **Services** enforce business rules and database operations.
- **Repositories** manage JPA persistence.
- **Entities** model accounts and transactions.
- **DTOs** carry structured transaction requests.

## Getting Started

### Prerequisites

- Java 21 or later
- Maven 3.9+ _(optional; the Maven Wrapper is included)_
- MySQL 8+ running locally

### 1. Clone the repository

```bash
git clone https://github.com/ssinghjeevan143/TransactuonManagementSystem.git
cd TransactuonManagementSystem
```

### 2. Create the database

```sql
CREATE DATABASE tms_db;
```

The application uses Hibernate's `ddl-auto=update` setting, so it will create and update the required tables automatically.

### 3. Configure MySQL

Edit `transaction-management-system/transaction-management-system/src/main/resources/application.properties` if your credentials differ:

```properties
server.port=8081

spring.datasource.url=jdbc:mysql://localhost:3306/tms_db
spring.datasource.username=root
spring.datasource.password=root
```

For a safer local setup, environment variables can be added to `application.properties`:

```properties
spring.datasource.username=${DB_USERNAME:root}
spring.datasource.password=${DB_PASSWORD:root}
```

### 4. Run the application

**Linux / macOS**

```bash
cd transaction-management-system/transaction-management-system
./mvnw spring-boot:run
```

**Windows**

```powershell
cd transaction-management-system\transaction-management-system
.\mvnw.cmd spring-boot:run
```

The backend starts on `http://localhost:8081`.

Open `src/main/resources/static/index.html` with a local web server or serve the Spring static resources. After starting the app, visit:

```text
http://localhost:8081/
```

> The dashboard's `BASE_URL` currently uses port `8080`. Change it to `8081` in `src/main/resources/static/index.html` if both frontend API calls and the backend run on the configured port.

## API Reference

Base URL: `http://localhost:8081`

### Accounts

| Method | Endpoint | Description |
| --- | --- | --- |
| `POST` | `/api/accounts?name={name}&balance={balance}` | Create an account |
| `GET` | `/api/accounts` | List active accounts |
| `GET` | `/api/accounts/deleted` | List deleted accounts |
| `DELETE` | `/api/accounts/{id}` | Mark an account as deleted |

**Create an account**

```bash
curl -X POST "http://localhost:8081/api/accounts?name=Jeevan&balance=10000"
```

**List active accounts**

```bash
curl http://localhost:8081/api/accounts
```

### Transactions

| Method | Endpoint | Description |
| --- | --- | --- |
| `POST` | `/api/transactions` | Record a debit or credit transaction |
| `POST` | `/api/transactions/accounts/transfer?from={id}&to={id}&amount={amount}` | Transfer money between accounts |
| `GET` | `/api/transactions/api/{accountId}` | Get an account's transaction history |
| `GET` | `/api/transactions/alert/{accountId}` | Check the account spending alert |

**Record a debit**

```bash
curl -X POST http://localhost:8081/api/transactions \
  -H "Content-Type: application/json" \
  -d '{
    "accountId": 1,
    "amount": 750,
    "type": "DEBIT"
  }'
```

**Transfer funds**

```bash
curl -X POST "http://localhost:8081/api/transactions/accounts/transfer?from=1&to=2&amount=500"
```

**Get transaction history**

```bash
curl http://localhost:8081/api/transactions/api/1
```

**Check a spending alert**

```bash
curl http://localhost:8081/api/transactions/alert/1
```

### API response notes

- Account statuses are `ACTIVE` or `DELETED`.
- Transaction types are `DEBIT` or `CREDIT`.
- Invalid balances, unknown accounts, invalid types, and insufficient transfer funds are handled through the application's global exception handler.
- Spending alerts are triggered when cumulative debits for an account exceed `5000`.

## Project Structure

```text
TransactuonManagementSystem/
└── transaction-management-system/
    └── transaction-management-system/
        ├── mvnw
        ├── pom.xml
        └── src/
            ├── main/
            │   ├── java/com/jeevan/tms/transaction_management_system/
            │   │   ├── controller/
            │   │   ├── dto/
            │   │   ├── entity/
            │   │   ├── exception/
            │   │   ├── repository/
            │   │   └── service/
            │   └── resources/
            │       ├── static/
            │       │   └── index.html
            │       └── application.properties
            └── test/
                └── java/
```

## Build and Test

```bash
cd transaction-management-system/transaction-management-system
./mvnw clean test
./mvnw clean package
```

The packaged JAR is generated in `target/` and can be run with:

```bash
java -jar target/transaction-management-system-0.0.1-SNAPSHOT.jar
```

## Development Notes

- Keep MySQL running before starting Spring Boot.
- Hibernate's `update` mode is convenient for development but not recommended as a migration strategy for production.
- Store production credentials with environment variables or a secret manager rather than committing them.
- Use a dedicated test database and schema migration tooling for production deployments.

## Contributing

Contributions are welcome.

1. Fork the repository.
2. Create a feature branch: `git checkout -b feature/my-feature`
3. Commit your changes: `git commit -m "Add my feature"`
4. Push the branch: `git push origin feature/my-feature`
5. Open a pull request.

## Author

**Jeevan Singh**

- GitHub: [@ssinghjeevan143](https://github.com/ssinghjeevan143)
