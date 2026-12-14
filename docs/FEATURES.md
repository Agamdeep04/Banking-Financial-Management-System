# Project Features



## 1. Customer Management



The customer module provides functionality for:



- Customer registration.

- Customer login.

- Updating customer details.

- Customer information management.



Main classes:

- `CustomerManager`

- `CustomerRepository`

- `Customer`



## 2. Administrator Management



The application provides administrator login and role-based access to administrative operations.



Main classes:

- `CustomerManager`

- `Admin`



## 3. Bank Account Management



The account module provides:



- Creating bank accounts.

- Viewing account details.

- Checking account balances.

- Depositing money.

- Withdrawing money.

- Closing accounts.

- Calculating interest.

- Finding accounts by account number.

- Retrieving account records.

- Updating account balances.



Main classes:

- `AccountManager`

- `AccountRepository`

- `BankAccount`

- `SavingsAccount`

- `CurrentAccount`



## 4. Money Transfer



The transfer module provides functionality for transferring money between bank accounts.



Main classes:

- `TransferManager`

- `TransferTransaction`



## 5. Transaction Management



The transaction module manages banking transaction operations and transaction history.



Main classes:

- `TransactionManager`

- `TransactionRepository`

- `Transaction`

- `DepositTransaction`

- `WithdrawalTransaction`

- `TransferTransaction`



## 6. Fixed Deposit Management



The fixed deposit module manages fixed deposit operations.



Main classes:

- `FixedDepositManager`

- `FixedDeposit`



## 7. Loan Management



The loan module provides:



- Loan management.

- Loan repayment management.



Main classes:

- `LoanManager`

- `Loan`

- `LoanRepayment`



## 8. Reports



The reporting module provides functionality for generating banking reports.



Main class:

- `ReportManager`



## 9. Search and Sorting



The application includes customer and account search functionality, along with sorting and filtering operations.



Main classes:

- `SearchManager`

- `SortManager`



## 10. CSV Import, Export and File Handling



The project includes CSV operations and a reusable file-handling utility for working with text files, binary files and CSV data.



### Customer CSV Import



The application allows administrators to:



- Import customer records from CSV files.

- Read CSV files using `BufferedReader` and `FileReader`.

- Skip the header row and empty lines.

- Parse CSV fields, including quoted values.

- Validate customer names, email addresses, phone numbers and passwords.

- Skip invalid records.

- Generate customer IDs and customer codes.

- Add imported customer records through `CustomerManager`.



### Transaction CSV Export



The application allows administrators to:



- Export transaction records into CSV files.

- Retrieve transaction data through `TransactionManager`.

- Write CSV headers and transaction details.

- Handle commas, quotation marks and newline characters using CSV escaping.

- Check for file-writing errors.



### Text File Handling



The `FileManager` class provides:



- Writing text data using `FileWriter`.

- Reading text data using `FileReader`.

- Building file content using `StringBuilder`.

- Automatic resource closing through try-with-resources.



### Binary File Handling



The project demonstrates:



- Writing byte arrays using `FileOutputStream`.

- Reading binary data using `FileInputStream`.

- Returning binary file contents as byte arrays.



### CSV Tokenization



The `FileManager` class also demonstrates CSV tokenization using `StreamTokenizer`.



It identifies:

- Words.

- Quoted values.

- Commas.



### Access Control



- Only administrators can import customer records.

- Only administrators can export transaction records.



### Java Concepts Demonstrated



- File handling and I/O streams.

- `BufferedReader` and `PrintWriter`.

- `FileReader` and `FileWriter`.

- `FileInputStream` and `FileOutputStream`.

- `StreamTokenizer`.

- Try-with-resources.

- Exception handling.

- CSV parsing and escaping.

- String manipulation using `StringBuilder`.

- Byte-array handling.



Main classes:

- `CSVManager`

- `FileManager`

- `CustomerManager`

- `TransactionManager`## 11. Multithreading



The project includes a multithreading demonstration to explain Java thread creation, execution and coordination.



Main classes:

- `ThreadManager`

- `TransactionWorker`



## 12. Utility Features



The utility package provides reusable functionality for:



- Input validation.

- Collection management.

- Generic storage.



Main classes:

- `InputValidator`

- `CollectionManager`

- `GenericStorage`



## 13. Database Integration



The application uses JDBC and MySQL for database connectivity and persistent data storage.



### Database Connectivity



- Establishes database connections using JDBC.

- Loads the MySQL JDBC driver.

- Uses `DriverManager` to establish connections.

- Reads database configuration through environment variables.

- Supports a default database URL.

- Validates database credentials before establishing a connection.

- Provides a reusable resource-closing method.



### Data Access



Repository classes handle database operations for different application modules.



Main classes:

- `DatabaseConnection`

- `CustomerRepository`

- `AccountRepository`

- `TransactionRepository`



## 14. Application Navigation



The `MenuManager` class controls the console menu and directs user choices to the appropriate manager classes.



The application provides 25 menu options covering:



- Customer operations.

- Administrator operations.

- Account operations.

- Deposits and withdrawals.

- Money transfers.

- Transaction history.

- Fixed deposits.

- Loans and repayments.

- Reports.

- Searching and sorting.

- CSV import and export.

- Multithreading.

- Logout and exit.



## 15. Java Collections Framework Demonstration



The project includes a `CollectionManager` class that demonstrates different implementations of the Java Collections Framework.



### List Implementations

- `ArrayList`

- `LinkedList`



