import java.util.HashMap;
import java.util.Map;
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

// Main program to manage multiple accounts
public class MultiAccountBalance {
    // Stores all accounts in a HashMap (owner name → Account object)
    private static Map<String, Account> accounts = new HashMap<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // For user input
        System.out.println("=== Multi-User Account Balance Calculator ===");

        // Main menu loop
        while (true) {
            System.out.println("\nMain Menu:");
            System.out.println("1. Create Account");
            System.out.println("2. Access Account");
            System.out.println("3. Exit");
            System.out.print("Enter choice (1-3): ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    // Create new account
                    System.out.print("Enter new account owner name: ");
                    String owner = scanner.nextLine();
                    if (accounts.containsKey(owner)) {
                        System.out.println("⚠️ Account already exists.");
                    } else {
                        accounts.put(owner, new Account(owner, 0));
                        System.out.println("✅ Account created for " + owner + ".");
                    }
                    break;

                case "2":
                    // Access existing account
                    System.out.print("Enter account owner name: ");
                    String accessOwner = scanner.nextLine();
                    if (!accounts.containsKey(accessOwner)) {
                        System.out.println("⚠️ Account not found.");
                    } else {
                        Account account = accounts.get(accessOwner);
                        // Sub-menu for account operations
                        while (true) {
                            System.out.println("\n--- " + accessOwner + "'s Account ---");
                            System.out.println("1. Deposit");
                            System.out.println("2. Withdraw");
                            System.out.println("3. Check Balance");
                            System.out.println("4. Back to Main Menu");
                            System.out.print("Enter choice (1-4): ");
                            String subChoice = scanner.nextLine();

                            if (subChoice.equals("1")) {
                                System.out.print("Enter deposit amount: ");
                                int amount = Integer.parseInt(scanner.nextLine());
                                System.out.println(account.deposit(amount));
                            } else if (subChoice.equals("2")) {
                                System.out.print("Enter withdrawal amount: ");
                                int amount = Integer.parseInt(scanner.nextLine());
                                System.out.println(account.withdraw(amount));
                            } else if (subChoice.equals("3")) {
                                System.out.println("💰 " + accessOwner + "'s balance: " + account.getBalance());
                            } else if (subChoice.equals("4")) {
                                break; // Exit sub-menu
                            } else {
                                System.out.println("⚠️ Invalid choice. Please select 1-4.");
                            }
                        }
                    }
                    break;

                case "3":
                    // Exit program
                    System.out.println("👋 Goodbye! Thank you for using Multi-User Account Balance Calculator.");
                    scanner.close();
                    return;

                default:
                    System.out.println("⚠️ Invalid choice. Please select 1-3.");
            }
        }
    }
}

