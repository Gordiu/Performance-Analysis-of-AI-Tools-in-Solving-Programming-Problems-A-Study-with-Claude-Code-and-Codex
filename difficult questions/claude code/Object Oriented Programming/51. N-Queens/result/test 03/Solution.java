import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public List<List<String>> solveNQueens(int n) {
        return new NQueensSolver(new ChessBoard(n)).solve();
    }
}

/**
 * Chessboard that keeps the queens placed so far and knows which squares are under attack.
 */
class ChessBoard {
    private final int size;
    private final int[] queenColumns;
    private final boolean[] usedColumns;
    private final boolean[] usedDiagonals;
    private final boolean[] usedAntiDiagonals;

    ChessBoard(int size) {
        this.size = size;
        this.queenColumns = new int[size];
        this.usedColumns = new boolean[size];
        this.usedDiagonals = new boolean[2 * size - 1];
        this.usedAntiDiagonals = new boolean[2 * size - 1];
    }

    int getSize() {
        return size;
    }

    boolean canPlaceQueen(int row, int col) {
        return !usedColumns[col]
                && !usedDiagonals[diagonalIndex(row, col)]
                && !usedAntiDiagonals[row + col];
    }

    void placeQueen(int row, int col) {
        queenColumns[row] = col;
        setOccupied(row, col, true);
    }

    void removeQueen(int row) {
        setOccupied(row, queenColumns[row], false);
    }

    List<String> snapshot() {
        List<String> rows = new ArrayList<>(size);
        for (int row = 0; row < size; row++) {
            char[] line = new char[size];
            Arrays.fill(line, '.');
            line[queenColumns[row]] = 'Q';
            rows.add(new String(line));
        }
        return rows;
    }

    private void setOccupied(int row, int col, boolean value) {
        usedColumns[col] = value;
        usedDiagonals[diagonalIndex(row, col)] = value;
        usedAntiDiagonals[row + col] = value;
    }

    private int diagonalIndex(int row, int col) {
        return row - col + size - 1;
    }
}

/**
 * Backtracking search that places one queen per row and collects every complete board.
 */
class NQueensSolver {
    private final ChessBoard board;
    private final List<List<String>> solutions = new ArrayList<>();

    NQueensSolver(ChessBoard board) {
        this.board = board;
    }

    List<List<String>> solve() {
        search(0);
        return solutions;
    }

    private void search(int row) {
        if (row == board.getSize()) {
            solutions.add(board.snapshot());
            return;
        }
        for (int col = 0; col < board.getSize(); col++) {
            if (board.canPlaceQueen(row, col)) {
                board.placeQueen(row, col);
                search(row + 1);
                board.removeQueen(row);
            }
        }
    }
}
