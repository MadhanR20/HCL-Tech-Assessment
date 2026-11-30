import java.util.Locale;
import java.util.Scanner;

public class Q05_EmployeePerformanceBonus {

    static class Employee {
        protected String employeeName;

        Employee(String employeeName) {
            this.employeeName = employeeName;
        }

        String getEmployeeName() {
            return employeeName;
        }

        double getBaseAmount() {
            return 0.0;
        }

        double calculateBonus() {
            return 0.0;
        }

        double calculateBonus(double amount) {
            return 0.0;
        }
    }

    static class TechnicalEmployee extends Employee {
        private final double basicSalary;
        private final int rating;

        TechnicalEmployee(String employeeName, double basicSalary, int rating) {
            super(employeeName);
            this.basicSalary = basicSalary;
            this.rating = rating;
        }

        @Override
        double getBaseAmount() {
            return basicSalary;
        }

        @Override
        double calculateBonus() {
            return basicSalary * rating * 2 / 100;
        }

        double calculateBonus(double salary, int employeeRating) {
            return salary * employeeRating * 2 / 100;
        }
    }

    static class SalesEmployee extends Employee {
        private final double salesAmount;

        SalesEmployee(String employeeName, double salesAmount) {
            super(employeeName);
            this.salesAmount = salesAmount;
        }

        @Override
        double getBaseAmount() {
            return salesAmount;
        }

        @Override
        double calculateBonus() {
            return salesAmount * 3 / 100;
        }

        @Override
        double calculateBonus(double amount) {
            return amount * 3 / 100;
        }
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            int employeeType = input.nextInt();
            String employeeName = input.next();

            Employee employee;

            if (employeeType == 1) {
                double basicSalary = input.nextDouble();
                int rating = input.nextInt();
                employee = new TechnicalEmployee(employeeName, basicSalary, rating);
            } else if (employeeType == 2) {
                double salesAmount = input.nextDouble();
                employee = new SalesEmployee(employeeName, salesAmount);
            } else {
                System.out.println("Invalid employee type");
                return;
            }

            double bonus = employee.calculateBonus();
            double totalEarnings = employee.getBaseAmount() + bonus;

            System.out.println("Employee Name: " + employee.getEmployeeName());
            System.out.printf(Locale.US, "Bonus: %.2f%n", bonus);
            System.out.printf(Locale.US, "Total Earnings: %.2f%n", totalEarnings);
        }
    }
}
