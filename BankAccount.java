import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

public abstract class BankAccount implements AccountOperations {
    private final String accountNumber;
    private final String accountHolderName;
    protected double balance;
    private final List<Transaction> transactions;

    public BankAccount(String accountNumber, String accountHolderName, double initialBalance) {
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = initialBalance;
        this.transactions = new ArrayList<>();
        if (initialBalance > 0) {
            recordTransaction("INITIAL_DEPOSIT", initialBalance);
        }
    }

    protected void recordTransaction(String type, double amount) {
        String txnId = "TXN-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        transactions.add(new Transaction(txnId, type, amount, this.balance));
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public abstract String getAccountType();

    @Override
    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be greater than zero.");
        }
        balance += amount;
        recordTransaction("DEPOSIT", amount);
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be greater than zero.");
        }
        if (amount > balance) {
            return false;
        }
        balance -= amount;
        recordTransaction("WITHDRAW", amount);
        return true;
    }

    @Override
    public double getBalance() {
        return balance;
    }

    @Override
    public List<Transaction> getTransactionHistory() {
        return Collections.unmodifiableList(transactions);
    }

    public void displayAccountSummary() {
        System.out.println("----------------------------------------");
        System.out.println("Account No    : " + accountNumber);
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Account Type  : " + getAccountType());
        System.out.printf("Current Balance: %.2f%n", balance);
        System.out.println("----------------------------------------");
    }
}
