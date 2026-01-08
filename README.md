# Backend Quality - Banking API

A REST API built with Spring Boot 3.0.1 for managing banking accounts with complete CRUD operations, proper validation, and OpenAPI documentation.

## Quick Start

### Prerequisites
- Java 17 or higher
- PostgreSQL 13 or higher
- Maven 3.8 or higher
- Postman (optional, for testing)

### Database Setup

1. **Create PostgreSQL Database**:
```sql
CREATE DATABASE quality;
```

2. **Connection Details**:
- Host: `localhost`
- Port: `5432`
- Database: `quality`
- User: `postgres`
- Password: `Quality`

The application will automatically create the tables on first run.

### Running the Application

1. **Navigate to project directory**:
```bash
cd backend-quality
```

2. **Build the project**:
```bash
./mvnw clean package
```

3. **Run the application**:
```bash
./mvnw spring-boot:run
```

Or run the JAR directly:
```bash
java -jar target/backend-quality-0.0.1-SNAPSHOT.jar
```

The application will start on `http://localhost:8080`

## API Documentation

### Interactive Documentation
Once the application is running, visit:
- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **OpenAPI JSON**: http://localhost:8080/v3/api-docs
- **OpenAPI YAML**: http://localhost:8080/v3/api-docs.yaml

### Full Documentation
See [API-DOCUMENTATION.md](API-DOCUMENTATION.md) for complete endpoint references and examples.

## Data Setup

**Important**: Initial data is NOT automatically loaded. You must create data manually.

### Option 1: Using Postman (Recommended for beginners)

1. **Import Collection**:
   - Open Postman
   - Go to File → Import
   - Select `postman-collection.json`

2. **Create Data in Order**:
   - Create Currencies (PEN, USD, EUR)
   - Create Account Types (Savings, Current, CTS)
   - Create Accounts (customer records)
   - Create Bank Accounts (link accounts to types/currencies)

### Option 2: Using cURL

**Create Currency (PEN)**:
```bash
curl -X POST http://localhost:8080/currencies \
  -H "Content-Type: application/json" \
  -d '{
    "code": "PEN",
    "name": "Peruvian Soles",
    "symbol": "S/."
  }'
```

**Create Account Type (Savings)**:
```bash
curl -X POST http://localhost:8080/account-types \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Savings",
    "description": "Standard savings account for personal use"
  }'
```

**Create Account**:
```bash
curl -X POST http://localhost:8080/accounts \
  -H "Content-Type: application/json" \
  -d '{
    "documentNumber": "12345678",
    "firstName": "Juan",
    "lastName": "García",
    "secondLastName": "López",
    "email": "juan.garcia@example.com"
  }'
```

**Create Bank Account**:
```bash
curl -X POST http://localhost:8080/bank-accounts \
  -H "Content-Type: application/json" \
  -d '{
    "account": {"idAccount": 1},
    "accountType": {"idAccountType": 1},
    "currency": {"idCurrency": 1},
    "balance": 1000.00
  }'
```

### Option 3: Direct Database Insert

Connect to PostgreSQL and execute:
```sql
-- Insert Currencies
INSERT INTO currency (code, name, symbol) VALUES ('PEN', 'Peruvian Soles', 'S/.');
INSERT INTO currency (code, name, symbol) VALUES ('USD', 'United States Dollar', '$');
INSERT INTO currency (code, name, symbol) VALUES ('EUR', 'Euro', '€');

-- Insert Account Types
INSERT INTO account_type (name, description) 
VALUES ('Savings', 'Standard savings account for personal use');
INSERT INTO account_type (name, description) 
VALUES ('Current', 'Current account for daily transactions');
INSERT INTO account_type (name, description) 
VALUES ('CTS', 'Severance compensation account in Peru');

-- Insert Account
INSERT INTO account (document_number, first_name, last_name, second_last_name, email) 
VALUES ('12345678', 'Juan', 'García', 'López', 'juan.garcia@example.com');

-- Insert Bank Account
INSERT INTO bank_account (account_number, balance, account_id, account_type_id, currency_id, created_at) 
VALUES ('a1b2c3d4e5f6g7h8i9j0', 1000.00, 1, 1, 1, NOW());
```

## API Endpoints

### Currencies
- `POST /currencies` - Create currency
- `GET /currencies` - List all currencies
- `GET /currencies/{id}` - Get currency by ID
- `PUT /currencies/{id}` - Update currency
- `DELETE /currencies/{id}` - Delete currency

