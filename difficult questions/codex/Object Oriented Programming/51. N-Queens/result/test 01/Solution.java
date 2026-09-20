import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Solution {
    public List<List<String>> solveNQueens(int n) {
        return new NQueensSolver(n).solve();
    }

    private static final class NQueensSolver {
        private final int size;
        private final char[][] board;
        private final boolean[] columns;
        private final boolean[] descendingDiagonals;
        private final boolean[] ascendingDiagonals;
        private final List<List<String>> solutions = new ArrayList<>();

        private NQueensSolver(int size) {
            this.size = size;
            board = new char[size][size];
            for (char[] row : board) {
                Arrays.fill(row, '.');
            }
            columns = new boolean[size];
            descendingDiagonals = new boolean[2 * size - 1];
            ascendingDiagonals = new boolean[2 * size - 1];
        }

        private List<List<String>> solve() {
            placeQueens(0);
            return solutions;
        }

        private void placeQueens(int row) {
            if (row == size) {
                List<String> snapshot = new ArrayList<>(size);
                for (char[] boardRow : board) {
                    snapshot.add(new String(boardRow));
                }
                solutions.add(snapshot);
                return;
            }

            for (int column = 0; column < size; column++) {
                int descending = row - column + size - 1;
                int ascending = row + column;
                if (columns[column] || descendingDiagonals[descending]
                        || ascendingDiagonals[ascending]) {
                    continue;
                }

                board[row][column] = 'Q';
                columns[column] = true;
                descendingDiagonals[descending] = true;
                ascendingDiagonals[ascending] = true;

                placeQueens(row + 1);

                // Restore the board and occupied lines for the next candidate.
                board[row][column] = '.';
                columns[column] = false;
                descendingDiagonals[descending] = false;
                ascendingDiagonals[ascending] = false;
            }
        }
    }
}
