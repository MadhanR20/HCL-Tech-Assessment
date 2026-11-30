import java.util.Locale;
import java.util.Scanner;

public class Q02_BankAccount {

    static class BankAccount {
        protected int accountNumber;
        protected double balance;

        BankAccount(int accountNumber, double balance) {
            this.accountNumber = accountNumber;
            this.balance = balance;
        }

        double calculateFinalBalance() {
            return balance;
        }
    }

    static class SavingsAccount extends BankAccount {
        private final double interestRate;

        SavingsAccount(int accountNumber, double balance, double interestRate) {
            super(accountNumber, balance);
            this.interestRate = interestRate;
        }

        @Override
        double calculateFinalBalance() {
            return balance + (balance * interestRate / 100);
        }
    }

    static class CurrentAccount extends BankAccount {
        private final double overdraftLimit;

        CurrentAccount(int accountNumber, double balance, double overdraftLimit) {
            super(accountNumber, balance);
            this.overdraftLimit = overdraftLimit;
        }

        @Override
        double calculateFinalBalance() {
            return balance + overdraftLimit;
        }
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            int accountType = input.nextInt();
            int accountNumber = input.nextInt();
            double balance = input.nextDouble();

            BankAccount account;

            if (accountType == 1) {
                double interestRate = input.nextDouble();
                account = new SavingsAccount(accountNumber, balance, interestRate);
            } else if (accountType == 2) {
                double overdraftLimit = input.nextDouble();
                account = new CurrentAccount(accountNumber, balance, overdraftLimit);
            } else {
                System.out.println("Invalid account type");
                return;
            }

            System.out.printf(Locale.US, "%.2f%n", account.calculateFinalBalance());
        }
    }
}
