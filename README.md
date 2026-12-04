# Spring Boot Banking API

A simple REST API for managing bank accounts, built with Spring Boot 3.2 + Java 21.

This is a learning project — Day 8 of a Java Spring Boot self-development curriculum.

---

## Tech Stack

- Java 21
- Spring Boot 3.2
- Spring Data JPA
- H2 In-Memory Database
- Bean Validation (Jakarta)
- Maven

---

## Project Structure

```
src/main/java/com/example/banking/
├── BankingApplication.java       # Entry point
├── DataSeeder.java               # Seeds 3 accounts on startup
├── controller/
│   └── AccountController.java    # REST endpoints
├── service/
│   └── AccountService.java       # Business logic
├── repository/
│   └── AccountRepository.java    # JpaRepository
├── entity/
│   └── Account.java              # JPA entity + validation
├── exception/
│   ├── AccountNotFoundException.java
│   └── GlobalExceptionHandler.java
└── dto/
    └── AccountDto.java
```

---

## Run Locally

```bash
mvn spring-boot:run
```

Server starts at `http://localhost:8080`

H2 Console: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:bankingdb`
- Username: `sa` / Password: (empty)

---

## API Endpoints

| Method | URL | Description | Status |
|--------|-----|-------------|--------|
| GET | `/api/accounts` | Get all accounts | 200 |
| GET | `/api/accounts/{id}` | Get account by ID | 200 / 404 |
| GET | `/api/accounts/type/{type}` | Filter by type | 200 |
| POST | `/api/accounts` | Create account | 201 / 400 |
| DELETE | `/api/accounts/{id}` | Delete account | 204 / 404 |

---

## Example Requests

**Get all accounts**
```bash
curl http://localhost:8080/api/accounts
```

**Create account**
```bash
curl -X POST http://localhost:8080/api/accounts \
  -H "Content-Type: application/json" \
  -d '{"id":"ACC-010","holderName":"LG","balance":50000,"type":"Savings"}'
```

**Delete account**
```bash
curl -X DELETE http://localhost:8080/api/accounts/ACC-010
```

**404 — account not found**
```bash
curl http://localhost:8080/api/accounts/NOTEXIST
# {"error":"Account not found: NOTEXIST"}
```

**400 — validation error**
```bash
curl -X POST http://localhost:8080/api/accounts \
  -H "Content-Type: application/json" \
  -d '{"id":"ACC-011","holderName":"","balance":-100,"type":"Savings"}'
# {"errors":["holderName: Holder name is required","balance: Balance must be 0 or greater"]}
```

---

## Seed Data

Three accounts are loaded automatically on startup:

| ID | Holder | Balance | Type |
|----|--------|---------|------|
| ACC-001 | LG | 50,000 | Savings |
| ACC-002 | Mom | 20,000 | Savings |
| ACC-003 | Dad | 80,000 | Current |

> Data is reset every time the application restarts (H2 in-memory).
