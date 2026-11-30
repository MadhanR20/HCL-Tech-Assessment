import java.util.Locale;
import java.util.Scanner;

public class Q06_FoodDeliveryOrder {

    static class Delivery {
        protected double orderAmount;

        Delivery(double orderAmount) {
            this.orderAmount = orderAmount;
        }

        double calculateDeliveryCharge() {
            return orderAmount;
        }
    }

    static class RegularDelivery extends Delivery {
        private static final double DELIVERY_CHARGE = 40.0;

        RegularDelivery(double orderAmount) {
            super(orderAmount);
        }

        @Override
        double calculateDeliveryCharge() {
            return orderAmount + DELIVERY_CHARGE;
        }
    }

    static class ExpressDelivery extends Delivery {
        private static final double DELIVERY_CHARGE = 80.0;

        ExpressDelivery(double orderAmount) {
            super(orderAmount);
        }

        @Override
        double calculateDeliveryCharge() {
            return orderAmount + DELIVERY_CHARGE + (orderAmount * 5 / 100);
        }
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            int deliveryType = input.nextInt();
            double orderAmount = input.nextDouble();

            Delivery delivery;

            if (deliveryType == 1) {
                delivery = new RegularDelivery(orderAmount);
            } else if (deliveryType == 2) {
                delivery = new ExpressDelivery(orderAmount);
            } else {
                System.out.println("Invalid delivery type");
                return;
            }

            System.out.printf(Locale.US, "%.2f%n", delivery.calculateDeliveryCharge());
        }
    }
}
