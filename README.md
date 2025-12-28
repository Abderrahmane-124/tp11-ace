# 🏦 Bank Management API

> A modern RESTful API for managing customers and bank accounts, powered by Spring Boot and Spring Data REST.

![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.7-brightgreen)
![Java](https://img.shields.io/badge/Java-17-orange)
![License](https://img.shields.io/badge/License-MIT-blue)

---

## ✨ Features

- 🔄 **Auto-generated REST endpoints** via Spring Data REST
- 📊 **HATEOAS-compliant** hypermedia responses
- 🔍 **Custom projections** for flexible data views
- 💾 **H2 in-memory database** with web console
- ⚡ **Hot reload** with Spring DevTools

---

## 🛠️ Tech Stack

| Technology | Purpose |
|------------|---------|
| Java 17 | Runtime |
| Spring Boot 3.x | Application framework |
| Spring Data JPA | Database abstraction |
| Spring Data REST | Auto REST endpoints |
| H2 Database | In-memory storage |
| Lombok | Boilerplate reduction |

---

## 🚀 Getting Started

### Prerequisites

- ☕ JDK 17+
- 📦 Maven 3.x

### Installation & Run

```bash
# Clone the repository
git clone <repository-url>

# Navigate to project directory
cd bank-management-api

# Run the application
./mvnw spring-boot:run
```

🌐 **API Base URL**: `http://localhost:9090/v1`

---

## 💾 Database Console

Access the H2 web console for direct database interaction:

| Setting | Value |
|---------|-------|
| URL | http://localhost:9090/h2-console |
| JDBC URL | `jdbc:h2:mem:financedb` |
| Username | `sa` |
| Password | *(empty)* |

---

## 📡 API Endpoints

### 👤 Customers

```http
GET /v1/customers              # List all customers
GET /v1/customers/{id}         # Get customer by ID
GET /v1/customers/{id}/bankAccounts  # Get customer's accounts
POST /v1/customers             # Create new customer
PUT /v1/customers/{id}         # Update customer
DELETE /v1/customers/{id}      # Delete customer
```

### 💳 Bank Accounts

```http
GET /v1/bankAccounts           # List all accounts
GET /v1/bankAccounts/{id}      # Get account by ID
GET /v1/bankAccounts/search/byCategory?cat=SAVINGS  # Filter by category
POST /v1/bankAccounts          # Create new account
PUT /v1/bankAccounts/{id}      # Update account
DELETE /v1/bankAccounts/{id}   # Delete account
```

**Account Categories**: `SAVINGS` | `CHECKING`

---

## 🔍 Projections

Optimize API responses with custom projections:

| Projection | Endpoint | Returns |
|------------|----------|---------|
| `balanceOnly` | `/bankAccounts/{id}?projection=balanceOnly` | Balance only |
| `compactView` | `/bankAccounts/{id}?projection=compactView` | Balance + Category |
| `customerSummary` | `/customers/{id}?projection=customerSummary` | Name + Email |

---

## 📁 Project Structure

```
src/main/java/ma/emsi/bankmanagement/
│
├── 🚀 BankManagementApplication.java   # Entry point
│
├── 📦 domain/
│   ├── Customer.java                   # Customer entity
│   ├── BankAccount.java                # Account entity
│   └── AccountCategory.java            # SAVINGS/CHECKING enum
│
├── 🔍 projection/
│   ├── CustomerInfoProjection.java     # Customer summary
│   ├── BalanceProjection.java          # Balance only
│   └── AccountSummaryProjection.java   # Compact view
│
└── 🗄️ repository/
    ├── CustomerRepository.java         # Customer CRUD
    └── BankAccountRepository.java      # Account CRUD
```

---

## 📝 Example Requests

### Create a Customer
```bash
curl -X POST http://localhost:9090/v1/customers \
  -H "Content-Type: application/json" \
  -d '{"fullName": "John Doe", "emailAddress": "john@email.com"}'
```

### Create a Bank Account
```bash
curl -X POST http://localhost:9090/v1/bankAccounts \
  -H "Content-Type: application/json" \
  -d '{
    "currentBalance": 5000.00,
    "category": "CHECKING",
    "owner": "http://localhost:9090/v1/customers/1"
  }'
```

