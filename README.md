# Banking Management System (Module 03: OOP in Java)

A console-based **Banking Management System** built in Java demonstrating Object-Oriented Programming (OOP) principles as part of the **Codomax Digital Solutions** internship programme.

## OOP Concepts Implemented
- **Encapsulation:** Private fields (`accountNumber`, `accountHolderName`, `transactions`, `transactionId`, `type`, `amount`, `balanceAfter`, `timestamp`) with controlled getters and validation logic.
- **Abstraction:** Abstract base class `BankAccount` defining common state and abstract method `getAccountType()`.
- **Inheritance:** `SavingsAccount` and `CurrentAccount` extend `BankAccount` to specialize account behavior (interest calculation and overdraft limit).
- **Polymorphism & Interface Implementation:** `AccountOperations` interface implemented by `BankAccount`, with method overriding (`@Override`) in subclasses for `withdraw()` and `getAccountType()`.

## Project Structure & Class Diagram

```text
                <<interface>>
              AccountOperations
        + deposit(amount: double)
        + withdraw(amount: double): boolean
        + getBalance(): double
        + getTransactionHistory(): List<Transaction>
                        ^
                        | (implements)
                        |
                [abstract] BankAccount
        - accountNumber: String
        - accountHolderName: String
        # balance: double
        - transactions: List<Transaction>
        + getAccountType(): String
        + displayAccountSummary(): void
               /                \
   (extends)  /                  \  (extends)
             /                    \
      SavingsAccount          CurrentAccount
  - interestRate: double    - overdraftLimit: double
  + calculateInterest()       + withdraw(amount): boolean
  + applyInterest()           + getAccountType(): String
  + getAccountType(): String

  BankAccount *-- "0..*" Transaction
