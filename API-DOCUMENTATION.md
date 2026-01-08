# Backend Quality - Banking API Documentation

## Overview

The Backend Quality application is a REST API built with Spring Boot 3.0.1 that manages banking accounts, currencies, account types, and bank accounts.

## Architecture

The application follows a layered architecture pattern:

```
Controller → Service → Repository → Database
     ↓
    DTO
```

### Components

- **Model Layer**: JPA entities representing database tables
- **DTO Layer**: Data Transfer Objects for request/response handling
- **Service Layer**: Business logic implementation
- **Repository Layer**: Data access using Spring Data JPA
- **Controller Layer**: REST endpoints with OpenAPI documentation

## Entity Relationships

```
Account (1) ──→ (N) BankAccount
                  ├─→ AccountType
                  └─→ Currency
```

### Account
- **ID**: idAccount (Primary Key)
- **Document**: documentNumber (8 chars, unique)
- **Names**: firstName, lastName, secondLastName
- **Contact**: email (unique)
- **Relationship**: One-to-Many with BankAccounts

### Currency
- **ID**: idCurrency (Primary Key)
- **Code**: 3-character code (e.g., "PEN", "USD") - Unique
- **Name**: Full currency name (e.g., "Peruvian Soles")
- **Symbol**: Currency symbol (e.g., "S/.", "$")

### AccountType
- **ID**: idAccountType (Primary Key)
- **Name**: Account type name (e.g., "Savings", "Current") - Unique
- **Description**: Purpose of the account type

### BankAccount
- **ID**: idBankAccount (Primary Key)
- **Account Number**: Auto-generated (20 chars, UUID-based) - Unique
- **Balance**: Current account balance (BigDecimal)
- **Account**: Foreign Key to Account
- **AccountType**: Foreign Key to AccountType
- **Currency**: Foreign Key to Currency
- **CreatedAt**: Timestamp of creation (auto-set)

## Initial Data Setup

Since the application does not automatically load initial data on startup, you need to manually create the necessary records through the API or database.

### Recommended Setup Order

1. **Create Currencies** - Essential for bank accounts
2. **Create Account Types** - Essential for bank accounts
3. **Create Accounts** - Customer records
4. **Create Bank Accounts** - Link accounts to currencies and types

### Example Data

Below are examples of typical data you might want to create:

#### Currencies Examples
```json
// Peruvian Soles
{
  "code": "PEN",
  "name": "Peruvian Soles",
  "symbol": "S/."
}

// US Dollar
{
  "code": "USD",
  "name": "United States Dollar",
  "symbol": "$"
}

// Euro
{
  "code": "EUR",
  "name": "Euro",
  "symbol": "€"
}
```

#### Account Types Examples
```json
// Savings Account
{
  "name": "Savings",
  "description": "Standard savings account for personal use"
}

// Current Account
{
  "name": "Current",
  "description": "Current account for daily transactions"
}

// CTS (Compensación por Tiempo de Servicio)
{
  "name": "CTS",
  "description": "Severance compensation account in Peru"
}
```

---

## API Endpoints

### Account Management

#### Create Account
```http
POST /accounts HTTP/1.1
Content-Type: application/json

{
  "documentNumber": "12345678",
  "firstName": "Juan",
  "lastName": "García",
  "secondLastName": "López",
  "email": "juan.garcia@example.com"
}
```

**Response (201 Created)**:
```json
{
  "idAccount": 1,
  "documentNumber": "12345678",
  "firstName": "Juan",
  "lastName": "García",
  "secondLastName": "López",
  "email": "juan.garcia@example.com",
  "bankAccounts": []
}
```

#### Get Account by ID
```http
GET /accounts/1
```

**Response (200 OK)**:
```json
{
  "idAccount": 1,
  "documentNumber": "12345678",
  "firstName": "Juan",
  "lastName": "García",
  "secondLastName": "López",
  "email": "juan.garcia@example.com",
  "bankAccounts": [
    {
      "idBankAccount": 1,
      "accountNumber": "12345678901234567890",
      "balance": 1000.00,
      "createdAt": "2024-01-15T10:30:00",
      "accountType": {
        "idAccountType": 1,
        "name": "Savings",
        "description": "Standard savings account"
      },
      "currency": {
        "idCurrency": 1,
        "code": "PEN",
        "name": "Peruvian Soles",
        "symbol": "S/."
      }
    }
  ]
}
```

#### Get All Accounts
```http
GET /accounts
```

#### Update Account
```http
PUT /accounts/1 HTTP/1.1
Content-Type: application/json

{
  "documentNumber": "12345678",
  "firstName": "Juan Carlos",
  "lastName": "García",
  "secondLastName": "López",
  "email": "juan.garcia@example.com"
}
```

#### Delete Account
```http
DELETE /accounts/1
```

---

### Currency Management

#### Create Currency
```http
POST /currencies HTTP/1.1
Content-Type: application/json

{
  "code": "CHF",
  "name": "Swiss Franc",
  "symbol": "CHF"
}
```

