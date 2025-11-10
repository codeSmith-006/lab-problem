import java.util.ArrayList;
import java.util.Scanner;

// Class to represent a single Account
class Account {
    private String accountNumber;
    private String customerName;
    private double balance;

    public Account(String accountNumber, String customerName, double initialDeposit) {
        this.accountNumber = accountNumber;
        this.customerName = customerName;
        if (initialDeposit <= 0) {
            System.out.println("Initial deposit must be greater than zero.");
            this.balance = 0;
        } else {
            this.balance = initialDeposit;
        }
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getCustomerName() {
        return customerName;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be positive.");
        } else {
            balance += amount;
            System.out.println("Successfully deposited " + amount);
        }
    }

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

    public void displayAccountInfo() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Balance: " + balance);
    }
}

// Class to represent the Bank
class Bank {
    private ArrayList<Account> accounts;

    public Bank() {
        accounts = new ArrayList<>();
    }

    public void addAccount(Account account) {
        accounts.add(account);
        System.out.println("Account created successfully!");
    }

    public void removeAccount(String accNumber) {
        Account acc = findAccount(accNumber);
        if (acc != null) {
            accounts.remove(acc);
            System.out.println("Account removed successfully!");
        } else {
            System.out.println("Account not found!");
        }
    }

    public Account findAccount(String accNumber) {
        for (Account acc : accounts) {
            if (acc.getAccountNumber().equals(accNumber)) {
                return acc;
            }
        }
        return null;
    }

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

// Main class with ATM menu interface
public class BankATM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();
        int choice;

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
                case 1:
                    System.out.print("Enter Account Number: ");
                    String accNo = sc.next();
                    System.out.print("Enter Customer Name: ");
                    sc.nextLine(); // consume newline
                    String name = sc.nextLine();
                    System.out.print("Enter Initial Deposit: ");
                    double dep = sc.nextDouble();
                    Account acc = new Account(accNo, name, dep);
                    bank.addAccount(acc);
                    break;

                case 2:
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

                case 3:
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

                case 4:
                    System.out.print("Enter Account Number to remove: ");
                    accNo = sc.next();
                    bank.removeAccount(accNo);
                    break;

                case 5:
                    System.out.print("Enter Account Number: ");
                    accNo = sc.next();
                    Account accInfo = bank.findAccount(accNo);
                    if (accInfo != null) {
                        accInfo.displayAccountInfo();
                    } else {
                        System.out.println("Account not found!");
                    }
                    break;

                case 6:
                    bank.displayAllAccounts();
                    break;

                case 0:
                    System.out.println("Thank you for using the ATM. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 0);

        sc.close();
    }
}
