import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class BankingManagementSystem {
    private static final Map<String, BankAccount> accounts = new HashMap<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("==========================================");
        System.out.println("   WELCOME TO BANKING MANAGEMENT SYSTEM   ");
        System.out.println("==========================================");

        while (running) {
            printMenu();
            System.out.print("Enter your choice: ");
            String input = scanner.nextLine().trim();

            switch (input) {
                case "1":
                    createAccount(scanner, "SAVINGS");
                    break;
                case "2":
                    createAccount(scanner, "CURRENT");
                    break;
                case "3":
                    performDeposit(scanner);
                    break;
                case "4":
                    performWithdraw(scanner);
                    break;
                case "5":
                    checkBalanceAndSummary(scanner);
                    break;
                case "6":
                    viewTransactionHistory(scanner);
                    break;
                case "7":
                    applySavingsInterest(scanner);
                    break;
                case "8":
                    listAllAccounts();
                    break;
                case "9":
                    running = false;
                    System.out.println("Thank you for using Banking Management System!");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a number from 1 to 9.");
            }
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n--- MENU ---");
        System.out.println("1. Create Savings Account");
        System.out.println("2. Create Current Account");
        System.out.println("3. Deposit Money");
        System.out.println("4. Withdraw Money");
        System.out.println("5. Check Balance & Account Details");
        System.out.println("6. View Transaction History");
        System.out.println("7. Apply Interest (Savings Account)");
        System.out.println("8. List All Accounts");
        System.out.println("9. Exit");
    }

    private static void createAccount(Scanner scanner, String type) {
        System.out.print("Enter Account Number: ");
        String accNo = scanner.nextLine().trim();
        if (accNo.isEmpty()) {
            System.out.println("Account number cannot be empty.");
            return;
        }
        if (accounts.containsKey(accNo)) {
            System.out.println("Account with this number already exists.");
            return;
        }

        System.out.print("Enter Account Holder Name: ");
        String holderName = scanner.nextLine().trim();
        if (holderName.isEmpty()) {
            System.out.println("Account holder name cannot be empty.");
            return;
        }

        try {
            System.out.print("Enter Initial Deposit Amount: ");
            double initialBalance = Double.parseDouble(scanner.nextLine().trim());

            if ("SAVINGS".equals(type)) {
                System.out.print("Enter Annual Interest Rate (%): ");
                double rate = Double.parseDouble(scanner.nextLine().trim());
                BankAccount account = new SavingsAccount(accNo, holderName, initialBalance, rate);
                accounts.put(accNo, account);
                System.out.println("Savings Account created successfully!");
            } else {
                System.out.print("Enter Overdraft Limit: ");
                double overdraft = Double.parseDouble(scanner.nextLine().trim());
                BankAccount account = new CurrentAccount(accNo, holderName, initialBalance, overdraft);
                accounts.put(accNo, account);
                System.out.println("Current Account created successfully!");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format. Please enter valid numeric values.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static BankAccount findAccount(Scanner scanner) {
        System.out.print("Enter Account Number: ");
        String accNo = scanner.nextLine().trim();
        BankAccount account = accounts.get(accNo);
        if (account == null) {
            System.out.println("Account not found.");
        }
        return account;
    }

    private static void performDeposit(Scanner scanner) {
        BankAccount account = findAccount(scanner);
        if (account == null) return;

        try {
            System.out.print("Enter Deposit Amount: ");
            double amount = Double.parseDouble(scanner.nextLine().trim());
            account.deposit(amount);
            System.out.printf("Deposit successful! Updated Balance: %.2f%n", account.getBalance());
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount entered.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void performWithdraw(Scanner scanner) {
        BankAccount account = findAccount(scanner);
        if (account == null) return;

        try {
            System.out.print("Enter Withdrawal Amount: ");
            double amount = Double.parseDouble(scanner.nextLine().trim());
            boolean success = account.withdraw(amount);
            if (success) {
                System.out.printf("Withdrawal successful! Updated Balance: %.2f%n", account.getBalance());
            } else {
                System.out.println("Insufficient balance or overdraft limit exceeded.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount entered.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void checkBalanceAndSummary(Scanner scanner) {
        BankAccount account = findAccount(scanner);
        if (account == null) return;
        account.displayAccountSummary();
    }

    private static void viewTransactionHistory(Scanner scanner) {
        BankAccount account = findAccount(scanner);
        if (account == null) return;

        List<Transaction> history = account.getTransactionHistory();
        System.out.println("\n--- TRANSACTION HISTORY (" + account.getAccountNumber() + ") ---");
        if (history.isEmpty()) {
            System.out.println("No transactions found.");
        } else {
            for (Transaction txn : history) {
                System.out.println(txn);
            }
        }
    }

    private static void applySavingsInterest(Scanner scanner) {
        BankAccount account = findAccount(scanner);
        if (account == null) return;

        if (account instanceof SavingsAccount) {
            SavingsAccount savings = (SavingsAccount) account;
            savings.applyInterest();
            System.out.printf("Interest applied! Updated Balance: %.2f%n", savings.getBalance());
        } else {
            System.out.println("Interest calculation is only applicable to Savings Accounts.");
        }
    }

    private static void listAllAccounts() {
        System.out.println("\n--- ALL ACCOUNTS ---");
        if (accounts.isEmpty()) {
            System.out.println("No accounts available.");
        } else {
            for (BankAccount acc : accounts.values()) {
                acc.displayAccountSummary();
            }
        }
    }
}
