import java.util.Scanner;

/**
 * TicTacToe
 * UC3 reads a slot number (1–9) entered by the user.
 * UC4 converts that slot into corresponding row and column indices.
 */
public class TicTacToe {

    public static void main(String[] args) {
        int slot = getUserSlot(); // UC3: read input
        System.out.println("Slot entered: " + slot);

        // UC4: convert slot into row & column
        int row = getRowFromSlot(slot);
        int col = getColFromSlot(slot);

        System.out.println("Row: " + row);
        System.out.println("Column: " + col);
    }

    /**
     * Reads an integer slot value from the user.
     * Input: Scanner object
     * Output: Slot number (1–9)
     */
    static int getUserSlot() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a slot number (1-9): ");
        return scanner.nextInt();
    }

    /**
     * Converts slot number into row index using zero-based indexing.
     * Input: Slot number (1–9)
     * Output: Row index (0–2)
     */
    static int getRowFromSlot(int slot) {
        return (slot - 1) / 3;
    }

    /**
     * Converts slot number into column index using modulo operation.
     * Input: Slot number (1–9)
     * Output: Column index (0–2)
     */
    static int getColFromSlot(int slot) {
        return (slot - 1) % 3;
    }
}