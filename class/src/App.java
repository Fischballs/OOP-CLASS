import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = scan.nextLine();

        int age = readIntSafe(scan, "Enter Age: ");

        double grade = readDoubleSafe(scan, "Enter Grade: ");

        System.out.print("Enter address: ");
        String address = scan.nextLine();

        int choice = 0;

        while (choice != 6) {

            System.out.println("\n====== MENU ======");
            System.out.println("1. Display Full Name");
            System.out.println("2. Display Full Name and Age");
            System.out.println("3. Display Full Name and Address");
            System.out.println("4. Display Full Name and Grade");
            System.out.println("5. Display All Details");
            System.out.println("6. Exit");
            System.out.println("==================");

            choice = readIntSafe(scan, "Choose a number (1-6): ");

            switch (choice) {
                case 1:
                    displayName(name);
                    
                    break;
                case 2:
                    displayNameAndAge(name, age);
                    pressEnterToContinue(scan);
                    break;
                case 3:
                    displayNameAndAddress(name, address);
                    pressEnterToContinue(scan);
                    break;
                case 4:
                    displayNameAndGrade(name, grade);
                    pressEnterToContinue(scan);
                    break;
                case 5:
                    displayAll(name, age, address, grade);
                    pressEnterToContinue(scan);
                    break;
                case 6:
                    System.out.println("👋 Exiting program...");
                    break;
                default:
                    System.out.println("❌ Invalid choice. Please select 1–6.");
            }
        }

        scan.close();
    }

    // ===== SAFE INPUT METHODS =====

    public static int readIntSafe(Scanner sc, String message) {
        while (true) {
            System.out.print(message);
            String input = sc.nextLine();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid input! Please enter a whole number.");
            }
        }
    }

    public static double readDoubleSafe(Scanner sc, String message) {
        while (true) {
            System.out.print(message);
            String input = sc.nextLine();

            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid input! Please enter a decimal number.");
            }
        }
    }

    // ===== DISPLAY METHODS =====

    public static void displayName(String name) {
        System.out.println("\nName: " + name);
    }

    public static void displayNameAndAge(String name, int age) {
        System.out.println("\nName: " + name + ", Age: " + age);
    }

    public static void displayNameAndAddress(String name, String address) {
        System.out.println("\nName: " + name + ", Address: " + address);
    }

    public static void displayNameAndGrade(String name, double grade) {
        System.out.println("\nName: " + name + ", Grade: " + grade);
    }

    public static void displayAll(String name, int age, String address, double grade) {
        System.out.println("\nName: " + name +
                           "\nAge: " + age +
                           "\nAddress: " + address +
                           "\nGrade: " + grade);
    }
    public static void pressEnterToContinue(Scanner sc) {
    System.out.print("\nPress ENTER to return to the menu...");
    sc.nextLine();
}

}
