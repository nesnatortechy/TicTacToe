import java.util.Random;
import java.util.Scanner;

/**
 * TicTacToe
 * UC1–UC7 combined:
 * - UC1: Initialize and display empty board
 * - UC2: Random toss to decide first player and assign symbols
 * - UC3: Read user slot input
 * - UC4: Convert slot to row/column indices
 * - UC5: Validate move (bounds + emptiness)
 * - UC6: Place move on the board
 * - UC7: Computer makes a random valid move
 */
public class TicTacToe {

    static char[][] board = new char[3][3];
    static boolean isHumanTurn;
    static char humanSymbol;
    static char computerSymbol;

    public static void main(String[] args) {
        // UC1: Initialize and display board
        initializeBoard();
        printBoard();

        // UC2: Toss and assign symbols
        tossAndAssignSymbols();
        displayTossResult();

        // UC3: Human move
        int slot = getUserSlot();
        System.out.println("Slot entered: " + slot);

        // UC4: Convert slot to row/column
        int row = getRowFromSlot(slot);
        int col = getColFromSlot(slot);
        System.out.println("Row: " + row + ", Column: " + col);

        // UC5: Validate move
        if (isValidMove(row, col)) {
            // UC6: Place move
            placeMove(row, col, humanSymbol);
            System.out.println("Human move placed!");
        } else {
            System.out.println("Invalid move!");
        }

        printBoard();

        // UC7: Computer move
        computerMove();
        System.out.println("Computer move placed!");
        printBoard();
    }

    // UC1: Initialize board
    static void initializeBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '-';
            }
        }
    }

    // UC1: Print board
    static void printBoard() {
        System.out.println("-----------");
        for (int i = 0; i < 3; i++) {
            System.out.print("| ");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " | ");
            }
            System.out.println();
            System.out.println("-----------");
        }
    }

    // UC2: Toss and assign symbols
    static void tossAndAssignSymbols() {
        Random random = new Random();
        int toss = random.nextInt(2);
        if (toss == 0) {
            isHumanTurn = true;
            humanSymbol = 'X';
            computerSymbol = 'O';
        } else {
            isHumanTurn = false;
            humanSymbol = 'O';
            computerSymbol = 'X';
        }
    }

    // UC2: Display toss result
    static void displayTossResult() {
        if (isHumanTurn) {
            System.out.println("Human won the toss and will play first.");
        } else {
            System.out.println("Computer won the toss and will play first.");
        }
        System.out.println("Human symbol: " + humanSymbol);
        System.out.println("Computer symbol: " + computerSymbol);
    }

    // UC3: Read user slot
    static int getUserSlot() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a slot number (1-9): ");
        return scanner.nextInt();
    }

    // UC4: Convert slot to row
    static int getRowFromSlot(int slot) {
        return (slot - 1) / 3;
    }

    // UC4: Convert slot to column
    static int getColFromSlot(int slot) {
        return (slot - 1) % 3;
    }

    // UC5: Validate move
    static boolean isValidMove(int row, int col) {
        if (row < 0 || row > 2 || col < 0 || col > 2) {
            return false;
        }
        return board[row][col] == '-';
    }

    // UC6: Place move
    static void placeMove(int row, int col, char symbol) {
        board[row][col] = symbol;
    }

    // UC7: Computer move
    static void computerMove() {
        Random random = new Random();
        int slot, row, col;

        while (true) {
            slot = random.nextInt(9) + 1; // 1–9
            row = getRowFromSlot(slot);
            col = getColFromSlot(slot);

            if (isValidMove(row, col)) {
                placeMove(row, col, computerSymbol);
                break;
            }
        }
    }
}