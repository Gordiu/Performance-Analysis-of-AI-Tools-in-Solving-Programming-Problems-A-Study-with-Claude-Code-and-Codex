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
 * Represents the chessboard and tracks which columns and diagonals are under attack.
 */
class Board {
    private final int size;
    private final int[] queenColumnByRow;
    private final boolean[] columns;
    private final boolean[] mainDiagonals;
    private final boolean[] antiDiagonals;

    Board(int size) {
        this.size = size;
        this.queenColumnByRow = new int[size];
        this.columns = new boolean[size];
        this.mainDiagonals = new boolean[2 * size - 1];
        this.antiDiagonals = new boolean[2 * size - 1];
        Arrays.fill(queenColumnByRow, -1);
    }

    int getSize() {
        return size;
    }

    boolean isSafe(int row, int col) {
        return !columns[col]
                && !mainDiagonals[row - col + size - 1]
                && !antiDiagonals[row + col];
    }

    void placeQueen(int row, int col) {
        setOccupied(row, col, true);
        queenColumnByRow[row] = col;
    }

    void removeQueen(int row, int col) {
        setOccupied(row, col, false);
        queenColumnByRow[row] = -1;
    }

    private void setOccupied(int row, int col, boolean occupied) {
        columns[col] = occupied;
        mainDiagonals[row - col + size - 1] = occupied;
        antiDiagonals[row + col] = occupied;
    }

    List<String> toRepresentation() {
        List<String> rows = new ArrayList<>(size);
        for (int row = 0; row < size; row++) {
            char[] line = new char[size];
            Arrays.fill(line, '.');
            line[queenColumnByRow[row]] = 'Q';
            rows.add(new String(line));
        }
        return rows;
    }
}

/**
 * Finds all valid queen placements using backtracking, one row at a time.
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
