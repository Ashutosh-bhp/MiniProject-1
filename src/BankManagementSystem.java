import java.util.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


abstract class Account {

    private String accountNumber;
    private String holderName;
    private String email;
    private String phone;
    protected double balance;
    private LocalDateTime createdOn;

    public Account(String accNo, String name, String email, String phone, double bal) {
        this.accountNumber = accNo;
        this.holderName = name;
        this.email = email;
        this.phone = phone;
        this.balance = bal;
        this.createdOn = LocalDateTime.now();
    }

    public String getAccountNumber() { return accountNumber; }
    public String getHolderName() { return holderName; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public double getBalance() { return balance; }

    public abstract void deposit(double amount);
    public abstract boolean withdraw(double amount);
    public abstract String getAccountType();
    public abstract void displayAccountDetails();

    public void displayBalance() {
        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║           BALANCE DETAILS            ║");
        System.out.println("╠══════════════════════════════════════╣");
        System.out.printf("║ Account No : %-22s ║%n", accountNumber);
        System.out.printf("║ Holder     : %-22s ║%n", holderName);
        System.out.printf("║ Balance    : ₹%-21.2f ║%n", balance);
        System.out.println("╚══════════════════════════════════════╝");
    }
}


class SavingsAccount extends Account {

    private static final double MIN_BALANCE = 1000;
    private static final double INTEREST = 4.5;

    public SavingsAccount(String accNo, String name, String email, String phone, double bal) {
        super(accNo, name, email, phone, bal);
    }

    @Override
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("✗ Invalid deposit amount");
            return;
        }
        balance += amount;
        System.out.println("✓ Amount deposited successfully");
    }

    @Override
    public boolean withdraw(double amount) {
        if (balance - amount < MIN_BALANCE) {
            System.out.println("✗ Minimum balance ₹1000 must be maintained");
            return false;
        }
        balance -= amount;
        System.out.println("✓ Withdrawal successful");
        return true;
    }

    public void calculateInterest() {
        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║        INTEREST CALCULATION          ║");
        System.out.println("╠══════════════════════════════════════╣");
        System.out.printf("║ Rate     : %-24.2f%% ║%n", INTEREST);
        System.out.printf("║ Interest : ₹%-23.2f ║%n", (balance * INTEREST) / 100);
        System.out.println("╚══════════════════════════════════════╝");
    }

    @Override
    public String getAccountType() {
        return "SAVINGS";
    }

    @Override
    public void displayAccountDetails() {
        System.out.println("\n╔══════════════════════════════════════════════════╗");
        System.out.println("║               SAVINGS ACCOUNT                    ║");
        System.out.println("╠══════════════════════════════════════════════════╣");
        System.out.printf("║ Account No : %-34s ║%n", getAccountNumber());
        System.out.printf("║ Holder     : %-34s ║%n", getHolderName());
        System.out.printf("║ Balance    : ₹%-33.2f ║%n", balance);
        System.out.println("╚══════════════════════════════════════════════════╝");
    }
}


class CurrentAccount extends Account {

    private static final double OVERDRAFT = 50000;
    private double overdraftUsed = 0;
    private String businessName;

    public CurrentAccount(String accNo, String name, String email, String phone,
                          double bal, String business) {
        super(accNo, name, email, phone, bal);
        this.businessName = business;
    }

    @Override
    public void deposit(double amount) {
        if (overdraftUsed > 0) {
            double clear = Math.min(amount, overdraftUsed);
            overdraftUsed -= clear;
            amount -= clear;
        }
        balance += amount;
        System.out.println("✓ Deposit successful");
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount > balance + OVERDRAFT - overdraftUsed) {
            System.out.println("✗ Overdraft limit exceeded");
            return false;
        }
        if (amount > balance) {
            overdraftUsed += (amount - balance);
            balance = 0;
        } else {
            balance -= amount;
        }
        System.out.println("✓ Withdrawal successful");
        return true;
    }

    @Override
    public String getAccountType() {
        return "CURRENT";
    }

    @Override
    public void displayAccountDetails() {
        System.out.println("\n╔══════════════════════════════════════════════════╗");
        System.out.println("║               CURRENT ACCOUNT                    ║");
        System.out.println("╠══════════════════════════════════════════════════╣");
        System.out.printf("║ Account No     : %-30s ║%n", getAccountNumber());
        System.out.printf("║ Business Name  : %-30s ║%n", businessName);
        System.out.printf("║ Balance        : ₹%-29.2f ║%n", balance);
        System.out.printf("║ Overdraft Used : ₹%-29.2f ║%n", overdraftUsed);
        System.out.println("╚══════════════════════════════════════════════════╝");
    }
}


