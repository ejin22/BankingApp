import java.util.*;

class Account {
    private String accountNumber;
    private String holderName;
    private double balance;

    public Account(String accountNumber, String holderName, double initialDeposit) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = initialDeposit;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: $" + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrew: $" + amount);
        } else {
            System.out.println("Invalid withdrawal amount or insufficient funds.");
        }
    }

    public void displayInfo() {
        System.out.println("Account: " + accountNumber + " | Holder: " + holderName + " | Balance: $" + balance);
    }
}

public class BankingApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Map<String, Account> accounts = new HashMap<>();

        while (true) {
            System.out.println("\n=== Banking Application ===");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. View Account");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter Account Number: ");
                String accNum = sc.next();
                System.out.print("Enter Holder Name: ");
                String holder = sc.next();
                System.out.print("Enter Initial Deposit: ");
                double deposit = sc.nextDouble();
                accounts.put(accNum, new Account(accNum, holder, deposit));
                System.out.println("Account created successfully!");
            } else if (choice == 2) {
                System.out.print("Enter Account Number: ");
                String accNum = sc.next();
                if (accounts.containsKey(accNum)) {
                    System.out.print("Enter Deposit Amount: ");
                    double amt = sc.nextDouble();
                    accounts.get(accNum).deposit(amt);
                } else {
                    System.out.println("Account not found.");
                }
            } else if (choice == 3) {
                System.out.print("Enter Account Number: ");
                String accNum = sc.next();
                if (accounts.containsKey(accNum)) {
                    System.out.print("Enter Withdrawal Amount: ");
                    double amt = sc.nextDouble();
                    accounts.get(accNum).withdraw(amt);
                } else {
                    System.out.println("Account not found.");
                }
            } else if (choice == 4) {
                System.out.print("Enter Account Number: ");
                String accNum = sc.next();
                if (accounts.containsKey(accNum)) {
                    accounts.get(accNum).displayInfo();
                } else {
                    System.out.println("Account not found.");
                }
            } else if (choice == 5) {
                System.out.println("Exiting... Goodbye!");
                break;
            } else {
                System.out.println("Invalid choice. Try again.");
            }
        }
        sc.close();
    }
}
