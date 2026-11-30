import java.util.Scanner;

public class Q07_AccessPermission {

    interface AccessControl {
        String getRole();

        int getAccessLevel();

        boolean canAccess(int requiredLevel);
    }

    static class Developer implements AccessControl {
        private static final int ACCESS_LEVEL = 1;

        @Override
        public String getRole() {
            return "Developer";
        }

        @Override
        public int getAccessLevel() {
            return ACCESS_LEVEL;
        }

        @Override
        public boolean canAccess(int requiredLevel) {
            return ACCESS_LEVEL >= requiredLevel;
        }
    }

    static class Manager implements AccessControl {
        private static final int ACCESS_LEVEL = 2;

        @Override
        public String getRole() {
            return "Manager";
        }

        @Override
        public int getAccessLevel() {
            return ACCESS_LEVEL;
        }

        @Override
        public boolean canAccess(int requiredLevel) {
            return ACCESS_LEVEL >= requiredLevel;
        }
    }

    static class Administrator implements AccessControl {
        private static final int ACCESS_LEVEL = 3;

        @Override
        public String getRole() {
            return "Administrator";
        }

        @Override
        public int getAccessLevel() {
            return ACCESS_LEVEL;
        }

        @Override
        public boolean canAccess(int requiredLevel) {
            return ACCESS_LEVEL >= requiredLevel;
        }
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            int roleType = input.nextInt();
            int requiredLevel = input.nextInt();

            AccessControl employee;

            switch (roleType) {
                case 1:
                    employee = new Developer();
                    break;
                case 2:
                    employee = new Manager();
                    break;
                case 3:
                    employee = new Administrator();
                    break;
                default:
                    System.out.println("Invalid role type");
                    return;
            }

            System.out.println("Role: " + employee.getRole());
            System.out.println("Access Level: " + employee.getAccessLevel());
            System.out.println("Can Access: " + employee.canAccess(requiredLevel));
        }
    }
}
