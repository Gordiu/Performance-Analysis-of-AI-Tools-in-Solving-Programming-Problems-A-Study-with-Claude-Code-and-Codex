import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public List<List<String>> solveNQueens(int n) {
        return new NQueensSolver(n).solve();
    }
}

/**
 * Bitmask-based record of the columns and diagonals attacked by placed queens.
 */
class Attacks {
    private final int columns;
    private final int diagonals;
    private final int antiDiagonals;

    Attacks(int columns, int diagonals, int antiDiagonals) {
        this.columns = columns;
        this.diagonals = diagonals;
        this.antiDiagonals = antiDiagonals;
    }

    int freePositions(int fullMask) {
        return fullMask & ~(columns | diagonals | antiDiagonals);
    }

    Attacks withQueenAt(int bit) {
        return new Attacks(
                columns | bit,
                (diagonals | bit) << 1,
                (antiDiagonals | bit) >> 1);
    }
}

/**
 * Chessboard that remembers the queen column of each row and renders itself.
 */
class Board {
    private final int size;
    private final int[] queenColumns;

    Board(int size) {
        this.size = size;
        this.queenColumns = new int[size];
    }

    void placeQueen(int row, int col) {
        queenColumns[row] = col;
    }

    List<String> render() {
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

/**
 * Solves the N-Queens puzzle by backtracking over rows.
 */
class NQueensSolver {
    private final int size;
    private final int fullMask;
    private final Board board;
    private final List<List<String>> solutions = new ArrayList<>();

    NQueensSolver(int size) {
        this.size = size;
        this.fullMask = (1 << size) - 1;
        this.board = new Board(size);
    }

    List<List<String>> solve() {
        placeRow(0, new Attacks(0, 0, 0));
        return solutions;
    }

    private void placeRow(int row, Attacks attacks) {
        if (row == size) {
            solutions.add(board.render());
            return;
        }
        int free = attacks.freePositions(fullMask);
        while (free != 0) {
            int bit = free & -free;
            free ^= bit;
            board.placeQueen(row, Integer.numberOfTrailingZeros(bit));
            placeRow(row + 1, attacks.withQueenAt(bit));
        }
    }
}
