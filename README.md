# Banking Management System

A console-based Banking Management System developed using "Java, JDBC, and MySQL". This project simulates real-world banking operations by providing separate "User" and "Admin" modules with secure account management and transaction handling.

---
## Features

### User Module

* Create New Account
* Secure User Login
* Check Account Balance
* Deposit Money
* Withdraw Money
* Transfer Money to Another Account
* View Transaction History
* Change Password
* Logout

---

###  Admin Module

* Admin Login
* View All Accounts
* Search Account by Account Number
* Freeze Account
* Activate Frozen Account
* Delete Account (Soft Delete)
* View Total Bank Balance
* View All Transactions
* Logout

---

##  Account Status Management

This project supports three account states:

### ACTIVE

* All operations are allowed.

### FROZEN

* Check Balance ✅
* View Transaction History ✅
* Deposit ❌
* Withdraw ❌
* Transfer ❌

### DELETED

* User Login ❌
* All operations blocked ❌

> Deleted accounts are not physically removed from the database. The account status is updated to `DELETED` (Soft Delete).

---

##  Transaction Management

Every financial operation is recorded in the transaction table:

* Deposit
* Withdrawal
* Transfer Out
* Transfer In

Admin can view transactions history of all users.

---

##  Technologies Used

* Java
* JDBC
* MySQL
* Object Oriented Programming (OOP)
* DAO (Data Access Object) Pattern
* Git & GitHub

---

##  Database Tables

### Accounts Table

| Column         | Description               |
| -------------- | ------------------------- |
| account_no     | Unique Account Number     |
| full_name      | Account Holder Name       |
| email          | Email Address             |
| mobile         | Mobile Number             |
| password       | Account Password          |
| balance        | Current Balance           |
| account_status | ACTIVE / FROZEN / DELETED |

---

### Transactions Table

| Column      | Description                   |
| ----------- | ----------------------------- |
| txn_id      | Transaction ID                |
| account_no  | Account Number                |
| txn_type    | Deposit / Withdraw / Transfer |
| amount      | Transaction Amount            |
| description | Transaction Details           |
| txn_date    | Transaction Date & Time       |

---

##  Project Structure

```text
Banking-System
│
├── dao
│   ├── AccountDAO.java
│   ├── AdminDAO.java
│   └── TransactionDAO.java
│
├── model
│   ├── Account.java
│   └── Transaction.java
│
├── service
│   └── BankService.java
│
├── util
│   └── DBConnection.java
│
└── main
    └── Main.java
```

---

##  Database Configuration

Update your MySQL credentials in:

```java
DBConnection.java
```

Replace:

```java
private static final String USERNAME = "your_username";
private static final String PASSWORD = "your_password";
```

with your own MySQL credentials.

also create a MySQL database named:

```sql
Banking_system
```

before running the project.

---

##  How to Run

1. Clone the repository

```bash
git clone <repository-url>
```

2. Open the project in VS Code or any Java IDE.

3. Configure MySQL credentials in `DBConnection.java`.

4. Create required database tables.

5. Run:

```bash
Main.java
```

---

##  Key Concepts Implemented

* JDBC Connectivity
* CRUD Operations
* Authentication & Authorization
* Transaction Management
* Soft Delete
* Account Freeze / Activate Logic
* Exception Handling
* DAO Design Pattern
* Object-Oriented Programming

