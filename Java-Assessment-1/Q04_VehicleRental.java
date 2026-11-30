import java.util.Locale;
import java.util.Scanner;

public class Q04_VehicleRental {

    static class Vehicle {
        private final double dailyRate;

        Vehicle(double dailyRate) {
            this.dailyRate = dailyRate;
        }

        double calculateRentalCharge(int rentalDays) {
            return dailyRate * rentalDays;
        }

        String getVehicleType() {
            return "Vehicle";
        }
    }

    static class Car extends Vehicle {
        Car() {
            super(1500.0);
        }

        @Override
        String getVehicleType() {
            return "Car";
        }
    }

    static class Bike extends Vehicle {
        Bike() {
            super(600.0);
        }

        @Override
        String getVehicleType() {
            return "Bike";
        }
    }

    static class Truck extends Vehicle {
        Truck() {
            super(3000.0);
        }

        @Override
        String getVehicleType() {
            return "Truck";
        }
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            int vehicleType = input.nextInt();
            int rentalDays = input.nextInt();

            Vehicle vehicle;

            switch (vehicleType) {
                case 1:
                    vehicle = new Car();
                    break;
                case 2:
                    vehicle = new Bike();
                    break;
                case 3:
                    vehicle = new Truck();
                    break;
                default:
                    System.out.println("Invalid vehicle type");
                    return;
            }

            System.out.println("Vehicle Type: " + vehicle.getVehicleType());
            System.out.printf(Locale.US, "Rental Charge: %.2f%n", vehicle.calculateRentalCharge(rentalDays));
        }
    }
}
