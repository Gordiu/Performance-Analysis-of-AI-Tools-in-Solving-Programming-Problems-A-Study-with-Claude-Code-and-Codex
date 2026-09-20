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
            search(0);
            return solutions;
        }

        private void search(int row) {
            if (row == board.size()) {
                solutions.add(board.toRows());
                return;
            }

            for (int column = 0; column < board.size(); column++) {
                if (board.isUnderAttack(row, column)) {
                    continue;
                }

                board.placeQueen(row, column);
                search(row + 1);
                board.removeQueen(row, column);
            }
        }
    }

    private static final class Board {
        private final int size;
        private final char[][] cells;
        private final AttackMap attackMap;

        private Board(int size) {
            this.size = size;
            this.cells = new char[size][size];
            this.attackMap = new AttackMap(size);

            for (char[] row : cells) {
                Arrays.fill(row, '.');
            }
        }

        private int size() {
            return size;
        }

        private boolean isUnderAttack(int row, int column) {
            return attackMap.isOccupied(row, column);
        }

        private void placeQueen(int row, int column) {
            cells[row][column] = 'Q';
            attackMap.setOccupied(row, column, true);
        }

        private void removeQueen(int row, int column) {
            cells[row][column] = '.';
            attackMap.setOccupied(row, column, false);
        }

        private List<String> toRows() {
            List<String> rows = new ArrayList<>(size);
            for (char[] row : cells) {
                rows.add(new String(row));
            }
            return rows;
        }
    }

    private static final class AttackMap {
        private final int diagonalOffset;
        private final boolean[] columns;
        private final boolean[] mainDiagonals;
        private final boolean[] antiDiagonals;

        private AttackMap(int size) {
            this.diagonalOffset = size - 1;
            this.columns = new boolean[size];
            this.mainDiagonals = new boolean[2 * size - 1];
            this.antiDiagonals = new boolean[2 * size - 1];
        }

        private boolean isOccupied(int row, int column) {
            return columns[column]
                    || mainDiagonals[mainDiagonal(row, column)]
                    || antiDiagonals[antiDiagonal(row, column)];
        }

        private void setOccupied(int row, int column, boolean occupied) {
            columns[column] = occupied;
            mainDiagonals[mainDiagonal(row, column)] = occupied;
            antiDiagonals[antiDiagonal(row, column)] = occupied;
        }

        private int mainDiagonal(int row, int column) {
            return row - column + diagonalOffset;
        }

        private int antiDiagonal(int row, int column) {
            return row + column;
        }
    }
}
