import java.util.ArrayList;

// Account class
class Account {
    private String accountNumber;
    private String customerName;
    private double balance;

    // Constructor
    Account(String accountNumber, String customerName, double balance) {
        this.accountNumber = accountNumber;
        this.customerName = customerName;
        this.balance = balance;
    }

    // Getters
    public String getAccountNumber() {
        return accountNumber;
    }
    public String getCustomerName() {
        return customerName;
    }
    public double getBalance() {
        return balance;
    }

    // Deposit method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited " + amount + " to " + customerName + "'s account.");
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }

    // Withdraw method
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrew " + amount + " from " + customerName + "'s account.");
        } else {
            System.out.println("Insufficient balance or invalid amount.");
        }
    }

    // Display account details
    public void displayAccount() {
        System.out.println("Account No: " + accountNumber + ", Name: " + customerName + ", Balance: " + balance);
    }
}

// Bank class
class Bank {
    private ArrayList<Account> accounts = new ArrayList<>();

    // Add account
    public void addAccount(Account account) {
        accounts.add(account);
        System.out.println("Account added for " + account.getCustomerName());
    }

    // Remove account by account number
    public void removeAccount(String accountNumber) {
        accounts.removeIf(acc -> acc.getAccountNumber().equals(accountNumber));
        System.out.println("Account " + accountNumber + " removed.");
    }

    // Find account by account number
    private Account findAccount(String accountNumber) {
        for (Account acc : accounts) {
            if (acc.getAccountNumber().equals(accountNumber)) {
                return acc;
            }
        }
        return null;
    }

    // Deposit to account
    public void deposit(String accountNumber, double amount) {
        Account acc = findAccount(accountNumber);
        if (acc != null) {
            acc.deposit(amount);
        } else {
            System.out.println("Account not found.");
        }
    }

    // Withdraw from account
    public void withdraw(String accountNumber, double amount) {
        Account acc = findAccount(accountNumber);
        if (acc != null) {
            acc.withdraw(amount);
        } else {
            System.out.println("Account not found.");
        }
    }

    // Display all accounts
    public void displayAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts in the bank.");
        } else {
            System.out.println("Bank Accounts:");
            for (Account acc : accounts) {
                acc.displayAccount();
            }
        }
    }
}

// Main class
public class Task7 {
    public static void main(String[] args) {
        Bank bank = new Bank();

        // Create accounts
        Account acc1 = new Account("101", "Alice", 1000);
        Account acc2 = new Account("102", "Bob", 2000);

        // Add accounts
        bank.addAccount(acc1);
        bank.addAccount(acc2);

        // Display accounts
        bank.displayAllAccounts();

        // Deposit & Withdraw
        bank.deposit("101", 500);
        bank.withdraw("102", 1000);

        // Display accounts after transactions
        bank.displayAllAccounts();

        // Remove an account
        bank.removeAccount("101");

        // Final display
        bank.displayAllAccounts();
    }
}
