# Banking and Financial Management System

A console-based Banking and Financial Management System developed using **Java, JDBC and MySQL**.

The project demonstrates object-oriented programming, database connectivity, file handling, Java Collections Framework, Streams, Lambda Expressions, Generics and Multithreading.

The application provides customer management, bank account operations, money transfers, transaction management, fixed deposits, loans, repayments, reports and administrative functionality.

---

## Project Overview

The Banking and Financial Management System is designed to simulate basic banking operations through a menu-driven console application.

It uses Java for application logic and MySQL for persistent data storage. JDBC connects the Java application to the database.

The project is organised into separate packages and manager classes to keep different responsibilities modular and maintainable.

## Features

- Customer registration and login.
- Administrator login and role-based access.
- Bank account creation and management.
- Deposits and withdrawals.
- Money transfers between accounts.
- Transaction history.
- Fixed deposit management.
- Loan management and repayments.
- Interest calculation.
- Banking reports.
- Customer and account searching.
- Sorting and filtering.
- CSV customer import and transaction export.
- Text and binary file handling demonstrations.
- Java Collections Framework demonstration.
- Java Streams and Lambda Expressions.
- Java Generics.
- Multithreading and producer-consumer demonstration.
- Input validation and exception handling.

For complete feature descriptions, see [FEATURES.md](docs/FEATURES.md).

## Technologies Used

| Technology | Purpose |
|---|---|
| Java | Application development |
| JDBC | Java database connectivity |
| MySQL | Database management |
| MySQL Connector/J 8.0.33 | JDBC driver |
| Git | Version control |
| GitHub | Source code hosting |

## Project Structure

```text
Banking-Financial-Management-System/
|
|-- docs/
|   |-- ARCHITECTURE.md
|   |-- DATABASE.md
|   |-- FEATURES.md
|   |-- TESTING.md
|
|-- lib/
|   |-- mysql-connector-java-8.0.33.jar
|
|-- screenshots/
|
|-- sql/
|   |-- BankingManagementSystem.sql
|
|-- src/
|   |-- account/
|   |-- csv/
|   |-- customer/
|   |-- database/
|   |-- fixeddeposit/
|   |-- loan/
|   |-- menu/
|   |-- model/
|   |-- report/
|   |-- search/
|   |-- sort/
|   |-- threads/
|   |-- transaction/
|   |-- transfer/
|   |-- util/
|   |-- Main.java
|
|-- .gitignore
|-- README.md
```

## Prerequisites

Before running the application, make sure you have:

1. JDK 17 or later.
2. MySQL Server installed and running.
3. MySQL Connector/J 8.0.33 (included in the `lib` directory).
4. PowerShell for the commands shown below.
5. Git (optional, for cloning the repository).

## Database Setup

### 1. Create the Database and Tables

Open MySQL Workbench and connect to your MySQL Server.

Open the SQL script:

`sql/BankingManagementSystem.sql`

Execute the script to create the database and its tables.

Alternatively, use the MySQL command-line client and execute the SQL file using its `SOURCE` command with the correct file path.

### 2. Configure Environment Variables

The application reads database credentials through environment variables.

Configure the following variables in PowerShell:

```powershell
$env:DB_URL="jdbc:mysql://localhost:3306/BankingManagementSystem"
$env:DB_USER="your_mysql_username"
$env:DB_PASSWORD="your_mysql_password"
```

Replace the example username and password with your own MySQL credentials.

`DB_URL` is optional because the application has a default database URL.

`DB_USER` and `DB_PASSWORD` are required.

These PowerShell environment variables apply to the current terminal session. Configure them again when opening a new terminal, unless you have set them persistently.

Do not commit actual database passwords or credentials to GitHub.

## Compilation and Execution

Run the following commands from the project root directory in PowerShell.

### 1. Compile the Project

```powershell
javac -cp "lib/mysql-connector-java-8.0.33.jar" -d out (Get-ChildItem src -Recurse -Filter *.java | ForEach-Object { $_.FullName })
```

### 2. Run the Application

```powershell
java -cp "out;lib/mysql-connector-java-8.0.33.jar" Main
```

The application starts with a console-based menu.

## Application Navigation

The application provides 25 menu options covering:

- Customer registration and login.
- Administrator login.
- Account management.
- Deposits, withdrawals and transfers.
- Transaction history.
- Fixed deposits and loans.
- Repayments and reports.
- Searching and sorting.
- CSV import and export.
- Multithreading demonstrations.
- Logout and exit.

## Documentation

Detailed project documentation is available in the `docs` directory.

| Document | Description |
|---|---|
| [Architecture](docs/ARCHITECTURE.md) | Application structure and data flow |
| [Database](docs/DATABASE.md) | Database schema and relationships |
| [Features](docs/FEATURES.md) | Detailed project functionality |
| [Testing](docs/TESTING.md) | Testing approach, evidence and known limitations |

## Screenshots and Evidence

Screenshots demonstrating application execution and major features will be maintained in the `screenshots` directory.

See [TESTING.md](docs/TESTING.md) for the planned test scenarios and evidence status.

## Known Limitations

- The application is console-based and does not include a graphical user interface.
- Some Java concepts, such as collections, generics, sorting and multithreading, are demonstrated through separate educational modules.
- The sorting demonstration uses sample account numbers rather than live database records.
- The producer-consumer implementation demonstrates in-memory thread coordination rather than actual banking transaction processing.
- The current educational password transformation is not cryptographically secure and should not be used for real banking applications.
- The custom CSV parser does not support quoted fields containing line breaks.

## Future Improvements

- Introduce a graphical user interface.
- Implement stronger password hashing with unique salts.
- Improve transaction concurrency and database transaction management.
- Add automated unit and integration tests.
- Improve CSV handling using a dedicated CSV library.
- Add more comprehensive logging and error reporting.

## Author

**Agamdeep**

## Project Purpose

This project was developed as an academic Java application to demonstrate object-oriented programming, database integration, file handling, collections, generics, functional programming concepts and multithreading.