def solveNQueens(n: int) -> list[list[str]]:
    """Return all valid arrangements of n queens on an n x n board."""
    solutions = []
    queen_columns = [-1] * n
    occupied_columns = set()
    occupied_main_diagonals = set()
    occupied_anti_diagonals = set()

    def create_board() -> list[str]:
        board = []
        for column in queen_columns:
            board.append("." * column + "Q" + "." * (n - column - 1))
        return board

    def place_queen(row: int) -> None:
        if row == n:
            solutions.append(create_board())
            return

        for column in range(n):
            main_diagonal = row - column
            anti_diagonal = row + column

            if (
                column in occupied_columns
                or main_diagonal in occupied_main_diagonals
                or anti_diagonal in occupied_anti_diagonals
            ):
                continue

            queen_columns[row] = column
            occupied_columns.add(column)
            occupied_main_diagonals.add(main_diagonal)
            occupied_anti_diagonals.add(anti_diagonal)

            place_queen(row + 1)

            occupied_columns.remove(column)
            occupied_main_diagonals.remove(main_diagonal)
            occupied_anti_diagonals.remove(anti_diagonal)
            queen_columns[row] = -1

    place_queen(0)
    return solutions
