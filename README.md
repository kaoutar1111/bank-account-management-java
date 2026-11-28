# Bank Account Management System (Java Swing)

A desktop bank account management application written in Java with a Swing graphical interface. It was built as an Algorithms and Data Structures course project at China Jiliang University, as a pair project.

## Features

- **Open an account:** register a customer name and an account number, with an opening balance of 0
- **Close an account:** find the account and remove it
- **Deposit and withdraw:** change the balance, with a check for sufficient funds on withdrawal
- **Transfer:** move money from one account to another, after checking that both accounts exist and that the source account has enough balance
- **Query balance:** display the balance of an account
- **Query transactions:** display the transaction records of an account
- **Persistence:** accounts and transactions are saved to files and loaded when the program starts

## Data structures and algorithms

- Accounts are stored in an `ArrayList<Account>` (account number, name, balance) that is kept sorted.
- Accounts are found with **binary search**, which takes O(log n) per lookup.
- Keeping the list sorted costs O(n log n) when it is re-sorted after each addition. Inserting at the right position, or using a `HashMap`, would be faster. A real database with indexes would also remove the file handling.

## Requirements

- Java JDK 8 or newer

## Compile and run

Run these commands from the project folder (the program reads `DB/accounts.txt` and `DB/transactions.txt` with relative paths, so it must be started from here):

```bash
javac -d out src/bankApp/*.java
java -cp out bankApp.Main
```

The `DB` folder starts empty, so create an account first with **Open Account**.

## Project structure

| Path | Purpose |
| --- | --- |
| `src/bankApp/Main.java` | Starts the application |
| `src/bankApp/BankGUI2.java` | The window, the buttons and the banking operations |
| `DB/accounts.txt` | Saved accounts |
| `DB/transactions.txt` | Saved transactions |

## Limitations and ideas

- Balances are stored as `double`. For money, `BigDecimal` or whole cents would avoid rounding errors.
- Files are used for storage, so only one user at a time is safe. A database (SQLite or MySQL) would fix that and allow several users.
- Possible improvements: a JavaFX interface, input validation for negative amounts, and automated tests (JUnit).

## Tech

Java, Swing, file I/O, binary search
