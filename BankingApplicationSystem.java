import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

class BankAccount { 
    private String bankName;
    private String accountHolder;
    private double balance;
    private List<String> transactions = new ArrayList<>();

    public String getBankName() {
        return bankName;
    }
    public void setBankName(String bankName) {
        this.bankName = bankName;
    }
    public String getAccountHolder() {
        return accountHolder;
    }
    public void setAccountHolder(String accountHolder) {
        this.accountHolder = accountHolder;
    }
    public double getBalance() {
        return balance;
    }
    public void setBalance(double balance) {
        this.balance = balance;
    }

    private String fmt(double v) {
        return String.format("%.2f", v);
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            String entry = "Deposit: " + fmt(amount) + " | Balance: " + fmt(balance);
            transactions.add(entry);
            System.out.println(entry);
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdraw amount must be positive.");
            return;
        }
        if (amount > balance) {
            System.out.println("Insufficient funds. Current balance: " + fmt(balance));
            return;
        }
        balance -= amount;
        String entry = "Withdrawal: " + fmt(amount) + " | Balance: " + fmt(balance);
        transactions.add(entry);
        System.out.println(entry);
    }

    public List<String> getTransactions() {
        return transactions;
    }
}


public class BankingApplicationSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to the Banking Application System!");

        BankAccount account = new BankAccount();

        System.out.print("Enter bank name: ");
        String bankName = sc.nextLine().trim();
        account.setBankName(bankName);

        System.out.print("Enter account holder name: ");
        String name = sc.nextLine().trim();
        account.setAccountHolder(name);

        double initialBalance = -1;
        while (initialBalance < 0) {
            System.out.print("Enter initial balance (>= 0): ");
            if (sc.hasNextDouble()) {
                initialBalance = sc.nextDouble();
                if (initialBalance < 0) System.out.println("Initial balance cannot be negative.");
            } else {
                System.out.println("Please enter a valid number.");
                sc.next();
            }
        }
        account.setBalance(initialBalance);
        sc.nextLine(); // consume leftover newline

        int choice;

        do {
            System.out.println("\n--- Banking Menu ---");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Transaction History");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Please enter a valid menu number.");
                sc.next();
                continue;
            }
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter amount to deposit: ");
                    if (sc.hasNextDouble()) {
                        double depositAmount = sc.nextDouble();
                        account.deposit(depositAmount);
                        sc.nextLine();
                    } else {
                        System.out.println("Invalid amount.");
                        sc.next();
                    }
                    break;

                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    if (sc.hasNextDouble()) {
                        double withdrawAmount = sc.nextDouble();
                        account.withdraw(withdrawAmount);
                        sc.nextLine();
                    } else {
                        System.out.println("Invalid amount.");
                        sc.next();
                    }
                    break;

                case 3:
                    System.out.println("Current Balance: " + String.format("%.2f", account.getBalance()));
                    break;

                case 4:
                    System.out.println("--- Transaction History ---");
                    if (account.getTransactions().isEmpty()) {
                        System.out.println("No transactions yet.");
                    } else {
                        for (String t : account.getTransactions()) {
                            System.out.println(t);
                        }
                    }
                    break;

                case 5:
                    System.out.println("Exiting system. Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 5);

        sc.close();
    }
}





