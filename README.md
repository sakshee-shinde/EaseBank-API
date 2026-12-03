# BankEase API

A banking REST API built with **Java, Spring Boot, Spring Data JPA and MySQL**. It manages bank accounts and handles deposit and withdrawal transactions.

## Features
- Create, view, update and delete accounts
- Get one account by ID or list all accounts
- Deposit and withdraw money, with a balance check on withdrawals
- Input validation and clean JSON error responses
- Layered architecture: Controller, Service, Repository, Entity

## Tech stack
Java 17 | Spring Boot 3 | Spring Data JPA (Hibernate) | MySQL | Maven | Postman

## Project structure
```
src/main/java/com/bankease
 ├── controller   AccountController      (handles HTTP requests)
 ├── service      AccountService         (business logic)
 ├── repository   AccountRepository      (database access)
 ├── entity       Account                (database table)
 ├── dto          AccountRequest, AmountRequest
 └── exception    custom exceptions and global error handler
```

## How to run
1. Install Java 17, Maven and MySQL.
2. In `src/main/resources/application.properties`, set your MySQL username and password. The database `bankease_db` is created automatically.
3. Run:
   ```
   mvn spring-boot:run
   ```
4. The API starts on `http://localhost:8080`.

## API endpoints
| Method | URL | What it does |
|--------|-----|--------------|
| POST | `/api/accounts` | Create an account |
| GET | `/api/accounts/{id}` | Get an account by ID |
| GET | `/api/accounts` | Get all accounts |
| PUT | `/api/accounts/{id}` | Update the account holder name |
| DELETE | `/api/accounts/{id}` | Delete an account |
| POST | `/api/accounts/{id}/deposit` | Deposit money |
| POST | `/api/accounts/{id}/withdraw` | Withdraw money |

## Sample requests
Create an account (`POST /api/accounts`):
```json
{
  "accountHolderName": "Sakshi Shinde",
  "balance": 5000
}
```
Deposit (`POST /api/accounts/1/deposit`):
```json
{ "amount": 1000 }
```
Withdrawing more than the balance returns `400 Bad Request` with the message "Insufficient balance".

## Testing
All endpoints were tested using Postman.

## Author
Sakshi Shinde
