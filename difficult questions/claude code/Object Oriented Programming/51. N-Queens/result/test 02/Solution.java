import java.util.ArrayList;
import java.util.List;

public class Solution {
    public List<List<String>> solveNQueens(int n) {
        return new NQueensSolver(n).solve();
    }

    /**
     * Tracks which columns and diagonals are occupied by queens.
     */
    private static class AttackTracker {
        private final int size;
        private final boolean[] columns;
        private final boolean[] diagonals;
        private final boolean[] antiDiagonals;

        AttackTracker(int size) {
            this.size = size;
            this.columns = new boolean[size];
            this.diagonals = new boolean[2 * size - 1];
            this.antiDiagonals = new boolean[2 * size - 1];
        }

        boolean isFree(int row, int col) {
            return !columns[col]
                    && !diagonals[row - col + size - 1]
                    && !antiDiagonals[row + col];
        }

        void mark(int row, int col, boolean occupied) {
            columns[col] = occupied;
            diagonals[row - col + size - 1] = occupied;
            antiDiagonals[row + col] = occupied;
        }
    }

    /**
     * Stores the queen column chosen for each row and renders it as a board.
     */
    private static class Board {
        private final int size;
        private final int[] queenColumnByRow;

        Board(int size) {
            this.size = size;
            this.queenColumnByRow = new int[size];
        }

        void place(int row, int col) {
            queenColumnByRow[row] = col;
        }

        List<String> render() {
            List<String> rows = new ArrayList<>(size);
            for (int row = 0; row < size; row++) {
                char[] line = new char[size];
                java.util.Arrays.fill(line, '.');
                line[queenColumnByRow[row]] = 'Q';
                rows.add(new String(line));
            }
            return rows;
        }
    }

    /**
     * Backtracking search that places one queen per row.
     */
    private static class NQueensSolver {
        private final int size;
        private final Board board;
        private final AttackTracker tracker;
        private final List<List<String>> solutions = new ArrayList<>();

        NQueensSolver(int size) {
            this.size = size;
            this.board = new Board(size);
            this.tracker = new AttackTracker(size);
        }

        List<List<String>> solve() {
            placeQueens(0);
            return solutions;
        }

        private void placeQueens(int row) {
            if (row == size) {
                solutions.add(board.render());
                return;
            }
            for (int col = 0; col < size; col++) {
                if (!tracker.isFree(row, col)) {
                    continue;
                }
                tracker.mark(row, col, true);
                board.place(row, col);
                placeQueens(row + 1);
                tracker.mark(row, col, false);
            }
        }
    }
}
