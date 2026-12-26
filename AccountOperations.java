import java.util.List;

public interface AccountOperations {
    void deposit(double amount);
    boolean withdraw(double amount);
    double getBalance();
    List<Transaction> getTransactionHistory();
}
