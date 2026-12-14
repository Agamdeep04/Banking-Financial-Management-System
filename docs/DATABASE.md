# Database Documentation

## 1. Database Overview

The Banking and Financial Management System uses MySQL as its relational database management system.

Java Database Connectivity (JDBC) is used to establish communication between the Java application and the MySQL database.

**Database Name:** `BankingManagementSystem`

The database stores customer information, administrator details, bank accounts, transactions, fixed deposits, loans and loan repayments.

## 2. Database Connectivity

Database connectivity is managed through:

`src/database/DatabaseConnection.java`

The `DatabaseConnection` class is responsible for:

- Loading the MySQL JDBC driver.
- Reading database configuration from environment variables.
- Validating database credentials.
- Establishing database connections.
- Closing database-related resources.

## 3. JDBC Driver

The project uses MySQL Connector/J version 8.0.33.

The JDBC driver is included in:

`lib/mysql-connector-java-8.0.33.jar`

The driver is loaded using:

```java
Class.forName("com.mysql.cj.jdbc.Driver");
```

## 4. Connection Configuration

The application reads database configuration through environment variables.

| Environment Variable | Purpose |
|---|---|
| `DB_URL` | MySQL database connection URL |
| `DB_USER` | MySQL username |
| `DB_PASSWORD` | MySQL password |

The default database URL is:

`jdbc:mysql://localhost:3306/BankingManagementSystem`

The application uses the default URL if `DB_URL` is not provided.

`DB_USER` and `DB_PASSWORD` must be configured before a database connection can be established.

Example PowerShell configuration:

```powershell
$env:DB_URL="jdbc:mysql://localhost:3306/BankingManagementSystem"
$env:DB_USER="your_mysql_username"
$env:DB_PASSWORD="your_mysql_password"
```

Actual database credentials should never be committed to a public GitHub repository.

## 5. Establishing a Connection

The `getConnection()` method uses:

```java
DriverManager.getConnection(URL, USER, PASS);
```

This returns a JDBC `Connection` object that can be used by the application's database-related classes.

Before establishing the connection, the application checks whether the username and password are configured.

If the credentials are missing, an `SQLException` is thrown.

## 6. Resource Management

The `close()` method accepts multiple `AutoCloseable` resources.

It:

- Checks each resource for null.
- Attempts to close every provided resource.
- Handles exceptions that occur during resource closing.

This helps release database-related resources and avoid leaving resources unnecessarily open.

## 7. Database Schema

The database schema is maintained in:

`sql/BankingManagementSystem.sql`

This SQL file contains the database setup instructions and table definitions.

The database supports the application's banking operations, including customer management, account management, transactions, fixed deposits, loans and administrator management.

## 8. Security Considerations

The project follows these database configuration practices:

- Database credentials are not hardcoded in the Java connection class.
- Environment variables are used to provide database credentials.
- The SQL file uses a placeholder for the initial administrator password rather than a real password.
- Actual database credentials should never be committed to a public GitHub repository.

These measures help separate configuration information from the application source code.

## 9. Database Setup

Follow these steps to configure the database:

1. Install and start MySQL Server.
2. Execute the provided SQL schema file.
3. Configure `DB_USER` and `DB_PASSWORD`.
4. Configure `DB_URL` if a different database URL is required.
5. Include the MySQL Connector/J library in the project classpath.
6. Run the Java application.

The SQL schema is available at:

`sql/BankingManagementSystem.sql`

## 10. Database Tables and Relationships

The database contains seven tables.

### Tables

| Table | Important Columns | Purpose |
|---|---|---|
| `Admins` | id, name, email, password_hash, admin_code | Stores administrator details |
| `Customers` | id, customer_code, name, email, phone, password_hash | Stores customer details |
| `BankAccounts` | id, account_number, customer_id, balance, account_type, status | Stores bank account information |
| `Transactions` | id, account_number, transaction_type, amount, description, transaction_date | Stores transaction records |
| `FixedDeposits` | id, account_number, principal, interest_rate, tenure_months, status | Stores fixed deposit details |
| `Loans` | id, account_number, principal, interest_rate, tenure_months, status | Stores loan information |
| `LoanRepayments` | id, loan_id, repayment_amount, repayment_date, remaining_after | Stores loan repayment records |

### Relationships

1. **Customers and BankAccounts:** `BankAccounts.customer_id` references `Customers.id`. A customer can have multiple bank accounts.
2. **BankAccounts and Transactions:** `Transactions.account_number` references `BankAccounts.account_number`.
3. **BankAccounts and FixedDeposits:** `FixedDeposits.account_number` references `BankAccounts.account_number`.
4. **BankAccounts and Loans:** `Loans.account_number` references `BankAccounts.account_number`.
5. **Loans and LoanRepayments:** `LoanRepayments.loan_id` references `Loans.id`.
6. **Admins:** The administrator table stores administrator information separately.

### Primary Keys and Foreign Keys

Each of the seven tables has an `id` column defined as its auto-incrementing primary key.

Foreign keys maintain relationships between related records and help maintain referential integrity.

### Financial Data Types

The database uses `DECIMAL` columns for financial values such as account balances, loan amounts, fixed deposit principals and repayments.

This helps maintain decimal precision when storing monetary values.

## 11. Password Handling and Security

The application currently uses a custom educational password transformation method named `Customer.hashPassword()`.

The method:

1. Processes each character of the entered password.
2. Adds 17 to its character value.
3. Converts the resulting value into hexadecimal.
4. Combines the converted values into a string.

This transformed value is used during registration and authentication.

### Current Limitation

The current method is not cryptographically secure password hashing.

It is reversible and does not use a unique salt for each password.

It is implemented for educational purposes and should not be considered suitable for a production banking application.

### Future Improvement

A future version should replace this custom transformation with a standard password-hashing algorithm such as PBKDF2, using a unique salt for every password.

Existing password records would need a migration or password-reset strategy before changing the implementation.

---

**Note:** Do not execute the complete schema file again on an already initialized database unless you have intentionally reset the database.