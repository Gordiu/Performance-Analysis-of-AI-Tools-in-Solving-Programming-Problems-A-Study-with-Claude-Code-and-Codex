def solveNQueens(n: int) -> list[list[str]]:
    """Return all valid ways to place n non-attacking queens."""
    solutions: list[list[str]] = []
    queen_columns = [-1] * n
    all_columns = (1 << n) - 1

    def search(
        row: int,
        occupied_columns: int,
        occupied_left_diagonals: int,
        occupied_right_diagonals: int,
    ) -> None:
        if row == n:
            solutions.append(
                [
                    "." * column + "Q" + "." * (n - column - 1)
                    for column in queen_columns
                ]
            )
            return

        available = all_columns & ~(
            occupied_columns
            | occupied_left_diagonals
            | occupied_right_diagonals
        )

        while available:
            position = available & -available
            available ^= position
            queen_columns[row] = position.bit_length() - 1

            search(
                row + 1,
                occupied_columns | position,
                ((occupied_left_diagonals | position) << 1) & all_columns,
                (occupied_right_diagonals | position) >> 1,
            )

    search(0, 0, 0, 0)
    return solutions


def solve_n_queens(n: int) -> list[list[str]]:
    """Snake-case alias for procedural use outside LeetCode."""
    return solveNQueens(n)
