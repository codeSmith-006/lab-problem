// Problem: a. Write a Java program to create a class called "Bank" with a collection of accounts and met
// and remove accounts, and to deposit and withdraw money. Also define a class called "A
// account details of a particular customer. Add some constraint like banlance will not zero or
// Creating an Account class which has deposit () and withdraw () methods. You should also mak
// program as ATM menu interface. Beside Account information as private instance variables.


// Solution: ------------>

import java.util.ArrayList;
import java.util.Scanner;

/*
 * ================================
 * Class: Account
 * -------------------------------
 * Represents a single customer's bank account.
 * Demonstrates OOP concepts:
 * - Encapsulation (private data, public getters/setters)
 * - Data hiding (balance cannot be accessed directly)
 * ================================
 */
class Account {
    // Private instance variables (Encapsulation)
    private String accountNumber;
    private String customerName;
    private double balance;

    // Constructor (used to initialize an Account object)
    public Account(String accountNumber, String customerName, double initialDeposit) {
        this.accountNumber = accountNumber;
        this.customerName = customerName;

        // Constraint: Initial deposit must be greater than 0
        if (initialDeposit <= 0) {
            System.out.println("Initial deposit must be greater than zero.");
            this.balance = 0;
        } else {
            this.balance = initialDeposit;
        }
    }

    // Getter methods (for encapsulated fields)
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getCustomerName() {
        return customerName;
    }

    public double getBalance() {
        return balance;
    }

    /*
     * Method: deposit()
     * -----------------
     * Allows adding money to the account.
     * Demonstrates Data validation and Encapsulation.
     */
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be positive.");
        } else {
            balance += amount;
            System.out.println("Successfully deposited " + amount);
        }
    }

    /*
     * Method: withdraw()
     * ------------------
     * Allows withdrawing money if balance is sufficient.
     */
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdraw amount must be positive.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance!");
        } else {
            balance -= amount;
            System.out.println("Successfully withdrew " + amount);
        }
    }

    /*
     * Method: displayAccountInfo()
     * ----------------------------
     * Prints the details of the account.
     */
    public void displayAccountInfo() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Balance: " + balance);
    }
}

/*
 * ================================
 * Class: Bank
 * -------------------------------
 * Represents the bank itself, which manages multiple accounts.
 * Demonstrates OOP concepts:
 * - Composition (Bank HAS a collection of Accounts)
 * - Abstraction (high-level management of accounts)
 * ================================
 */
class Bank {
    // Collection to hold multiple Account objects (Composition)
    private ArrayList<Account> accounts;

    // Constructor initializes the accounts list
    public Bank() {
        accounts = new ArrayList<>();
    }

    /*
     * Method: addAccount()
     * --------------------
     * Adds a new Account object to the bank.
     */
    public void addAccount(Account account) {
        accounts.add(account);
        System.out.println("Account created successfully!");
    }

    /*
     * Method: removeAccount()
     * -----------------------
     * Removes an existing account from the bank by account number.
     */
    public void removeAccount(String accNumber) {
        Account acc = findAccount(accNumber);
        if (acc != null) {
            accounts.remove(acc);
            System.out.println("Account removed successfully!");
        } else {
            System.out.println("Account not found!");
        }
    }

    /*
     * Method: findAccount()
     * ---------------------
     * Searches for an account by account number and returns it.
     * Used by other methods like deposit, withdraw, etc.
     */
    public Account findAccount(String accNumber) {
        for (Account acc : accounts) {
            if (acc.getAccountNumber().equals(accNumber)) {
                return acc;
            }
        }
        return null;
    }

    /*
     * Method: displayAllAccounts()
     * ----------------------------
     * Prints details of all accounts in the bank.
     */
    public void displayAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts available.");
        } else {
            for (Account acc : accounts) {
                acc.displayAccountInfo();
                System.out.println("----------------------");
            }
        }
    }
}

/*
 * ================================
 * Class: BankATM (Main Class)
 * -------------------------------
 * Entry point of the program.
 * Demonstrates:
 * - Abstraction (user interacts through a simple ATM menu)
 * - Object creation and method calls
 * ================================
 */
public class BankATM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // For keyboard input
        Bank bank = new Bank(); // Creating a Bank object (Composition)
        int choice; // User menu choice variable

        // Loop for ATM Menu (runs until user chooses to exit)
        do {
            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Remove Account");
            System.out.println("5. Show Account Details");
            System.out.println("6. Show All Accounts");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1: // Create new account
                    System.out.print("Enter Account Number: ");
                    String accNo = sc.next();
                    System.out.print("Enter Customer Name: ");
                    sc.nextLine(); // consume newline
                    String name = sc.nextLine();
                    System.out.print("Enter Initial Deposit: ");
                    double dep = sc.nextDouble();

                    // Create new Account object and add it to the Bank
                    Account acc = new Account(accNo, name, dep);
                    bank.addAccount(acc);
                    break;

                case 2: // Deposit money
                    System.out.print("Enter Account Number: ");
                    accNo = sc.next();
                    Account accDeposit = bank.findAccount(accNo);
                    if (accDeposit != null) {
                        System.out.print("Enter amount to deposit: ");
                        double amount = sc.nextDouble();
                        accDeposit.deposit(amount);
                    } else {
                        System.out.println("Account not found!");
                    }
                    break;

                case 3: // Withdraw money
                    System.out.print("Enter Account Number: ");
                    accNo = sc.next();
                    Account accWithdraw = bank.findAccount(accNo);
                    if (accWithdraw != null) {
                        System.out.print("Enter amount to withdraw: ");
                        double amount = sc.nextDouble();
                        accWithdraw.withdraw(amount);
                    } else {
                        System.out.println("Account not found!");
                    }
                    break;

                case 4: // Remove account
                    System.out.print("Enter Account Number to remove: ");
                    accNo = sc.next();
                    bank.removeAccount(accNo);
                    break;

                case 5: // Show details of one account
                    System.out.print("Enter Account Number: ");
                    accNo = sc.next();
                    Account accInfo = bank.findAccount(accNo);
                    if (accInfo != null) {
                        accInfo.displayAccountInfo();
                    } else {
                        System.out.println("Account not found!");
                    }
                    break;

                case 6: // Show all accounts
                    bank.displayAllAccounts();
                    break;

                case 0: // Exit program
                    System.out.println("Thank you for using the ATM. Goodbye!");
                    break;

                default: // Invalid input
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 0); // Repeat menu until user exits

        sc.close(); // Close scanner
    }
}
