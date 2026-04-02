# Finance Data Processing and Access Control Backend

A backend system for a finance dashboard built with Spring Boot 4, featuring JWT authentication, role-based access control, and financial record management.

## Tech Stack

- Java 21
- Spring Boot 4.0.5
- Spring Security + JWT
- Spring Data JPA + Hibernate
- PostgreSQL (Docker)
- Swagger / OpenAPI 3
- Maven

## How to Run
## How to Run

1. Make sure Docker Desktop is running

2. Clone the repository:
```bash
   git clone <your-repo-url>
```

3. Navigate to project folder:
```bash
   cd backend
```

4. Start PostgreSQL:
```bash
   docker compose up -d
```

5. Run the application:
```bash
   ./mvnw spring-boot:run -Dspring-boot.run.jvmArguments="-Duser.timezone=UTC"
```

6. Open Swagger UI in your browser:
```
   http://localhost:8080/swagger-ui.html
```
### Prerequisites
- Java 21
- Docker Desktop
- Maven

### Steps

1. Clone the repository
2. Start PostgreSQL using Docker:
```bash
   docker compose up -d
```
3. Run the application:
```bash
   ./mvnw spring-boot:run
```
4. Access Swagger UI:
```
   http://localhost:8080/swagger-ui.html
```

## API Overview

### Authentication (Public)
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /api/auth/register | Register a new user |
| POST | /api/auth/login | Login and get JWT token |

### Financial Records
| Method | Endpoint | Access |
|--------|----------|--------|
| GET | /api/records | All roles |
| POST | /api/records | Admin, Analyst |
| PUT | /api/records/{id} | Admin, Analyst |
| DELETE | /api/records/{id} | Admin only |
| GET | /api/records/filter/type/{type} | All roles |
| GET | /api/records/filter/category/{category} | All roles |

### Dashboard
| Method | Endpoint | Access |
|--------|----------|--------|
| GET | /api/dashboard/summary | All roles |

### User Management
| Method | Endpoint | Access |
|--------|----------|--------|
| GET | /api/users | Admin only |
| GET | /api/users/{id} | Admin only |
| PUT | /api/users/{id}/role | Admin only |
| PUT | /api/users/{id}/toggle-status | Admin only |
| DELETE | /api/users/{id} | Admin only |

## Roles and Permissions

| Role | View Records | Create/Update Records | Delete Records | Manage Users |
|------|-------------|----------------------|----------------|--------------|
| VIEWER | ✅ | ❌ | ❌ | ❌ |
| ANALYST | ✅ | ✅ | ❌ | ❌ |
| ADMIN | ✅ | ✅ | ✅ | ✅ |

## How to Use the APIs

1. Register a user via `POST /api/auth/register`
2. Login via `POST /api/auth/login` to get a JWT token
3. Click **Authorize** button in Swagger UI
4. Enter: `Bearer <your_token>`
5. Now you can access protected endpoints

## Project Structure
```
src/main/java/com/finance/backend/
├── controller/       # REST endpoints
├── service/          # Business logic
├── repository/       # Database queries
├── model/            # JPA entities
├── dto/              # Request/Response objects
├── security/         # JWT + Spring Security
└── exception/        # Error handling
```

## Assumptions Made

- Default role is VIEWER if not specified during registration
- Soft delete is not implemented; records are permanently deleted
- JWT tokens expire after 24 hours
- All monetary amounts use BigDecimal for precision

## Database Schema

- **users** — stores user credentials, roles, and active status
- **financial_records** — stores transactions with amount, type, category, date, and notes

## Author

Built as a backend assessment project demonstrating API design, access control, and data modeling skills.