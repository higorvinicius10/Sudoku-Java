import java.util.Arrays;

public class SudokuBoard {


    private int[][] board = {
            {5, 3, 0, 0, 7, 0, 0, 0, 0},
            {6, 0, 0, 1, 9, 5, 0, 0, 0},
            {0, 9, 8, 0, 0, 0, 0, 6, 0},
            {8, 0, 0, 0, 6, 0, 0, 0, 3},
            {4, 0, 0, 8, 0, 3, 0, 0, 1},
            {7, 0, 0, 0, 2, 0, 0, 0, 6},
            {0, 6, 0, 0, 0, 0, 2, 8, 0},
            {0, 0, 0, 4, 1, 9, 0, 0, 5},
            {0, 0, 0, 0, 8, 0, 0, 7, 9}
    };

    private boolean[][] fixed = new boolean[9][9];

    public SudokuBoard() {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                fixed[i][j] = board[i][j] != 0;
            }
        }
    }

    public void printBoard() {
        System.out.println("\n   0 1 2   3 4 5   6 7 8");
        for (int i = 0; i < 9; i++) {
            if (i % 3 == 0) System.out.println("  ---------------------");
            System.out.print(i + " | ");
            for (int j = 0; j < 9; j++) {
                if (j % 3 == 0 && j != 0) System.out.print("| ");
                System.out.print(board[i][j] == 0 ? ". " : board[i][j] + " ");
            }
            System.out.println("|");
        }
        System.out.println("  ---------------------");
    }

    public boolean isValidMove(int row, int col, int num) {
        if (fixed[row][col]) return false;

        for (int i = 0; i < 9; i++) {
            if (board[row][i] == num || board[i][col] == num) return false;
        }

        int boxRow = row / 3 * 3;
        int boxCol = col / 3 * 3;

        for (int i = boxRow; i < boxRow + 3; i++) {
            for (int j = boxCol; j < boxCol + 3; j++) {
                if (board[i][j] == num) return false;
            }
        }

        return true;
    }

    public void setNumber(int row, int col, int num) {
        board[row][col] = num;
    }

    public boolean isComplete() {
        for (int[] row : board) {
            for (int num : row) {
                if (num == 0) return false;
            }
        }
        return true;
    }
}
