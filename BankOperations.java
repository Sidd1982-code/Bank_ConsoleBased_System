import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class BankOperations {
    private Map<Integer, BankAccount> accounts = new HashMap<>();
    private Scanner scanner = new Scanner(System.in);

    public void start() {
        boolean run = true;
        while (run) {
            System.out.println("\n===== Bank Management System =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Balance Inquiry");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice = readInt();
            switch (choice) {
                case 1:
                    createAccount();
                    break;
                case 2:
                    depositMoney();
                    break;
                case 3:
                    withdrawMoney();
                    break;
                case 4:
                    checkBalance();
                    break;
                case 5:
                    run = false;
                    System.out.println("Thank you for using our Bank System.");
                    break;
                default:
                    System.out.println("Invalid option! Try again.");
            }
        }
    }

    private void createAccount() {
        System.out.print("Enter account holder name: ");
        String name = scanner.nextLine();
        BankAccount newAccount = new BankAccount(name);
        accounts.put(newAccount.getAccountNumber(), newAccount);
        System.out.println("Account created! Account Number: " + newAccount.getAccountNumber());
    }

    private void depositMoney() {
        BankAccount account = getAccount();
        if (account == null) return;

        System.out.print("Enter amount to deposit: ");
        double amount = readDouble();

        try {
            account.deposit(amount);
            System.out.println("Deposit successful! New Balance: ₹" + account.getBalance());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void withdrawMoney() {
        BankAccount account = getAccount();
        if (account == null) return;

        System.out.print("Enter amount to withdraw: ");
        double amount = readDouble();

        try {
            account.withdraw(amount);
            System.out.println("Withdrawal successful! New Balance: ₹" + account.getBalance());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void checkBalance() {
        BankAccount account = getAccount();
        if (account != null) {
            account.displayInfo();
        }
    }

    private BankAccount getAccount() {
        System.out.print("Enter account number: ");
        int accNum = readInt();
        BankAccount account = accounts.get(accNum);
        if (account == null) {
            System.out.println("Account not found!");
        }
        return account;
    }

    private int readInt() {
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input. Enter a valid number: ");
            scanner.next();
        }
        int num = scanner.nextInt();
        scanner.nextLine(); // Clear buffer
        return num;
    }

    private double readDouble() {
        while (!scanner.hasNextDouble()) {
            System.out.print("Invalid input. Enter a valid amount: ");
            scanner.next();
        }
        double num = scanner.nextDouble();
        scanner.nextLine(); // Clear buffer
        return num;
    }
}

