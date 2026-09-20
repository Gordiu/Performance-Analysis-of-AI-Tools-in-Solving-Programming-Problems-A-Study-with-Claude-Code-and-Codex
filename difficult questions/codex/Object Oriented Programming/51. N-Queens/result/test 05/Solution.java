import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Solution {
    public List<List<String>> solveNQueens(int n) {
        return new NQueensSolver(new Board(n)).solve();
    }

    private static final class NQueensSolver {
        private final Board board;
        private final List<List<String>> solutions = new ArrayList<>();

        private NQueensSolver(Board board) {
            this.board = board;
        }

        private List<List<String>> solve() {
            searchFromRow(0);
            return solutions;
        }

        private void searchFromRow(int row) {
            if (row == board.size()) {
                solutions.add(board.snapshot());
                return;
            }

            for (int column = 0; column < board.size(); column++) {
                if (!board.canPlace(row, column)) {
                    continue;
                }

                board.place(row, column);
                searchFromRow(row + 1);
                board.remove(row, column);
            }
        }
    }

    private static final class Board {
        private final int size;
        private final char[][] cells;
        private final boolean[] occupiedColumns;
        private final boolean[] occupiedDescendingDiagonals;
        private final boolean[] occupiedAscendingDiagonals;

        private Board(int size) {
            this.size = size;
            this.cells = new char[size][size];
            this.occupiedColumns = new boolean[size];
            this.occupiedDescendingDiagonals = new boolean[2 * size - 1];
            this.occupiedAscendingDiagonals = new boolean[2 * size - 1];

            for (char[] row : cells) {
                Arrays.fill(row, '.');
            }
        }

        private int size() {
            return size;
        }

        private boolean canPlace(int row, int column) {
            return !occupiedColumns[column]
                    && !occupiedDescendingDiagonals[descendingDiagonal(row, column)]
                    && !occupiedAscendingDiagonals[ascendingDiagonal(row, column)];
        }

        private void place(int row, int column) {
            cells[row][column] = 'Q';
            setOccupied(row, column, true);
        }

        private void remove(int row, int column) {
            cells[row][column] = '.';
            setOccupied(row, column, false);
        }

        private void setOccupied(int row, int column, boolean occupied) {
            occupiedColumns[column] = occupied;
            occupiedDescendingDiagonals[descendingDiagonal(row, column)] = occupied;
            occupiedAscendingDiagonals[ascendingDiagonal(row, column)] = occupied;
        }

        private int descendingDiagonal(int row, int column) {
            return row - column + size - 1;
        }

        private int ascendingDiagonal(int row, int column) {
            return row + column;
        }

        private List<String> snapshot() {
            List<String> configuration = new ArrayList<>(size);
            for (char[] row : cells) {
                configuration.add(new String(row));
            }
            return configuration;
        }
    }
}
