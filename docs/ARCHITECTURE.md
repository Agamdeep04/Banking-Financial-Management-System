# System Architecture

## 1. Project Overview

The Banking and Financial Management System is a console-based Java application developed using Object-Oriented Programming (OOP), JDBC and MySQL.

The application is divided into different packages to separate responsibilities and make the code easier to maintain.

## 2. Application Entry Point

The application starts from `src/Main.java`.

```java
import menu.MenuManager;

public class Main {
    public static void main(String[] args) {
        MenuManager menu = new MenuManager();
        menu.start();
    }
}
```

### Execution Steps

1. Java starts execution from the `main()` method.
2. A `MenuManager` object is created.
3. The `MenuManager` constructor executes.
4. The `start()` method is called.
5. The application displays the main menu.
6. The user enters a menu choice.
7. The `handleChoice()` method processes the selected option.
8. The corresponding manager method performs the requested operation.
9. The application returns to the menu until the user exits.

## 3. Application Flow

```text
Main.java
   |
   v
MenuManager Object
   |
   v
start()
   |
   v
printMenu()
   |
   v
Read User Choice
   |
   v
handleChoice()
   |
   v
Check Login and Permissions
   |
   v
Execute Selected Manager Method
   |
   v
Return to Main Menu
   |
   v
Exit when Choice 25 is selected
```

## 4. Package Structure and Responsibilities

| Package | Responsibility |
|---|---|
| `account` | Account creation, deposits, withdrawals, balance and account operations |
| `customer` | Customer registration, login and customer-related operations |
| `database` | Database connection management |
| `transaction` | Transaction management and repository operations |
| `transfer` | Money transfer operations |
| `fixeddeposit` | Fixed deposit management |
| `loan` | Loan management and repayment |
| `report` | Generating banking reports |
| `csv` | CSV import, export and file-handling utilities |
| `search` | Searching customers and accounts |
| `sort` | Sorting and filtering demonstrations |
| `threads` | Multithreading demonstration |
| `model` | Classes representing customers, accounts, transactions, loans and other entities |
| `menu` | Main menu and application navigation |
| `util` | Input validation, collection handling and generic storage |

## 5. Main Menu and Navigation

The `MenuManager` class controls application navigation through the `start()`, `printMenu()` and `handleChoice()` methods.

The application provides 25 menu options, including:

- Customer registration and login.
- Admin login.
- Account creation and management.
- Deposits and withdrawals.
- Money transfers.
- Balance checking and transaction history.
- Fixed deposits and interest calculation.
- Loan management and repayment.
- Reports, searching and sorting.
- CSV import and export.
- Multithreading demonstration.
- Logout and application exit.

## 6. Login and Access Control

The application maintains customer and administrator session information.

Important session-related information includes:

- `loggedInCustomer`
- `loggedInAdmin`

The application uses session information to determine which operations a logged-in user can access.

Certain operations are restricted to administrators. If a customer attempts to access an administrator-only operation, the application displays an access-denied message.

The logout option clears the active session information without terminating the application.

## 7. Database Architecture

The application uses MySQL as its database and JDBC for database connectivity.

Important database-related classes include:

- `DatabaseConnection.java`
- `CustomerRepository.java`
- `AccountRepository.java`
- `TransactionRepository.java`

The `DatabaseConnection` class manages JDBC connectivity, while repository classes handle database-related operations for their respective modules.

Database credentials are configured using environment variables rather than hardcoded credentials.

## 8. Supporting Java Concepts

The project incorporates several Java concepts:

- **Object-Oriented Programming:** Classes and objects represent banking entities and organize application functionality.
- **Collections and Generics:** Demonstrated through utility classes such as `CollectionManager` and `GenericStorage`.
- **Exception Handling:** Used to handle invalid input, database errors and file-related errors.
- **File Handling:** Used for CSV import, CSV export, text files and binary file demonstrations.
- **Java Streams and Lambda Expressions:** Used for collection processing, filtering and sorting.
- **Multithreading:** Demonstrated through `ThreadManager` and `TransactionWorker`.

## 9. Design Approach

The project follows a modular structure in which different packages handle different responsibilities.

The `Main` class acts as the entry point, `MenuManager` controls navigation, manager classes handle application operations, and database-related classes support persistence.

The application uses separate model, manager, repository and utility classes to organise functionality.

This structure improves readability, maintainability and separation of responsibilities.