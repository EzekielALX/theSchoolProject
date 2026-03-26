import java.util.Scanner;

// Represents a single bank account
class Account {
    private String owner;   // The name of the account holder
    private int balance;    // The current balance of the account

    // Constructor: initializes owner and starting balance
    public Account(String owner, int balance) {
        this.owner = owner;
        this.balance = balance;
    }

    // Getter for account owner
    public String getOwner() {
        return owner;
    }

    // Getter for account balance
    public int getBalance() {
        return balance;
    }

    // Deposit money into the account
    public String deposit(int amount) {
        if (amount > 0) {
            balance += amount; // Increase balance
            return "✅ " + owner + " deposited " + amount + ". New balance: " + balance;
        }
        return "⚠️ Deposit amount must be positive.";
    }

    // Withdraw money from the account
    public String withdraw(int amount) {
        if (amount > balance) {
            return "⚠️ Insufficient funds.";
        } else if (amount <= 0) {
            return "⚠️ Withdrawal amount must be positive.";
        } else {
            balance -= amount; // Decrease balance
            return "✅ " + owner + " withdrew " + amount + ". New balance: " + balance;
        }
    }
}

// Main program for a single user
public class accountBalance {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Single-User Account Balance Calculator ===");
        System.out.print("Enter your name: ");
        String owner = scanner.nextLine();

        // Create one account for this user
        Account account = new Account(owner, 0);
        System.out.println("✅ Account created for " + owner + ".");

        // Menu loop
        while (true) {
            System.out.println("\n--- " + owner + "'s Account ---");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Enter choice (1-4): ");
            String choice = scanner.nextLine();

            if (choice.equals("1")) {
                System.out.print("Enter deposit amount: ");
                int amount = Integer.parseInt(scanner.nextLine());
                System.out.println(account.deposit(amount));
            } else if (choice.equals("2")) {
                System.out.print("Enter withdrawal amount: ");
                int amount = Integer.parseInt(scanner.nextLine());
                System.out.println(account.withdraw(amount));
            } else if (choice.equals("3")) {
                System.out.println("💰 " + owner + "'s balance: " + account.getBalance());
            } else if (choice.equals("4")) {
                System.out.println("👋 Goodbye! Thank you for using Single-User Account Balance Calculator.");
                scanner.close();
                return;
            } else {
                System.out.println("⚠️ Invalid choice. Please select 1-4.");
            }
        }
    }
}

