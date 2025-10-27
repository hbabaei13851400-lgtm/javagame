import java.util.Scanner;

public class CardGame {
    private GameBoard board;
    private int moves;
    private long startTime;
    private long endTime;
    private Scanner scanner;
    
    public CardGame(int gridSize) {
        this.board = new GameBoard(gridSize);
        this.moves = 0;
        this.scanner = new Scanner(System.in);
    }
    
    public void play() {
        startTime = System.currentTimeMillis();
        System.out.println("\nGame Started! Match all pairs to win!");
        
        while (!board.isGameComplete()) {
            board.display();
            
            // Get first card selection
            int[] firstCard = getCardSelection("Select first card (row col): ");
            board.revealCard(firstCard[0], firstCard[1]);
            board.display();
            
            // Get second card selection
            int[] secondCard = getCardSelection("Select second card (row col): ");
            
            // Check if player selected the same card twice
            if (firstCard[0] == secondCard[0] && firstCard[1] == secondCard[1]) {
                System.out.println("You selected the same card! Please choose different cards.");
                board.hideCard(firstCard[0], firstCard[1]);
                continue;
            }
            
            board.revealCard(secondCard[0], secondCard[1]);
            board.display();
            
            // Check if cards match
            if (board.doCardsMatch(firstCard[0], firstCard[1], secondCard[0], secondCard[1])) {
                System.out.println("Match found! Well done!");
                board.setMatched(firstCard[0], firstCard[1]);
                board.setMatched(secondCard[0], secondCard[1]);
            } else {
                System.out.println("No match! Try again.");
                board.hideCard(firstCard[0], firstCard[1]);
                board.hideCard(secondCard[0], secondCard[1]);
            }
            
            moves++;
            System.out.println("Moves: " + moves);
        }
        
        endGame();
    }
    
    private int[] getCardSelection(String message) {
        while (true) {
            System.out.print(message);
            int row = scanner.nextInt();
            int col = scanner.nextInt();
            
            if (board.isValidPosition(row, col)) {
                if (!board.isCardRevealed(row, col) && !board.isCardMatched(row, col)) {
                    return new int[]{row, col};
                } else {
                    System.out.println("This card is already revealed or matched! Choose another one.");
                }
            } else {
                System.out.println("Invalid position! Please enter valid row and column numbers.");
            }
        }
    }
    
    private void endGame() {
        endTime = System.currentTimeMillis();
        long timeTaken = (endTime - startTime) / 1000;
        
        System.out.println("\n🎉 Congratulations! You won! 🎉");
        board.display();
        System.out.println("Total moves: " + moves);
        System.out.println("Time taken: " + timeTaken + " seconds");
    }
}