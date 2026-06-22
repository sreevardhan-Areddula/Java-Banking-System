# Java Banking System

A console-based Banking Management System developed using **Core Java, JDBC, and MySQL**. This project demonstrates Object-Oriented Programming (OOP), JDBC database connectivity, DAO design pattern, exception handling, and transaction management.

## Features

* Create a new bank account
* Deposit money
* Withdraw money with PIN validation
* Transfer money between accounts
* Check account balance
* View transaction history
* Close an account
* List all accounts
* Custom exception handling

## Technologies Used

* Java
* JDBC
* MySQL
* OOP Concepts
* DAO Design Pattern
* Exception Handling
* Git & GitHub

## Project Structure

```text
src
└── com.bank
    ├── model
    │   ├── Account.java
    │   └── Transaction.java
    │
    ├── dao
    │   ├── AccountDAO.java
    │   ├── AccountDAOImpl.java
    │   ├── TransactionDAO.java
    │   └── TransactionDAOImpl.java
    │
    ├── service
    │   └── BankService.java
    │
    ├── exception
    │   ├── AccountNotFoundException.java
    │   ├── InsufficientFundsException.java
    │   └── InvalidAmountException.java
    │
    ├── util
    │   └── DBConnection.java
    │
    └── main
        └── BankingApp.java
```

## Database Schema

### Accounts Table

```sql
CREATE TABLE accounts (
    account_number INT PRIMARY KEY AUTO_INCREMENT,
    account_holder VARCHAR(100) NOT NULL,
    account_type VARCHAR(20) NOT NULL,
    balance DOUBLE NOT NULL,
    pin VARCHAR(10) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

### Transactions Table

```sql
CREATE TABLE transactions (
    transaction_id INT PRIMARY KEY AUTO_INCREMENT,
    account_number INT NOT NULL,
    type VARCHAR(20) NOT NULL,
    amount DOUBLE NOT NULL,
    balance_after DOUBLE NOT NULL,
    txn_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (account_number)
        REFERENCES accounts(account_number)
);
```

## How to Run

1. Clone the repository

```bash
git clone https://github.com/sreevardhan-Areddula/Java-Banking-System.git
```

2. Create the MySQL database and tables.

3. Update database credentials in `DBConnection.java`.

4. Add MySQL Connector JAR to the project.

5. Run `BankingApp.java`.

## Sample Operations

* Open Account
* Deposit Funds
* Withdraw Funds
* Transfer Funds
* Check Balance
* View Statement
* Close Account

## Learning Outcomes

This project helped me gain hands-on experience with:

* Core Java
* JDBC
* MySQL Integration
* DAO Pattern
* Exception Handling
* Layered Architecture
* Git & GitHub

## Author

**Sreevardhan Areddula**

Programmer Analyst Trainee | Java Backend Developer Aspirant