#### Get Currency by ID
```http
GET /currencies/1
```

#### Get All Currencies
```http
GET /currencies
```

#### Update Currency
```http
PUT /currencies/1 HTTP/1.1
Content-Type: application/json

{
  "code": "CHF",
  "name": "Swiss Franc",
  "symbol": "CHF"
}
```

#### Delete Currency
```http
DELETE /currencies/1
```

---

### AccountType Management

#### Create AccountType
```http
POST /account-types HTTP/1.1
Content-Type: application/json

{
  "name": "Business",
  "description": "Account for business purposes"
}
```

#### Get AccountType by ID
```http
GET /account-types/1
```

#### Get All AccountTypes
```http
GET /account-types
```

#### Update AccountType
```http
PUT /account-types/1 HTTP/1.1
Content-Type: application/json

{
  "name": "Business",
  "description": "Account for business purposes"
}
```

#### Delete AccountType
```http
DELETE /account-types/1
```

---

### BankAccount Management

#### Create BankAccount
```http
POST /bank-accounts HTTP/1.1
Content-Type: application/json

{
  "account": {
    "idAccount": 1
  },
  "accountType": {
    "idAccountType": 1
  },
  "currency": {
    "idCurrency": 1
  },
  "balance": 1000.00
}
```

**Note**: The `accountNumber` is automatically generated (UUID-based, 20 characters) and is returned in the response.

**Response (201 Created)**:
```json
{
  "idBankAccount": 1,
  "accountNumber": "a1b2c3d4e5f6g7h8i9j0",
  "balance": 1000.00,
  "createdAt": "2024-01-15T10:30:00",
  "accountType": {
    "idAccountType": 1,
    "name": "Savings",
    "description": "Standard savings account"
  },
  "currency": {
    "idCurrency": 1,
    "code": "PEN",
    "name": "Peruvian Soles",
    "symbol": "S/."
  }
}
```

#### Get BankAccount by ID
```http
GET /bank-accounts/1
```

#### Get All BankAccounts
```http
GET /bank-accounts
```

#### Get BankAccounts by Account ID
```http
GET /bank-accounts/account/1
```

**Response (200 OK)**: List of all bank accounts for Account ID 1

#### Update BankAccount
```http
PUT /bank-accounts/1 HTTP/1.1
Content-Type: application/json

{
  "account": {
    "idAccount": 1
  },
  "accountType": {
    "idAccountType": 1
  },
  "currency": {
    "idCurrency": 1
  },
  "balance": 1500.00
}
```

#### Delete BankAccount
```http
DELETE /bank-accounts/1
```

---

## Data Initialization

The application automatically initializes the following data on startup:

### Currencies
- PEN (Peruvian Soles) - S/.
- USD (United States Dollar) - $
- EUR (Euro) - €
- GBP (British Pound) - £
- JPY (Japanese Yen) - ¥

### Account Types
- Savings: Standard savings account for storing funds
- Current: Checking account for daily transactions
- CTS: Severance compensation fund account
- Investment: Account designed for investment purposes
- Credit: Credit account for borrowing

---

## Validation Rules

### Account
- Document Number: Required, exactly 8 characters
- First Name: Required, 3-100 characters
- Last Name: Required, 3-100 characters
- Second Last Name: Required, 3-100 characters
- Email: Required, valid email format, max 255 characters

### Currency
- Code: Required, exactly 3 characters, unique
- Name: Required, 3-100 characters, unique
- Symbol: Required, 1-5 characters

### AccountType
- Name: Required, 3-100 characters, unique
- Description: Required, 5-255 characters

### BankAccount
- Balance: Required, decimal value
- Account: Required foreign key
- AccountType: Required foreign key
- Currency: Required foreign key

---

## Error Handling

All errors are returned with appropriate HTTP status codes and detailed error messages:

- **400 Bad Request**: Validation error or invalid input
- **404 Not Found**: Resource not found
- **409 Conflict**: Duplicate field (e.g., document number, email, code)
- **500 Internal Server Error**: Unexpected server error

Example error response:
```json
{
  "timestamp": "2024-01-15T10:30:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Validation failed",
  "details": {
    "documentNumber": "Document number must be exactly 8 characters",
    "email": "Email must be valid"
  }
}
```

---

## Swagger/OpenAPI Documentation

Access the interactive API documentation:
- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **OpenAPI JSON**: http://localhost:8080/v3/api-docs
- **OpenAPI YAML**: http://localhost:8080/v3/api-docs.yaml

---

## Using Postman to Create Initial Data

### Step 1: Create Currencies

Create a new POST request:
- **URL**: `http://localhost:8080/currencies`
- **Body (JSON)**:
```json
{
  "code": "PEN",
  "name": "Peruvian Soles",
  "symbol": "S/."
}
```

Repeat for USD and EUR:
```json
{
  "code": "USD",
  "name": "United States Dollar",
  "symbol": "$"
}
```

