def solveNQueens(n: int) -> list[list[str]]:
    """Return every valid arrangement of n queens on an n x n board."""
    solutions = []
    queen_columns = [-1] * n
    used_columns = set()
    used_main_diagonals = set()  # row - column
    used_anti_diagonals = set()  # row + column

    def build_board() -> list[str]:
        board = []
        for column in queen_columns:
            board.append("." * column + "Q" + "." * (n - column - 1))
        return board

    def place_queen(row: int) -> None:
        if row == n:
            solutions.append(build_board())
            return

        for column in range(n):
            main_diagonal = row - column
            anti_diagonal = row + column

            if (
                column in used_columns
                or main_diagonal in used_main_diagonals
                or anti_diagonal in used_anti_diagonals
            ):
                continue

            queen_columns[row] = column
            used_columns.add(column)
            used_main_diagonals.add(main_diagonal)
            used_anti_diagonals.add(anti_diagonal)

            place_queen(row + 1)

            used_columns.remove(column)
            used_main_diagonals.remove(main_diagonal)
            used_anti_diagonals.remove(anti_diagonal)
            queen_columns[row] = -1

    place_queen(0)
    return solutions
