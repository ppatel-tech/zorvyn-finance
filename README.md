# Finance Data Processing and Access Control Backend

A Spring Boot backend for a finance dashboard system with role-based access control, financial record management, and dashboard analytics.

## Tech Stack

- **Java 17** + **Spring Boot 4.0.5**
- **Spring Security** (HTTP Basic Auth + BCrypt)
- **Spring Data JPA** (Hibernate)
- **MySQL** for persistence
- **Jakarta Validation** for input validation

## Project Structure

```
src/main/java/com/zorvyn/finance/
├── config/
│   ├── SecurityConfig.java          # Security and auth configuration
│   └── DataInitializer.java         # Seeds default admin user
├── controller/
│   ├── UserController.java          # User management endpoints
│   ├── FinancialRecordController.java  # Financial records CRUD + filtering
│   └── DashboardController.java     # Dashboard summary analytics
├── dto/
│   └── DashboardSummaryDTO.java     # Dashboard response format
├── entity/
│   ├── User.java                    # User entity
│   ├── Role.java                    # ADMIN, ANALYST, VIEWER
│   ├── FinancialRecord.java         # Financial record entity
│   └── RecordType.java              # INCOME, EXPENSE
├── exception/
│   └── GlobalExceptionHandler.java  # Centralized error handling
├── repository/
│   ├── UserRepository.java
│   └── FinancialRecordRepository.java
└── service/
    ├── UserService.java
    ├── FinancialRecordService.java
    ├── DashboardService.java
    └── CustomUserDetailsService.java
```

## Setup and Run

### Prerequisites

- Java 17+
- MySQL running on localhost:3306
- Maven (or use the included wrapper `mvnw`)

### Database Setup

Create the database in MySQL:

```sql
CREATE DATABASE finance_db;
```

The tables are auto-created by Hibernate on startup (`spring.jpa.hibernate.ddl-auto=update`).

### Run the Application

```bash
./mvnw spring-boot:run
```

Server starts on `http://localhost:8081`

### Default Admin User

On first startup, a default admin user is seeded automatically:

- **Email:** `admin@zorvyn.com`
- **Password:** `admin123`

Use this to log in and create other users.

## API Endpoints

All endpoints require HTTP Basic Authentication.

### User Management (`/users`) - Admin Only

| Method | Endpoint       | Description         |
|--------|----------------|---------------------|
| POST   | `/users`       | Create a new user   |
| GET    | `/users`       | Get all users       |
| GET    | `/users/{id}`  | Get user by ID      |
| PUT    | `/users/{id}`  | Update user         |
| DELETE | `/users/{id}`  | Delete user         |

**Create User Example:**

```bash
curl -u admin@zorvyn.com:admin123 -X POST http://localhost:8081/users \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Rahul Sharma",
    "email": "rahul@zorvyn.com",
    "password": "rahul123",
    "role": "ANALYST",
    "active": true
  }'
```

### Financial Records (`/records`)

| Method | Endpoint                  | Roles Allowed            | Description              |
|--------|---------------------------|--------------------------|--------------------------|
| POST   | `/records`                | ADMIN                    | Create record            |
| GET    | `/records`                | ADMIN, ANALYST, VIEWER   | Get all records          |
| GET    | `/records/{id}`           | ADMIN, ANALYST, VIEWER   | Get record by ID         |
| PUT    | `/records/{id}`           | ADMIN                    | Update record            |
| DELETE | `/records/{id}`           | ADMIN                    | Delete record            |
| GET    | `/records/type/{type}`    | ADMIN, ANALYST, VIEWER   | Filter by INCOME/EXPENSE |
| GET    | `/records/category/{cat}` | ADMIN, ANALYST, VIEWER   | Filter by category       |
| GET    | `/records/date?start=&end=` | ADMIN, ANALYST, VIEWER | Filter by date range     |

**Create Record Example:**

```bash
curl -u admin@zorvyn.com:admin123 -X POST http://localhost:8081/records \
  -H "Content-Type: application/json" \
  -d '{
    "amount": 5000.00,
    "type": "INCOME",
    "category": "Salary",
    "date": "2026-04-01",
    "notes": "April salary"
  }'
```

### Dashboard (`/dashboard`) - Admin & Analyst Only

| Method | Endpoint              | Description                  |
|--------|-----------------------|------------------------------|
| GET    | `/dashboard/summary`  | Get full dashboard summary   |

**Response includes:**
- Total income and total expenses
- Net balance (income - expenses)
- Category-wise totals
- 5 most recent transactions
- Monthly income/expense trends

## Role-Based Access Control

| Action                    | ADMIN | ANALYST | VIEWER |
|---------------------------|-------|---------|--------|
| Manage users              | ✅    | ❌      | ❌     |
| Create/Update/Delete records | ✅ | ❌      | ❌     |
| View records              | ✅    | ✅      | ✅     |
| Filter records            | ✅    | ✅      | ✅     |
| Dashboard summary         | ✅    | ✅      | ❌     |

## Validation

All inputs are validated with clear error messages:
- **User:** name, email, password are required; email must be valid format
- **Records:** amount must be positive, type and category are required, date is required

Invalid input returns a structured error response:

```json
{
  "timestamp": "2026-04-04T14:00:00",
  "status": 400,
  "error": "Validation Failed",
  "errors": {
    "email": "Please provide a valid email",
    "name": "Name is required"
  }
}
```

## Assumptions

- HTTP Basic Auth is used for simplicity (suitable for assessment purposes)
- Users are identified by email for authentication
- Password is hashed using BCrypt and never returned in API responses
- Financial records are not tied to the authenticated user in CRUD operations (admin manages all records)
- Soft delete is not implemented; standard delete is used
- All dates follow ISO-8601 format (YYYY-MM-DD)
