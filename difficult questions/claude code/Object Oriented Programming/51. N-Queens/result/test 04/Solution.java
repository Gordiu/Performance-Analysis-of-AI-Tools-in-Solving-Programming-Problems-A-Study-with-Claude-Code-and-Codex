import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<String>> solveNQueens(int n) {
        NQueensSolver solver = new NQueensSolver(n);
        return solver.solve();
    }
}

/**
 * Tracks which columns and diagonals are already attacked by placed queens.
 */
class AttackTracker {
    private final boolean[] columns;
    private final boolean[] diagonals;
    private final boolean[] antiDiagonals;
    private final int size;

    AttackTracker(int size) {
        this.size = size;
        this.columns = new boolean[size];
        this.diagonals = new boolean[2 * size - 1];
        this.antiDiagonals = new boolean[2 * size - 1];
    }

    boolean isSafe(int row, int col) {
        return !columns[col]
                && !diagonals[row - col + size - 1]
                && !antiDiagonals[row + col];
    }

    void place(int row, int col) {
        mark(row, col, true);
    }

    void remove(int row, int col) {
        mark(row, col, false);
    }

    private void mark(int row, int col, boolean value) {
        columns[col] = value;
        diagonals[row - col + size - 1] = value;
        antiDiagonals[row + col] = value;
    }
}

/**
 * Represents the chessboard, storing the queen column for each row.
 */
class Board {
    private final int size;
    private final int[] queenColumns;

    Board(int size) {
        this.size = size;
        this.queenColumns = new int[size];
    }

    void setQueen(int row, int col) {
        queenColumns[row] = col;
    }

    List<String> render() {
        List<String> rows = new ArrayList<>(size);
        for (int row = 0; row < size; row++) {
            char[] line = new char[size];
            java.util.Arrays.fill(line, '.');
            line[queenColumns[row]] = 'Q';
            rows.add(new String(line));
        }
        return rows;
    }
}

/**
 * Solves the N-Queens puzzle using backtracking.
 */
class NQueensSolver {
    private final int size;
    private final Board board;
    private final AttackTracker tracker;
    private final List<List<String>> solutions;

    NQueensSolver(int size) {
        this.size = size;
        this.board = new Board(size);
        this.tracker = new AttackTracker(size);
        this.solutions = new ArrayList<>();
    }

    List<List<String>> solve() {
        backtrack(0);
        return solutions;
    }

    private void backtrack(int row) {
        if (row == size) {
            solutions.add(board.render());
            return;
        }
        for (int col = 0; col < size; col++) {
            if (!tracker.isSafe(row, col)) {
                continue;
            }
            tracker.place(row, col);
            board.setQueen(row, col);
            backtrack(row + 1);
            tracker.remove(row, col);
        }
    }
}
