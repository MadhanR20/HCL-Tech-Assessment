import java.util.Locale;
import java.util.Scanner;

public class Q01_EmployeeSalary {

    static abstract class Employee {
        private final int employeeId;
        private final String employeeName;

        Employee(int employeeId, String employeeName) {
            this.employeeId = employeeId;
            this.employeeName = employeeName;
        }

        int getEmployeeId() {
            return employeeId;
        }

        String getEmployeeName() {
            return employeeName;
        }

        abstract double calculateSalary();
    }

    static class FullTimeEmployee extends Employee {
        private final double monthlySalary;

        FullTimeEmployee(int employeeId, String employeeName, double monthlySalary) {
            super(employeeId, employeeName);
            this.monthlySalary = monthlySalary;
        }

        @Override
        double calculateSalary() {
            return monthlySalary;
        }
    }

    static class ContractEmployee extends Employee {
        private final int workingDays;
        private final double dailyRate;

        ContractEmployee(int employeeId, String employeeName, int workingDays, double dailyRate) {
            super(employeeId, employeeName);
            this.workingDays = workingDays;
            this.dailyRate = dailyRate;
        }

        @Override
        double calculateSalary() {
            return workingDays * dailyRate;
        }
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            int employeeType = input.nextInt();
            int employeeId = input.nextInt();
            String employeeName = input.next();

            Employee employee;

            if (employeeType == 1) {
                double monthlySalary = input.nextDouble();
                employee = new FullTimeEmployee(employeeId, employeeName, monthlySalary);
            } else if (employeeType == 2) {
                int workingDays = input.nextInt();
                double dailyRate = input.nextDouble();
                employee = new ContractEmployee(employeeId, employeeName, workingDays, dailyRate);
            } else {
                System.out.println("Invalid employee type");
                return;
            }

            System.out.println("Employee ID: " + employee.getEmployeeId());
            System.out.println("Employee Name: " + employee.getEmployeeName());
            System.out.printf(Locale.US, "Salary: %.2f%n", employee.calculateSalary());
        }
    }
}
