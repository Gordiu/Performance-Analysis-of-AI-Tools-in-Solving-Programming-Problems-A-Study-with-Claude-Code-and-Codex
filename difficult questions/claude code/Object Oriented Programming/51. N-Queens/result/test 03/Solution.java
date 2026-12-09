import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public List<List<String>> solveNQueens(int n) {
        NQueensSolver solver = new NQueensSolver(n);
        return solver.solve();
    }
}

/**
 * Represents the chessboard and tracks which columns and diagonals are attacked.
 */
class Board {
    private final int size;
    private final int[] queenColumns;
    private final boolean[] usedColumns;
    private final boolean[] usedDiagonals;
    private final boolean[] usedAntiDiagonals;

    Board(int size) {
        this.size = size;
        this.queenColumns = new int[size];
        this.usedColumns = new boolean[size];
        this.usedDiagonals = new boolean[2 * size - 1];
        this.usedAntiDiagonals = new boolean[2 * size - 1];
        Arrays.fill(queenColumns, -1);
    }

    int getSize() {
        return size;
    }

    boolean isSafe(int row, int col) {
        return !usedColumns[col]
                && !usedDiagonals[row - col + size - 1]
                && !usedAntiDiagonals[row + col];
    }

    void placeQueen(int row, int col) {
        setOccupied(row, col, true);
        queenColumns[row] = col;
    }

    void removeQueen(int row, int col) {
        setOccupied(row, col, false);
        queenColumns[row] = -1;
    }

    private void setOccupied(int row, int col, boolean occupied) {
        usedColumns[col] = occupied;
        usedDiagonals[row - col + size - 1] = occupied;
        usedAntiDiagonals[row + col] = occupied;
    }

    List<String> toRepresentation() {
        List<String> rows = new ArrayList<>(size);
        for (int row = 0; row < size; row++) {
            char[] line = new char[size];
            Arrays.fill(line, '.');
            line[queenColumns[row]] = 'Q';
            rows.add(new String(line));
        }
        return rows;
    }
}

/**
 * Finds all valid N-Queens configurations using backtracking.
 */
class NQueensSolver {
    private final Board board;
    private final List<List<String>> solutions;

    NQueensSolver(int n) {
        this.board = new Board(n);
        this.solutions = new ArrayList<>();
    }

    List<List<String>> solve() {
        placeFromRow(0);
        return solutions;
    }

    private void placeFromRow(int row) {
        if (row == board.getSize()) {
            solutions.add(board.toRepresentation());
            return;
        }
        for (int col = 0; col < board.getSize(); col++) {
            if (board.isSafe(row, col)) {
                board.placeQueen(row, col);
                placeFromRow(row + 1);
                board.removeQueen(row, col);
            }
        }
    }
}
