import java.util.Random;
import java.util.Collections;
import java.util.ArrayList;

public class GameBoard {
    private int[][] cards;
    private boolean[][] revealed;
    private boolean[][] matched;
    private int gridSize;
    private static final char HIDDEN_SYMBOL = '*';
    
    public GameBoard(int gridSize) {
        this.gridSize = gridSize;
        this.cards = new int[gridSize][gridSize];
        this.revealed = new boolean[gridSize][gridSize];
        this.matched = new boolean[gridSize][gridSize];
        initializeBoard();
    }
    
    private void initializeBoard() {
        ArrayList<Integer> cardValues = new ArrayList<>();
        int totalPairs = (gridSize * gridSize) / 2;
        
        // Generate pairs of numbers
        for (int i = 1; i <= totalPairs; i++) {
            cardValues.add(i);
            cardValues.add(i);
        }
        
        // Shuffle the cards
        Collections.shuffle(cardValues);
        
        // Fill the board with shuffled cards
        int index = 0;
        for (int i = 0; i < gridSize; i++) {
            for (int j = 0; j < gridSize; j++) {
                cards[i][j] = cardValues.get(index++);
                revealed[i][j] = false;
                matched[i][j] = false;
            }
        }
    }
    
    public void display() {
        System.out.println("\nCurrent Board:");
        System.out.print("   ");
        for (int j = 0; j < gridSize; j++) {
            System.out.print(j + " ");
        }
        System.out.println();
        
        for (int i = 0; i < gridSize; i++) {
            System.out.print(i + "  ");
            for (int j = 0; j < gridSize; j++) {
                if (matched[i][j]) {
                    System.out.print(cards[i][j] + " ");
                } else if (revealed[i][j]) {
                    System.out.print(cards[i][j] + " ");
                } else {
                    System.out.print(HIDDEN_SYMBOL + " ");
                }
            }
            System.out.println();
        }
    }
    
    public void revealCard(int row, int col) {
        if (isValidPosition(row, col)) {
            revealed[row][col] = true;
        }
    }
    
    public void hideCard(int row, int col) {
        if (isValidPosition(row, col)) {
            revealed[row][col] = false;
        }
    }
    
    public void setMatched(int row, int col) {
        if (isValidPosition(row, col)) {
            matched[row][col] = true;
        }
    }
    
    public boolean doCardsMatch(int row1, int col1, int row2, int col2) {
        return cards[row1][col1] == cards[row2][col2];
    }
    
    public boolean isCardRevealed(int row, int col) {
        return isValidPosition(row, col) && revealed[row][col];
    }
    
    public boolean isCardMatched(int row, int col) {
        return isValidPosition(row, col) && matched[row][col];
    }
    
    public boolean isValidPosition(int row, int col) {
        return row >= 0 && row < gridSize && col >= 0 && col < gridSize;
    }
    
    public boolean isGameComplete() {
        for (int i = 0; i < gridSize; i++) {
            for (int j = 0; j < gridSize; j++) {
                if (!matched[i][j]) {
                    return false;
                }
            }
        }
        return true;
    }
    
    public int getGridSize() {
        return gridSize;
    }
}