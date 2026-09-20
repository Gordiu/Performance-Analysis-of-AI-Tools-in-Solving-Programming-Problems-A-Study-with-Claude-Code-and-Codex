def solve_n_queens(n):
    """Return all valid arrangements of n queens on an n x n board."""
    solutions = []
    queen_columns = [-1] * n
    used_columns = [False] * n
    used_main_diagonals = [False] * (2 * n - 1)
    used_anti_diagonals = [False] * (2 * n - 1)

    def place_queen(row):
        if row == n:
            board = []
            for column in queen_columns:
                board.append("." * column + "Q" + "." * (n - column - 1))
            solutions.append(board)
            return

        for column in range(n):
            main_diagonal = row - column + n - 1
            anti_diagonal = row + column

            if (
                used_columns[column]
                or used_main_diagonals[main_diagonal]
                or used_anti_diagonals[anti_diagonal]
            ):
                continue

            queen_columns[row] = column
            used_columns[column] = True
            used_main_diagonals[main_diagonal] = True
            used_anti_diagonals[anti_diagonal] = True

            place_queen(row + 1)

            used_columns[column] = False
            used_main_diagonals[main_diagonal] = False
            used_anti_diagonals[anti_diagonal] = False

    place_queen(0)
    return solutions


def solveNQueens(n):
    """Compatibility alias for the function name used by LeetCode."""
    return solve_n_queens(n)
