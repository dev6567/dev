import java.util.Scanner;

public class MenuProgram {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Say Hello");
            System.out.println("2. Show a Fun Fact");
            System.out.println("3. Display Current Year");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Hello there!");
                    break;
                case 2:
                    System.out.println("Fun Fact: Octopuses have three hearts!");
                    break;
                case 3:
                    System.out.println("Current Year: 2025");
                    break;
                case 4:
                    System.out.println("Exiting... Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 4);

        scanner.close();
    }
}