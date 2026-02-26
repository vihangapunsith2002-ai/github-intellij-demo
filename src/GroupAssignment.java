import java.util.*;

public class GroupAssignment {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=================================");
            System.out.println("  CCS2300 DATA STRUCTURES & ALGORITHMS");
            System.out.println("         GROUP ASSIGNMENT");
            System.out.println("=================================");
            System.out.println("1. Module 1: Smart City Route Planner");
            System.out.println("2. Module 2: Data Sorter");
            System.out.println("3. Module 3: Algorithm Performance Analyzer");
            System.out.println("4. Exit");
            System.out.println("=================================");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    Module1 module1 = new Module1();
                    module1.run();
                    break;
                case 2:
                     Module2 module2 = new Module2();
                    module2.run();
                    break;
                case 3:
                    Module3 module3 = new Module3();
                    module3.run();
                    break;
                case 4:
                    System.out.println("Exiting program. Goodbye!");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}