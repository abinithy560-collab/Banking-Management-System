public class CurrentAccount extends BankAccount {
    private final double overdraftLimit;

    public CurrentAccount(String accountNumber, String accountHolderName, double initialBalance, double overdraftLimit) {
        super(accountNumber, accountHolderName, initialBalance);
        if (overdraftLimit < 0) {
            throw new IllegalArgumentException("Overdraft limit cannot be negative.");
        }
        this.overdraftLimit = overdraftLimit;
    }

    public double getOverdraftLimit() {
        return overdraftLimit;
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be greater than zero.");
        }
        double availableFunds = balance + overdraftLimit;
        if (amount > availableFunds) {
            return false;
        }
        balance -= amount;
        recordTransaction("WITHDRAW", amount);
        return true;
    }

    @Override
    public String getAccountType() {
        return String.format("Current Account (Overdraft Limit: %.2f)", overdraftLimit);
    }
}
