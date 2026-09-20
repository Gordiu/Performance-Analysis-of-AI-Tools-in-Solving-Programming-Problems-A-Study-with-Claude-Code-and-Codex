def solveNQueens(n: int) -> list[list[str]]:
    """Return all valid ways to place n non-attacking queens."""
    solutions = []
    queen_columns = [-1] * n
    occupied_columns = [False] * n
    occupied_main_diagonals = [False] * (2 * n - 1)
    occupied_anti_diagonals = [False] * (2 * n - 1)

    def search(row: int) -> None:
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
                occupied_columns[column]
                or occupied_main_diagonals[main_diagonal]
                or occupied_anti_diagonals[anti_diagonal]
            ):
                continue

            queen_columns[row] = column
            occupied_columns[column] = True
            occupied_main_diagonals[main_diagonal] = True
            occupied_anti_diagonals[anti_diagonal] = True

            search(row + 1)

            queen_columns[row] = -1
            occupied_columns[column] = False
            occupied_main_diagonals[main_diagonal] = False
            occupied_anti_diagonals[anti_diagonal] = False

    search(0)
    return solutions