class FixedDepositAccount extends Account {

    private int tenure;

    public FixedDepositAccount(String accNo, String name, String email,
                               String phone, double bal, int tenure) {
        super(accNo, name, email, phone, bal);
        this.tenure = tenure;
    }

    @Override
    public void deposit(double amount) {
        System.out.println("✗ Deposit not allowed in FD");
    }

    @Override
    public boolean withdraw(double amount) {
        System.out.println("✗ Withdrawal allowed only after maturity");
        return false;
    }

    public double maturityAmount() {
        return balance + (balance * 0.07 * tenure / 12);
    }

    @Override
    public String getAccountType() {
        return "FIXED DEPOSIT";
    }

    @Override
    public void displayAccountDetails() {
        System.out.println("\n╔══════════════════════════════════════════════════╗");
        System.out.println("║             FIXED DEPOSIT ACCOUNT                ║");
        System.out.println("╠══════════════════════════════════════════════════╣");
        System.out.printf("║ Account No : %-34s ║%n", getAccountNumber());
        System.out.printf("║ Principal  : ₹%-33.2f ║%n", balance);
        System.out.printf("║ Tenure     : %-34d months ║%n", tenure);
        System.out.printf("║ Maturity   : ₹%-33.2f ║%n", maturityAmount());
        System.out.println("╚══════════════════════════════════════════════════╝");
    }
}


public class BankManagementSystem {

    private static Map<String, Account> accounts = new HashMap<>();
    private static Scanner sc = new Scanner(System.in);
    private static int accCounter = 1001;

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n╔══════════════════════════════════════╗");
            System.out.println("║        BANK MANAGEMENT SYSTEM        ║");
            System.out.println("╠══════════════════════════════════════╣");
            System.out.println("║ 1. Create New Account                ║");
            System.out.println("║ 2. Access Existing Account           ║");
            System.out.println("║ 3. Display All Accounts              ║");
            System.out.println("║ 4. Exit                              ║");
            System.out.println("╚══════════════════════════════════════╝");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> createAccount();
                case 2 -> accessAccount();
                case 3 -> displayAllAccounts();
                case 4 -> System.exit(0);
                default -> System.out.println("Invalid choice");
            }
        }
    }

    private static void createAccount() {
        System.out.println("\n1. Savings  2. Current  3. Fixed Deposit");
        int type = sc.nextInt();
        sc.nextLine();

        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("Phone: ");
        String phone = sc.nextLine();
        System.out.print("Initial Amount: ");
        double amount = sc.nextDouble();
        sc.nextLine();

        String accNo = "ACC" + accCounter++;
        Account acc = null;

        if (type == 1)
            acc = new SavingsAccount(accNo, name, email, phone, amount);
        else if (type == 2) {
            System.out.print("Business Name: ");
            acc = new CurrentAccount(accNo, name, email, phone, amount, sc.nextLine());
        }
        else if (type == 3) {
            System.out.print("Tenure (months): ");
            acc = new FixedDepositAccount(accNo, name, email, phone, amount, sc.nextInt());
        }

        accounts.put(accNo, acc);
        System.out.println("\n✓ Account Created Successfully!");
        acc.displayAccountDetails();
    }

    private static void accessAccount() {
        System.out.print("\nEnter Account Number: ");
        String accNo = sc.nextLine();
        Account acc = accounts.get(accNo);

        if (acc == null) {
            System.out.println("✗ Account not found");
            return;
        }

        while (true) {
            System.out.println("\n╔══════════════════════════════════════╗");
            System.out.println("║         ACCOUNT OPERATIONS           ║");
            System.out.println("╠══════════════════════════════════════╣");
            System.out.println("║ 1. Deposit                           ║");
            System.out.println("║ 2. Withdraw                          ║");
            System.out.println("║ 3. Balance Enquiry                   ║");
            System.out.println("║ 4. Account Details                   ║");
            System.out.println("║ 5. Back                              ║");
            System.out.println("╚══════════════════════════════════════╝");

            int ch = sc.nextInt();
            sc.nextLine();

            if (ch == 1) {
                System.out.print("Amount: ");
                acc.deposit(sc.nextDouble());
            } else if (ch == 2) {
                System.out.print("Amount: ");
                acc.withdraw(sc.nextDouble());
            } else if (ch == 3) {
                acc.displayBalance();
            } else if (ch == 4) {
                acc.displayAccountDetails();
            } else break;
        }
    }

    private static void displayAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts available");
            return;
        }
        for (Account a : accounts.values()) {
            a.displayAccountDetails();
        }
    }
}
