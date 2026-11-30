import java.util.Locale;
import java.util.Scanner;

public class Q09_HospitalBilling {

    static abstract class Doctor {
        protected double consultationCharge;

        Doctor(double consultationCharge) {
            this.consultationCharge = consultationCharge;
        }

        abstract String getDoctorType();

        double getConsultationCharge() {
            return consultationCharge;
        }

        double calculateTotalBill(double testCharges) {
            return consultationCharge;
        }
    }

    static class GeneralPhysician extends Doctor {
        GeneralPhysician() {
            super(500.0);
        }

        @Override
        String getDoctorType() {
            return "General Physician";
        }
    }

    static class Specialist extends Doctor {
        Specialist() {
            super(1000.0);
        }

        @Override
        String getDoctorType() {
            return "Specialist";
        }
    }

    static class EmergencyDoctor extends Doctor {
        EmergencyDoctor() {
            super(1500.0);
        }

        @Override
        String getDoctorType() {
            return "Emergency Doctor";
        }

        @Override
        double calculateTotalBill(double testCharges) {
            return consultationCharge + testCharges;
        }
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            int doctorType = input.nextInt();
            double testCharges = input.nextDouble();

            Doctor doctor;

            switch (doctorType) {
                case 1:
                    doctor = new GeneralPhysician();
                    break;
                case 2:
                    doctor = new Specialist();
                    break;
                case 3:
                    doctor = new EmergencyDoctor();
                    break;
                default:
                    System.out.println("Invalid doctor type");
                    return;
            }

            System.out.println("Doctor Type: " + doctor.getDoctorType());
            System.out.printf(Locale.US, "Consultation Charge: %.2f%n", doctor.getConsultationCharge());
            System.out.printf(Locale.US, "Test Charges: %.2f%n", testCharges);
            System.out.printf(Locale.US, "Total Bill: %.2f%n", doctor.calculateTotalBill(testCharges));
        }
    }
}
