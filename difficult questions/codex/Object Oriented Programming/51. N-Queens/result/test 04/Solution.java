import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Solution {
    public List<List<String>> solveNQueens(int n) {
        return new NQueensPuzzle(n).solve();
    }

    private static final class NQueensPuzzle {
        private final ChessBoard board;
        private final List<List<String>> solutions;

        private NQueensPuzzle(int size) {
            this.board = new ChessBoard(size);
            this.solutions = new ArrayList<>();
        }

        private List<List<String>> solve() {
            placeQueen(0);
            return solutions;
        }

        private void placeQueen(int row) {
            if (row == board.getSize()) {
                solutions.add(board.createSnapshot());
                return;
            }

            for (int column = 0; column < board.getSize(); column++) {
                if (board.canPlaceQueen(row, column)) {
                    board.placeQueen(row, column);
                    placeQueen(row + 1);
                    board.removeQueen(row, column);
                }
            }
        }
    }

    private static final class ChessBoard {
        private final int size;
        private final char[][] squares;
        private final boolean[] usedColumns;
        private final boolean[] usedMainDiagonals;
        private final boolean[] usedSecondaryDiagonals;

        private ChessBoard(int size) {
            this.size = size;
            this.squares = new char[size][size];
            this.usedColumns = new boolean[size];
            this.usedMainDiagonals = new boolean[2 * size - 1];
            this.usedSecondaryDiagonals = new boolean[2 * size - 1];

            for (char[] row : squares) {
                Arrays.fill(row, '.');
            }
        }

        private int getSize() {
            return size;
        }

        private boolean canPlaceQueen(int row, int column) {
            return !usedColumns[column]
                    && !usedMainDiagonals[mainDiagonalIndex(row, column)]
                    && !usedSecondaryDiagonals[secondaryDiagonalIndex(row, column)];
        }

        private void placeQueen(int row, int column) {
            squares[row][column] = 'Q';
            updateAttackedLines(row, column, true);
        }

        private void removeQueen(int row, int column) {
            squares[row][column] = '.';
            updateAttackedLines(row, column, false);
        }

        private void updateAttackedLines(int row, int column, boolean occupied) {
            usedColumns[column] = occupied;
            usedMainDiagonals[mainDiagonalIndex(row, column)] = occupied;
            usedSecondaryDiagonals[secondaryDiagonalIndex(row, column)] = occupied;
        }

        private int mainDiagonalIndex(int row, int column) {
            return row - column + size - 1;
        }

        private int secondaryDiagonalIndex(int row, int column) {
            return row + column;
        }

        private List<String> createSnapshot() {
            List<String> snapshot = new ArrayList<>(size);
            for (char[] row : squares) {
                snapshot.add(new String(row));
            }
            return snapshot;
        }
    }
}
