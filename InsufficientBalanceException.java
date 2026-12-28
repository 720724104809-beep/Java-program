import java.util.Scanner;

class InsufficientBalanceException extends Exception {
    InsufficientBalanceException(String message) {
        super(message);
    }
}

class BankAccount {

    static String bankName = "ABC Bank";

    int accountNumber;
    String accountHolder;
    double balance;

    BankAccount(int accountNumber, String accountHolder,
                double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Amount deposited successfully!");
        } else {
            System.out.println("Invalid amount!");
        }
    }

    void withdraw(double amount)
            throws InsufficientBalanceException {

        if (amount <= 0) {
            System.out.println("Invalid amount!");
        } else if (amount > balance) {
            throw new InsufficientBalanceException(
                "Insufficient balance!"
            );
        } else {
            balance -= amount;
            System.out.println("Withdrawal successful!");
        }
    }

    void displayDetails() {
        System.out.println("\nBank Name: " + bankName);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: Rs." + balance);
    }
}

class SavingsAccount extends BankAccount {

    double interestRate = 5.0;

    SavingsAccount(int accountNumber, String accountHolder,
                   double balance) {
        super(accountNumber, accountHolder, balance);
    }

    @Override
    void displayDetails() {
        super.displayDetails();
        System.out.println("Interest Rate: " + interestRate + "%");
    }
}

public class BankingManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        SavingsAccount account = new SavingsAccount(
            1001, "Shampavi", 5000
        );

        int choice;

        do {
            System.out.println("\n===== BANK MENU =====");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Display Account Details");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter deposit amount: ");
                    double deposit = sc.nextDouble();
                    account.deposit(deposit);
                    break;

                case 2:
                    System.out.print("Enter withdrawal amount: ");
                    double withdraw = sc.nextDouble();

                    try {
                        account.withdraw(withdraw);
                    } catch (InsufficientBalanceException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 3:
                    System.out.println(
                        "Current Balance: Rs." + account.balance
                    );
                    break;

                case 4:
                    account.displayDetails();
                    break;

                case 5:
                    System.out.println("Thank you for using ABC Bank!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
