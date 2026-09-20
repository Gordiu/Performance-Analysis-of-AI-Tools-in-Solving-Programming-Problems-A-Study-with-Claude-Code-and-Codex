import java.util.ArrayList;
import java.util.List;

public class Solution {
    public List<List<String>> solveNQueens(int n) {
        ChessBoard board = new ChessBoard(n);
        NQueensSolver solver = new NQueensSolver(board);
        return solver.solve();
    }

    /**
     * Represents the n x n chessboard and keeps track of which columns and
     * diagonals are currently attacked, so safety checks are O(1).
     */
    private static final class ChessBoard {
        private final int size;
        private final char[][] grid;
        private final boolean[] attackedColumns;
        private final boolean[] attackedAscendingDiagonals;
        private final boolean[] attackedDescendingDiagonals;

        ChessBoard(int size) {
            this.size = size;
            this.grid = new char[size][size];
            for (char[] row : grid) {
                java.util.Arrays.fill(row, '.');
            }
            this.attackedColumns = new boolean[size];
            this.attackedAscendingDiagonals = new boolean[2 * size - 1];
            this.attackedDescendingDiagonals = new boolean[2 * size - 1];
        }

        int getSize() {
            return size;
        }

        boolean isSafe(int row, int column) {
            int ascending = row + column;
            int descending = row - column + size - 1;
            return !attackedColumns[column]
                    && !attackedAscendingDiagonals[ascending]
                    && !attackedDescendingDiagonals[descending];
        }

        void placeQueen(int row, int column) {
            grid[row][column] = 'Q';
            attackedColumns[column] = true;
            attackedAscendingDiagonals[row + column] = true;
            attackedDescendingDiagonals[row - column + size - 1] = true;
        }

        void removeQueen(int row, int column) {
            grid[row][column] = '.';
            attackedColumns[column] = false;
            attackedAscendingDiagonals[row + column] = false;
            attackedDescendingDiagonals[row - column + size - 1] = false;
        }

        List<String> snapshot() {
            List<String> rows = new ArrayList<>(size);
            for (char[] row : grid) {
                rows.add(new String(row));
            }
            return rows;
        }
    }

    /**
     * Performs the backtracking search over a ChessBoard, placing one queen
     * per row and recording every complete, valid configuration found.
     */
    private static final class NQueensSolver {
        private final ChessBoard board;
        private final List<List<String>> solutions = new ArrayList<>();

        NQueensSolver(ChessBoard board) {
            this.board = board;
        }

        List<List<String>> solve() {
            backtrack(0);
            return solutions;
        }

        private void backtrack(int row) {
            if (row == board.getSize()) {
                solutions.add(board.snapshot());
                return;
            }

            for (int column = 0; column < board.getSize(); column++) {
                if (!board.isSafe(row, column)) {
                    continue;
                }
                board.placeQueen(row, column);
                backtrack(row + 1);
                board.removeQueen(row, column);
            }
        }
    }
}
