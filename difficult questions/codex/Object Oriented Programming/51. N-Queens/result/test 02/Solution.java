import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Solution {
    public List<List<String>> solveNQueens(int n) {
        return new NQueens(n).findAllSolutions();
    }

    private static final class NQueens {
        private final Chessboard board;
        private final List<List<String>> solutions;

        private NQueens(int size) {
            this.board = new Chessboard(size);
            this.solutions = new ArrayList<>();
        }

        private List<List<String>> findAllSolutions() {
            placeQueenInRow(0);
            return solutions;
        }

        private void placeQueenInRow(int row) {
            if (row == board.size()) {
                solutions.add(board.snapshot());
                return;
            }

            for (int column = 0; column < board.size(); column++) {
                if (!board.canPlace(row, column)) {
                    continue;
                }

                board.place(row, column);
                placeQueenInRow(row + 1);
                board.remove(row, column);
            }
        }
    }

    private static final class Chessboard {
        private final int size;
        private final char[][] squares;
        private final boolean[] occupiedColumns;
        private final boolean[] occupiedMainDiagonals;
        private final boolean[] occupiedAntiDiagonals;

        private Chessboard(int size) {
            this.size = size;
            this.squares = new char[size][size];
            this.occupiedColumns = new boolean[size];
            this.occupiedMainDiagonals = new boolean[2 * size - 1];
            this.occupiedAntiDiagonals = new boolean[2 * size - 1];

            for (char[] row : squares) {
                Arrays.fill(row, '.');
            }
        }

        private int size() {
            return size;
        }

        private boolean canPlace(int row, int column) {
            return !occupiedColumns[column]
                    && !occupiedMainDiagonals[mainDiagonal(row, column)]
                    && !occupiedAntiDiagonals[antiDiagonal(row, column)];
        }

        private void place(int row, int column) {
            squares[row][column] = 'Q';
            setOccupied(row, column, true);
        }

        private void remove(int row, int column) {
            squares[row][column] = '.';
            setOccupied(row, column, false);
        }

        private void setOccupied(int row, int column, boolean occupied) {
            occupiedColumns[column] = occupied;
            occupiedMainDiagonals[mainDiagonal(row, column)] = occupied;
            occupiedAntiDiagonals[antiDiagonal(row, column)] = occupied;
        }

        private int mainDiagonal(int row, int column) {
            return row - column + size - 1;
        }

        private int antiDiagonal(int row, int column) {
            return row + column;
        }

        private List<String> snapshot() {
            List<String> configuration = new ArrayList<>(size);
            for (char[] row : squares) {
                configuration.add(new String(row));
            }
            return configuration;
        }
    }
}