```json
{
  "code": "EUR",
  "name": "Euro",
  "symbol": "€"
}
```

### Step 2: Create Account Types

Create a new POST request:
- **URL**: `http://localhost:8080/account-types`
- **Body (JSON)**:
```json
{
  "name": "Savings",
  "description": "Standard savings account for personal use"
}
```

Repeat for Current and CTS:
```json
{
  "name": "Current",
  "description": "Current account for daily transactions"
}
```

```json
{
  "name": "CTS",
  "description": "Severance compensation account in Peru"
}
```

### Step 3: Create Accounts

Create a new POST request:
- **URL**: `http://localhost:8080/accounts`
- **Body (JSON)**:
```json
{
  "documentNumber": "12345678",
  "firstName": "Juan",
  "lastName": "García",
  "secondLastName": "López",
  "email": "juan.garcia@example.com"
}
```

Note the returned `idAccount` (e.g., 1)

### Step 4: Create Bank Accounts

Create a new POST request:
- **URL**: `http://localhost:8080/bank-accounts`
- **Body (JSON)**:
```json
{
  "account": {
    "idAccount": 1
  },
  "accountType": {
    "idAccountType": 1
  },
  "currency": {
    "idCurrency": 1
  },
  "balance": 1000.00
}
```

The account number will be auto-generated. Response will include:
```json
{
  "idBankAccount": 1,
  "accountNumber": "a1b2c3d4e5f6g7h8i9j0",
  "balance": 1000.00,
  "createdAt": "2024-01-15T10:30:00",
  "accountType": {
    "idAccountType": 1,
    "name": "Savings",
    "description": "Standard savings account for personal use"
  },
  "currency": {
    "idCurrency": 1,
    "code": "PEN",
    "name": "Peruvian Soles",
    "symbol": "S/."
  }
}
```

### Verify Data

To verify the created data, use GET requests:
- **Get all accounts**: `GET http://localhost:8080/accounts`
- **Get all currencies**: `GET http://localhost:8080/currencies`
- **Get all account types**: `GET http://localhost:8080/account-types`
- **Get all bank accounts**: `GET http://localhost:8080/bank-accounts`
- **Get bank accounts by account**: `GET http://localhost:8080/bank-accounts/account/1`

---

## Database

### Connection Details
- **Database**: PostgreSQL
- **Host**: localhost
- **Database Name**: quality
- **User**: postgres
- **Password**: Quality

### Tables
- `account`: Stores account holder information
- `currency`: Stores available currencies
- `account_type`: Stores account types
- `bank_account`: Stores bank accounts with balances

### Direct Database Insert (Alternative)

If you prefer to insert data directly using SQL:

```sql
-- Insert Currencies
INSERT INTO currency (code, name, symbol) VALUES ('PEN', 'Peruvian Soles', 'S/.');
INSERT INTO currency (code, name, symbol) VALUES ('USD', 'United States Dollar', '$');
INSERT INTO currency (code, name, symbol) VALUES ('EUR', 'Euro', '€');

-- Insert Account Types
INSERT INTO account_type (name, description) VALUES ('Savings', 'Standard savings account for personal use');
INSERT INTO account_type (name, description) VALUES ('Current', 'Current account for daily transactions');
INSERT INTO account_type (name, description) VALUES ('CTS', 'Severance compensation account in Peru');

-- Insert Account
INSERT INTO account (document_number, first_name, last_name, second_last_name, email) 
VALUES ('12345678', 'Juan', 'García', 'López', 'juan.garcia@example.com');

-- Insert Bank Account (account_number should be auto-generated or use UUID)
INSERT INTO bank_account (account_number, balance, account_id, account_type_id, currency_id, created_at) 
VALUES ('a1b2c3d4e5f6g7h8i9j0', 1000.00, 1, 1, 1, NOW());
```

---

## Building and Running

### Build
```bash
./mvnw clean package
```

### Run
```bash
./mvnw spring-boot:run
```

The application will start on `http://localhost:8080`

---

## SOLID Principles Applied

1. **Single Responsibility**: Each class has a single, well-defined purpose
2. **Open/Closed**: Services are open for extension, closed for modification
3. **Liskov Substitution**: Interfaces can be substituted with their implementations
4. **Interface Segregation**: Clients depend on focused, specific interfaces
5. **Dependency Inversion**: High-level modules depend on abstractions, not concrete implementations

---

## Technology Stack

- **Framework**: Spring Boot 3.0.1
- **ORM**: Hibernate/JPA
- **Database**: PostgreSQL
- **API Documentation**: SpringDoc OpenAPI 3.0
- **Object Mapping**: ModelMapper
- **Validation**: Jakarta Bean Validation
- **Build Tool**: Maven
- **Language**: Java 17+

---

## Contributing

When adding new features:
1. Follow the existing architecture pattern
2. Add proper validation annotations
3. Include OpenAPI documentation
4. Write unit tests
5. Handle exceptions appropriately

---

## License

Proprietary - All rights reserved