### Set Implementations

- `HashSet`

- `LinkedHashSet`

- `TreeSet`



### Map Implementations

- `HashMap`

- `LinkedHashMap`

- `TreeMap`



### Queue and Deque

- `PriorityQueue`

- `Deque`



### Additional Concepts

- Iterator and ListIterator.

- Sorting using `Collections.sort()`.

- Shuffling using `Collections.shuffle()`.

- Autoboxing and unboxing.

- Wrapper classes.



This module demonstrates how different collection types handle data storage, uniqueness, ordering and traversal.



## 16. Java Streams and Lambda Expressions



The project uses Java Streams and Lambda Expressions to process collections.



### Streams



Used in:

- `SearchManager`

- `SortManager`



Operations demonstrated:

- `stream()`

- `filter()`

- `map()`

- `collect()`

- `toList()`



### Lambda Expressions



Lambda expressions are used for:

- Filtering customer and account records.

- Sorting account data.

- Defining predicates.

- Creating Runnable tasks for multithreading.



### Method References



The project demonstrates method references using:



`String::toUpperCase`



### Functional Interfaces



The project uses `Predicate<String>` to define reusable filtering conditions.



These concepts help make collection processing more concise and readable.



## 17. Multithreading Concepts



The `ThreadManager` class demonstrates:



- Creating and starting threads.

- Implementing tasks using the `Runnable` interface.

- Daemon threads.

- Race conditions.

- Synchronization.

- Shared variable management.

- Producer-consumer operations.

- Thread coordination.



These examples demonstrate Java concurrency concepts and thread behaviour.



## 18. Java Generics



The project includes a `GenericStorage<T>` class to demonstrate Java Generics.



### Concepts Demonstrated



- Generic classes using type parameters.

- Generic methods.

- The diamond operator (`<>`).

- Bounded wildcards (`<? extends Number>`).

- Generic collections.

- Method references.



### Implemented Operations



- `add()` - Adds an item to storage.

- `get()` - Retrieves an item by index.

- `size()` - Returns the number of stored items.

- `swap()` - Swaps two elements in a generic list.

- `sum()` - Calculates the sum of numeric values.

- `printAll()` - Prints all stored items.



Generics allow reusable and type-safe code without creating separate classes for different data types.



## 19. Sorting and Filtering Demonstration



The `SortManager` class demonstrates Java sorting and filtering techniques using sample account numbers.



### Stream Operations



- `stream()` - Creates a stream.

- `filter()` - Filters elements based on a condition.

- `map()` - Transforms elements.

- `distinct()` - Removes duplicate elements.

- `sorted()` - Sorts elements.

- `limit()` - Restricts the number of elements.

- `skip()` - Skips a specified number of elements.

- `collect()` - Collects stream results into a list.



### Comparator



The project uses `Comparator<String>` to compare account numbers based on their lengths.



### Predicate



The project uses `Predicate<String>` to filter account numbers based on a length condition.



### Collections Utility



`Collections.sort()` is used to sort a list using a custom Comparator.



This module demonstrates different approaches to sorting, filtering and processing collection data using sample values rather than live database account records.



## 20. Searching and Access Control



The `SearchManager` class provides customer and account searching functionality.



### Customer Search



Administrators can search customer records using:



- Customer name.

- Customer email.



The search supports partial and case-insensitive matching.



### Account Search



Logged-in users can search accounts using:



- Customer ID.

- Account type.



### Access Control



- Only administrators can search customer records.

- Both administrators and logged-in customers can search accounts.

- Customers are restricted to searching their own accounts.

- Administrators can search accounts across customers.



### Java Concepts



The module demonstrates:



- Java Streams.

- Lambda expressions.

- Filtering using `filter()`.

- Collection conversion using `toList()`.

- Method references.

- Exception handling.

- Session-based access control.



## 21. Multithreading and Concurrency Demonstration



The `ThreadManager` and `TransactionWorker` classes demonstrate Java multithreading and concurrency concepts.



### Thread Creation



- Creating threads using the `Thread` class.

- Implementing tasks using the `Runnable` interface.

- Executing tasks using `start()`.

- Demonstrating the difference between `start()` and directly calling `run()`.



### Thread Execution



- Retrieving the current thread name.

- Using daemon threads.

- Waiting for threads using `join()`.

- Handling thread interruption.



### Race Conditions and Synchronization



- Demonstrating race conditions using a shared counter.

- Comparing unsynchronized and synchronized counter operations.

- Using the `synchronized` keyword to protect shared data.

- Using `volatile` for visibility of shared variable updates.



### Producer-Consumer Demonstration



- One producer thread generates five transaction messages.

- Two consumer threads process messages from a shared queue.

- `TransactionWorker` implements the `Runnable` interface.

- A synchronized list is used as the shared queue.

- Queue operations are protected using synchronized blocks.

- Consumers wait using `wait()` when the queue is empty.

- `notifyAll()` wakes waiting threads when queue operations occur.

- Two STOP messages are added to allow both consumer threads to terminate.



### Additional Concepts



- Using `TimeUnit` to introduce processing delays.

- Handling `InterruptedException`.

- Restoring the interrupted status using `Thread.currentThread().interrupt()`.

- Coordinating multiple threads through shared data and synchronization.



This module demonstrates thread creation, execution, synchronization, race conditions, producer-consumer coordination and safe access to shared data.



The producer-consumer implementation is a demonstration using in-memory transaction messages. It does not represent actual concurrent processing of banking transactions.