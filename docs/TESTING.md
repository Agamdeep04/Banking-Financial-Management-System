# Testing and Code Quality

## 1. Input Validation

The project uses a reusable utility class named `InputValidator` to validate user input.

The class provides methods for:

- Checking non-empty strings.
- Validating email addresses.
- Validating phone numbers.
- Reading integer values.
- Reading decimal values.
- Reading monetary values using `BigDecimal`.
- Checking that numeric amounts are positive.

These methods help prevent invalid input from reaching application operations.

## 2. Exception Handling

The project includes a custom exception class named `CustomException`.

Exception handling is used to manage invalid input and unexpected errors.

Database-related operations also handle SQL exceptions to manage database errors.

The application uses exception handling to display error messages instead of allowing many errors to terminate the application unexpectedly.

## 3. Resource Management

The `DatabaseConnection` class provides a reusable resource-closing method.

It accepts multiple `AutoCloseable` resources, checks for null values and attempts to close each resource.

File operations also use try-with-resources to close file-related resources automatically.

## 4. Financial Data Handling

The project uses `BigDecimal` for monetary values.

This helps avoid the decimal precision problems that can occur when using floating-point types such as `float` and `double` for financial calculations.

## 5. Code Quality and Modularity

The application is divided into separate packages and manager classes.

Examples include:

- `account` – Account-related operations.
- `customer` – Customer registration and management.
- `transaction` – Transaction management.
- `transfer` – Money transfer operations.
- `loan` – Loan-related operations.
- `fixeddeposit` – Fixed deposit operations.
- `database` – Database connectivity.
- `csv` – CSV and file handling.
- `threads` – Multithreading demonstrations.
- `util` – Reusable utility classes.

This structure separates responsibilities and makes the application easier to understand, maintain and extend.

## 6. Testing Evidence

The following scenarios are planned for demonstration and evidence collection.

| Test Scenario | Expected Result | Evidence Status |
|---|---|---|
| Customer registration | Customer details are saved successfully | Pending |
| Customer login | Valid credentials allow login | Pending |
| Invalid login | Incorrect credentials are rejected | Pending |
| Account creation | A new bank account is created | Pending |
| Deposit | Account balance increases | Pending |
| Withdrawal | Account balance decreases when valid | Pending |
| Money transfer | Sender and receiver balances are updated | Pending |
| Transaction history | Previous transactions are displayed | Pending |
| Fixed deposit operations | Fixed deposit operations are processed | Pending |
| Loan operations | Loan operations are processed | Pending |
| Invalid input | Invalid values are rejected | Pending |
| Database persistence | Saved records remain available after restarting the application | Pending |
| Multithreading demonstration | Threads execute and demonstrate concurrency concepts | Pending |

Screenshots and other relevant evidence will be added to the `screenshots` directory after the corresponding scenarios are executed and verified.

**Note:** A scenario should only be marked as completed after its actual execution and verification.

## 7. Known Limitations

- Password handling currently uses a custom educational transformation rather than a standard secure password-hashing algorithm.
- The application is console-based and is intended as an academic project, not a production banking system.
- The multithreading module demonstrates concurrency using an in-memory transaction queue rather than processing actual banking transactions.
- The sorting demonstration uses sample account numbers rather than live database records.

## 8. Future Improvements

- Implement a standard password-hashing algorithm such as PBKDF2 with unique salts.
- Expand automated testing.
- Improve transaction rollback and error-recovery testing.
- Add more comprehensive validation and security checks.
- Introduce additional integration tests for database operations.