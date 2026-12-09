import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public List<List<String>> solveNQueens(int n) {
        NQueensSolver solver = new NQueensSolver(n);
        return solver.solve();
    }
}

class Board {
    private final int size;
    private final int[] queenColumns;
    private final boolean[] usedColumns;
    private final boolean[] usedMainDiagonals;
    private final boolean[] usedAntiDiagonals;

    Board(int size) {
        this.size = size;
        this.queenColumns = new int[size];
        this.usedColumns = new boolean[size];
        this.usedMainDiagonals = new boolean[2 * size - 1];
        this.usedAntiDiagonals = new boolean[2 * size - 1];
    }

    int getSize() {
        return size;
    }

    boolean isSafe(int row, int col) {
        return !usedColumns[col]
                && !usedMainDiagonals[row - col + size - 1]
                && !usedAntiDiagonals[row + col];
    }

    void placeQueen(int row, int col) {
        queenColumns[row] = col;
        setOccupied(row, col, true);
    }

    void removeQueen(int row, int col) {
        setOccupied(row, col, false);
    }

    private void setOccupied(int row, int col, boolean value) {
        usedColumns[col] = value;
        usedMainDiagonals[row - col + size - 1] = value;
        usedAntiDiagonals[row + col] = value;
    }

    List<String> toStringList() {
        List<String> rows = new ArrayList<>(size);
        for (int row = 0; row < size; row++) {
            char[] line = new char[size];
            Arrays.fill(line, '.');
            line[queenColumns[row]] = 'Q';
            rows.add(new String(line));
        }
        return rows;
    }
}

class NQueensSolver {
    private final Board board;
    private final List<List<String>> solutions;

    NQueensSolver(int n) {
        this.board = new Board(n);
        this.solutions = new ArrayList<>();
    }

    List<List<String>> solve() {
        solutions.clear();
        backtrack(0);
        return solutions;
    }

    private void backtrack(int row) {
        if (row == board.getSize()) {
            solutions.add(board.toStringList());
            return;
        }
        for (int col = 0; col < board.getSize(); col++) {
            if (board.isSafe(row, col)) {
                board.placeQueen(row, col);
                backtrack(row + 1);
                board.removeQueen(row, col);
            }
        }
    }
}
