import java.util.Locale;
import java.util.Scanner;

public class Q08_OnlineCourseFee {

    static abstract class Course {
        protected double courseFee;

        Course(double courseFee) {
            this.courseFee = courseFee;
        }

        abstract double calculateDiscount();

        abstract String getCourseType();

        double calculateFinalFee() {
            return courseFee - calculateDiscount();
        }
    }

    static class ProgrammingCourse extends Course {
        ProgrammingCourse(double courseFee) {
            super(courseFee);
        }

        @Override
        double calculateDiscount() {
            return courseFee * 10 / 100;
        }

        @Override
        String getCourseType() {
            return "Programming";
        }
    }

    static class DataScienceCourse extends Course {
        DataScienceCourse(double courseFee) {
            super(courseFee);
        }

        @Override
        double calculateDiscount() {
            return courseFee * 15 / 100;
        }

        @Override
        String getCourseType() {
            return "Data Science";
        }
    }

    static class CloudCourse extends Course {
        CloudCourse(double courseFee) {
            super(courseFee);
        }

        @Override
        double calculateDiscount() {
            return courseFee * 5 / 100;
        }

        @Override
        String getCourseType() {
            return "Cloud";
        }
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            int courseType = input.nextInt();
            double courseFee = input.nextDouble();

            Course course;

            switch (courseType) {
                case 1:
                    course = new ProgrammingCourse(courseFee);
                    break;
                case 2:
                    course = new DataScienceCourse(courseFee);
                    break;
                case 3:
                    course = new CloudCourse(courseFee);
                    break;
                default:
                    System.out.println("Invalid course type");
                    return;
            }

            System.out.println("Course Type: " + course.getCourseType());
            System.out.printf(Locale.US, "Discount: %.2f%n", course.calculateDiscount());
            System.out.printf(Locale.US, "Final Fee: %.2f%n", course.calculateFinalFee());
        }
    }
}
