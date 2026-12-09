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
 * Tracks which columns and diagonals are attacked by the queens placed so far.
 */
class Board {
    private final int size;
    private final int[] queenColumnByRow;
    private final boolean[] usedColumns;
    private final boolean[] usedMainDiagonals;
    private final boolean[] usedAntiDiagonals;

    Board(int size) {
        this.size = size;
        this.queenColumnByRow = new int[size];
        this.usedColumns = new boolean[size];
        this.usedMainDiagonals = new boolean[2 * size - 1];
        this.usedAntiDiagonals = new boolean[2 * size - 1];
    }

    int getSize() {
        return size;
    }

    boolean isSafe(int row, int col) {
        return !usedColumns[col]
                && !usedMainDiagonals[mainDiagonalIndex(row, col)]
                && !usedAntiDiagonals[antiDiagonalIndex(row, col)];
    }

    void placeQueen(int row, int col) {
        setOccupied(row, col, true);
        queenColumnByRow[row] = col;
    }

    void removeQueen(int row, int col) {
        setOccupied(row, col, false);
    }

    List<String> render() {
        List<String> rows = new ArrayList<>(size);
        for (int row = 0; row < size; row++) {
            char[] line = new char[size];
            Arrays.fill(line, '.');
            line[queenColumnByRow[row]] = 'Q';
            rows.add(new String(line));
        }
        return rows;
    }

    private void setOccupied(int row, int col, boolean occupied) {
        usedColumns[col] = occupied;
        usedMainDiagonals[mainDiagonalIndex(row, col)] = occupied;
        usedAntiDiagonals[antiDiagonalIndex(row, col)] = occupied;
    }

    private int mainDiagonalIndex(int row, int col) {
        return row - col + size - 1;
    }

    private int antiDiagonalIndex(int row, int col) {
        return row + col;
    }
}

/**
 * Finds every valid placement using row-by-row backtracking.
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
            solutions.add(board.render());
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
