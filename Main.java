import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CardGame game = null;
        
        while (true) {
            printMenu();
            int choice = getIntInput(scanner, "Enter your choice: ");
            
            switch (choice) {
                case 1:
                    int gridSize = getIntInput(scanner, "Enter grid size (even number): ");
                    while (gridSize % 2 != 0) {
                        System.out.println("Grid size must be even!");
                        gridSize = getIntInput(scanner, "Enter grid size (even number): ");
                    }
                    game = new CardGame(gridSize);
                    game.play();
                    break;
                case 2:
                    System.out.println("Thank you for playing!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
    
    private static void printMenu() {
        System.out.println("\n=== Card Matching Game ===");
        System.out.println("1. Start New Game");
        System.out.println("2. Exit");
    }
    
    private static int getIntInput(Scanner scanner, String message) {
        System.out.print(message);
        while (!scanner.hasNextInt()) {
            System.out.println("Please enter a valid number!");
            scanner.next();
            System.out.print(message);
        }
        return scanner.nextInt();
    }
}