### Account Types
- `POST /account-types` - Create account type
- `GET /account-types` - List all account types
- `GET /account-types/{id}` - Get account type by ID
- `PUT /account-types/{id}` - Update account type
- `DELETE /account-types/{id}` - Delete account type

### Accounts
- `POST /accounts` - Create account
- `GET /accounts` - List all accounts
- `GET /accounts/{id}` - Get account by ID
- `PUT /accounts/{id}` - Update account
- `DELETE /accounts/{id}` - Delete account

### Bank Accounts
- `POST /bank-accounts` - Create bank account
- `GET /bank-accounts` - List all bank accounts
- `GET /bank-accounts/{id}` - Get bank account by ID
- `GET /bank-accounts/account/{idAccount}` - Get bank accounts by account ID
- `PUT /bank-accounts/{id}` - Update bank account
- `DELETE /bank-accounts/{id}` - Delete bank account

## Project Structure

```
backend-quality/
├── src/
│   ├── main/
│   │   ├── java/com/quality/
│   │   │   ├── controller/         # REST endpoints
│   │   │   ├── dto/                # Data Transfer Objects
│   │   │   ├── model/              # JPA Entities
│   │   │   ├── repository/         # Data access layer
│   │   │   ├── service/            # Business logic
│   │   │   ├── config/             # Application configuration
│   │   │   ├── exception/          # Custom exceptions
│   │   │   ├── filter/             # HTTP filters
│   │   │   ├── validation/         # Validation utilities
│   │   │   └── BackendQualityApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/com/quality/
│           └── BackendQualityApplicationTests.java
├── pom.xml                         # Maven configuration
├── postman-collection.json        # Postman import file
├── API-DOCUMENTATION.md           # API reference
├── IMPLEMENTATION-SUMMARY.md      # Implementation details
└── README.md                      # This file
```

## Testing

### Run Unit Tests
```bash
./mvnw test
```

### Verify Compilation
```bash
./mvnw clean compile
```

### Check for Errors
```bash
./mvnw clean compile -DskipTests
```

## Technology Stack

| Technology | Version | Purpose |
|-----------|---------|---------|
| Spring Boot | 3.0.1 | Framework |
| Java | 17+ | Language |
| PostgreSQL | 13+ | Database |
| Hibernate | 6.1.6 | ORM |
| SpringDoc OpenAPI | 1.6.x | API Documentation |
| ModelMapper | 3.x | Object Mapping |
| Jakarta Validation | 3.0+ | Input Validation |
| Lombok | Latest | Boilerplate reduction |
| Maven | 3.8+ | Build Tool |

## Features

✅ Full CRUD operations for all entities
✅ Automatic account number generation (UUID-based)
✅ Duplicate field validation
✅ OpenAPI/Swagger documentation
✅ Input validation with detailed error messages
✅ Error handling with custom exceptions
✅ Layered architecture (Controller → Service → Repository)
✅ SOLID principles compliance
✅ PostgreSQL integration with automatic schema creation
✅ ModelMapper for DTO conversion

## Common Issues & Solutions

### Database Connection Failed
- Verify PostgreSQL is running
- Check connection details in `application.properties`
- Ensure database `quality` exists

### Port Already in Use
- Change port in `application.properties`: `server.port=8081`

### Compilation Errors
- Ensure Java 17+ is installed
- Run `./mvnw clean` to clear cache
- Check that all dependencies are downloaded

### Build Fails
- Delete `target` directory: `rm -rf target`
- Run clean build: `./mvnw clean package`

## Configuration

### Database Settings
Edit `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/quality
spring.datasource.username=postgres
spring.datasource.password=Quality
spring.jpa.hibernate.ddl-auto=update
```

### Server Port
```properties
server.port=8080
```

### API Docs Path
```properties
springdoc.api-docs.path=/v3/api-docs
springdoc.swagger-ui.path=/swagger-ui.html
```

## Support & Documentation

- **API Documentation**: See [API-DOCUMENTATION.md](API-DOCUMENTATION.md)
- **Implementation Details**: See [IMPLEMENTATION-SUMMARY.md](IMPLEMENTATION-SUMMARY.md)
- **Postman Collection**: Import `postman-collection.json` in Postman
- **Swagger UI**: http://localhost:8080/swagger-ui.html (when running)

## License

Proprietary - All rights reserved

## Version

- **Current Version**: 0.0.1-SNAPSHOT
- **Last Updated**: January 7, 2026
- **Status**: Ready for Testing

---

**Ready to start?** Follow the Quick Start section above or see [API-DOCUMENTATION.md](API-DOCUMENTATION.md) for detailed examples.
