import java.util.Locale;
import java.util.Scanner;

public class Q03_OnlinePayment {

    interface Payment {
        double calculateFee(double amount);
    }

    static class CreditCardPayment implements Payment {
        @Override
        public double calculateFee(double amount) {
            return amount * 2 / 100;
        }
    }

    static class UpiPayment implements Payment {
        @Override
        public double calculateFee(double amount) {
            return amount * 0.5 / 100;
        }
    }

    static class WalletPayment implements Payment {
        @Override
        public double calculateFee(double amount) {
            return amount * 1 / 100;
        }
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            int paymentType = input.nextInt();
            double paymentAmount = input.nextDouble();

            Payment payment;

            switch (paymentType) {
                case 1:
                    payment = new CreditCardPayment();
                    break;
                case 2:
                    payment = new UpiPayment();
                    break;
                case 3:
                    payment = new WalletPayment();
                    break;
                default:
                    System.out.println("Invalid payment type");
                    return;
            }

            double fee = payment.calculateFee(paymentAmount);
            double finalAmount = paymentAmount + fee;

            System.out.printf(Locale.US, "Payment Amount: %.2f%n", paymentAmount);
            System.out.printf(Locale.US, "Transaction Fee: %.2f%n", fee);
            System.out.printf(Locale.US, "Final Amount: %.2f%n", finalAmount);
        }
    }
}
