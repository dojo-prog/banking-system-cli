# Banking System CLI

A Java-based Command Line Interface (CLI) banking application built with **Java 25** and **Maven**. The project demonstrates object-oriented programming, domain modeling, business rule enforcement, exception handling, and automated testing through a simplified banking system.

## Features

- **Account Management**
  - Create bank accounts with automatically generated account numbers.
  - Support optional initial deposits.
  - View all registered accounts.

- **Banking Operations**
  - Deposit funds into an account.
  - Withdraw funds with insufficient balance protection.
  - Transfer funds between two accounts.
  - Validate transaction amounts to prevent invalid operations.

- **Transaction History**
  - Generate transaction records for banking operations.
  - Assign unique transaction IDs using UUID.
  - View transaction history for individual accounts.

- **Exception Handling**
  - Custom exceptions for account lookup failures.
  - Insufficient funds protection.
  - Validation of invalid transaction amounts.

## Architecture

The application follows a simple layered structure that separates user interaction, banking operations, and domain logic.

| Layer | Responsibility |
|---|---|
| UI | Displays the CLI menu, accepts user input, and presents results. |
| Service | Coordinates account management and banking operations. |
| Model | Represents banking entities and enforces account-level business rules. |
| Exception | Defines custom exceptions for banking operation failures. |
| Enum | Defines supported transaction types. |

### Project Structure

```text
src/
├── main/
│   └── java/
│       └── com/doj0/
│           ├── Main.java
│           ├── exception/
│           │   ├── AccountNotFoundException.java
│           │   └── InsufficientFundsException.java
│           ├── model/
│           │   ├── BankAccount.java
│           │   └── Transaction.java
│           ├── service/
│           │   └── Bank.java
│           ├── ui/
│           │   └── BankMenu.java
│           └── enums/
│               └── TransactionType.java
└── test/
    └── java/
        └── com/doj0/
            ├── model/
            │   └── BankAccountTest.java
            └── service/
                └── BankTest.java
```

## Application Flow

The application follows this general execution flow:

```text
          Main.java
              |
              v
          BankMenu
              |
              v
          Bank Service
              |
        +-----+------+
        |            |
        v            v
   BankAccount   Transaction
    (Model)       (Model)
        |
        v
   Business Rules
   - Deposit validation
   - Withdrawal validation
   - Balance protection
```

The `Main` class initializes the application and connects its dependencies. The menu handles user interaction, while the `Bank` service coordinates operations involving bank accounts.

## Technical Implementation

- **Object-Oriented Programming (OOP)** — Uses encapsulation and object composition to organize banking entities and responsibilities.
- **Rich Domain Model** — Keeps account-level business rules and balance modifications within the `BankAccount` model.
- **Layered Architecture** — Separates UI, service, and model responsibilities.
- **Collections Framework** — Uses `HashMap` for account lookup and `ArrayList` for transaction history.
- **BigDecimal** — Handles monetary values with decimal precision instead of floating-point arithmetic.
- **Enums** — Represents transaction types using predefined constants.
- **Custom Exceptions** — Handles domain-specific errors such as missing accounts and insufficient funds.
- **UUID** — Generates unique transaction identifiers.
- **JUnit** — Automates verification of application behavior.

## Testing

Tests are written using JUnit and organized according to the components being tested.

### Unit Tests — `BankAccountTest`

Tests individual account behaviors, including:

- Deposits correctly increase account balances.
- Withdrawals correctly decrease account balances.
- Withdrawals exceeding the available balance throw an exception.
- Invalid transaction amounts are rejected.

### Integration-Style Tests — `BankTest`

Tests collaboration between the `Bank` service and `BankAccount` models, including:

- Account creation and registration.
- Account lookup and missing-account handling.
- Transfers correctly update both account balances.
- Banking operations correctly coordinate domain behavior.

Run the test suite:

```bash
mvn test
```

## Prerequisites

- Java Development Kit (JDK) 25 or later
- Apache Maven 3.8+

The Maven compiler is configured to target Java 25.

## Getting Started

### 1. Clone the repository

```bash
git clone <repository-url>
cd banking-system-cli
```

### 2. Build the project

```bash
mvn clean install
```

### 3. Run the application

```bash
mvn exec:java -Dexec.mainClass="com.doj0.Main"
```

Alternatively, if the executable JAR has been configured and packaged:

```bash
java -jar target/banking-system-cli-1.0-SNAPSHOT.jar
```

## CLI Preview

```text
==============================================
             WELCOME TO DOJO BANK CLI
                 Pick an option below:
==============================================

1. Create Account
2. View All Accounts
3. Deposit
4. Withdraw
5. Transfer
6. View Transaction History
7. Exit

==============================================
Select options 1-7 to perform banking operations.
```

## Technologies

| Technology | Purpose |
|---|---|
| Java 25 | Core application development |
| Apache Maven | Dependency and build management |
| JUnit | Automated testing |
| BigDecimal | Monetary calculations |
| UUID | Transaction ID generation |
| Java Collections | In-memory account and transaction management |

## Project Scope and Limitations

This project is designed as a foundational Core Java application.

- Account and transaction data are stored in memory.
- Data is not persisted after the application terminates.
- Banking operations are simulated and do not connect to real financial institutions.
- Authentication, authorization, and production-grade transaction processing are outside the current scope.

## Learning Objectives

This project was developed to strengthen practical understanding of:

- Java classes, objects, constructors, and encapsulation.
- Object composition and responsibility separation.
- Collections and data management.
- BigDecimal and precise monetary calculations.
- Custom exception design and exception propagation.
- Layered application architecture.
- Unit testing and integration testing.
- Maven project organization and build lifecycle.

---

*A Core Java portfolio project demonstrating object-oriented design, business rule enforcement, layered architecture, and automated testing through a command-line banking application.*
