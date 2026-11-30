import java.util.Locale;
import java.util.Scanner;

public class Q10_ProductPricing {

    static class Product {
        protected int productId;
        protected String productName;
        protected double price;

        Product(int productId, String productName, double price) {
            this.productId = productId;
            this.productName = productName;
            this.price = price;
        }

        int getProductId() {
            return productId;
        }

        String getProductName() {
            return productName;
        }

        double calculateDiscount() {
            return 0.0;
        }

        double calculateFinalPrice() {
            return price - calculateDiscount();
        }
    }

    static class ElectronicsProduct extends Product {
        ElectronicsProduct(int productId, String productName, double price) {
            super(productId, productName, price);
        }

        @Override
        double calculateDiscount() {
            return price * 12 / 100;
        }
    }

    static class ClothingProduct extends Product {
        ClothingProduct(int productId, String productName, double price) {
            super(productId, productName, price);
        }

        @Override
        double calculateDiscount() {
            return price * 20 / 100;
        }
    }

    static class GroceryProduct extends Product {
        GroceryProduct(int productId, String productName, double price) {
            super(productId, productName, price);
        }

        @Override
        double calculateDiscount() {
            return price * 5 / 100;
        }
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            int productType = input.nextInt();
            int productId = input.nextInt();
            String productName = input.next();
            double price = input.nextDouble();

            Product product;

            switch (productType) {
                case 1:
                    product = new ElectronicsProduct(productId, productName, price);
                    break;
                case 2:
                    product = new ClothingProduct(productId, productName, price);
                    break;
                case 3:
                    product = new GroceryProduct(productId, productName, price);
                    break;
                default:
                    System.out.println("Invalid product type");
                    return;
            }

            System.out.println("Product ID: " + product.getProductId());
            System.out.println("Product Name: " + product.getProductName());
            System.out.printf(Locale.US, "Discount: %.2f%n", product.calculateDiscount());
            System.out.printf(Locale.US, "Final Price: %.2f%n", product.calculateFinalPrice());
        }
    }
}
