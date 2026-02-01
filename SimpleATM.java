import java.util.Scanner;
public class SimpleATM {
    static double balance = 1000.00;
    static Scanner scanner = new Scanner(System.in);
    static void displayMenu() {
        System.out.println("\n--- ATM Menu ---");
        System.out.println("1. Check Balance");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdraw Money");
        System.out.println("4. Exit");
    }

    static void checkBalance() {
        System.out.println("Current Balance: $" + String.format("%.2f", balance));
    }

    static void deposit() {
        System.out.print("Enter amount to deposit: $");
        if (scanner.hasNextDouble()) {
            double amount = scanner.nextDouble();
            if (amount > 0) {
                balance += amount;
                System.out.println("Successfully deposited $" + String.format("%.2f", amount));
                checkBalance();
            } else {
                System.out.println("Error: Deposit amount must be positive.");
            }
        } else {
            System.out.println("Error: Invalid amount entered.");
            scanner.next();
        }
    }

    static void withdraw() {
        System.out.print("Enter amount to withdraw: $");
        if (scanner.hasNextDouble()) {
            double amount = scanner.nextDouble();
            if (amount > balance) {
                System.out.println("Error: Insufficient funds.");
            } else if (amount <= 0) {
                System.out.println("Error: Withdrawal amount must be positive.");
            } else {
                balance -= amount;
                checkBalance();
            }
        } else {
            System.out.println("Error: Invalid amount entered.");
            scanner.next(); 
        }
    }
    public static void main(String[] args) {
        System.out.println("Welcome to the Java ATM!");
        boolean isRunning = true;
        while (isRunning) {
            displayMenu();
            System.out.print("Please select an option (1-4): ");
            if (scanner.hasNextInt()) {
                int choice = scanner.nextInt();
                switch (choice) {
                    case 1:
                        checkBalance();
                        break;
                    
                    case 2:
                        deposit();
                        break;
                    
                    case 3:
                        withdraw();
                        break;
                    
                    case 4:
                        System.out.println("Thank you for using Java ATM. Goodbye!");
                        isRunning = false;
                        break;
                    
                    default:
                        System.out.println("Invalid option. Please choose 1, 2, 3, or 4.");
                }
            } else {
                System.out.println("Error: Please enter a valid number.");
                scanner.next();
            }
        }
        scanner.close();
    }
}