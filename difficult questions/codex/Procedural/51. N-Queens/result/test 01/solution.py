from typing import List


def build_board(queen_columns: List[int], n: int) -> List[str]:
    """Convert the selected column of each row into the required board."""
    board = []

    for column in queen_columns:
        board.append("." * column + "Q" + "." * (n - column - 1))

    return board


def place_queens(
    row: int,
    columns: int,
    descending_diagonals: int,
    ascending_diagonals: int,
    full_mask: int,
    queen_columns: List[int],
    solutions: List[List[str]],
    n: int,
) -> None:
    if row == n:
        solutions.append(build_board(queen_columns, n))
        return

    available = full_mask & ~(
        columns | descending_diagonals | ascending_diagonals
    )

    while available:
        position = available & -available
        available -= position
        column = position.bit_length() - 1

        queen_columns.append(column)
        place_queens(
            row + 1,
            columns | position,
            ((descending_diagonals | position) << 1) & full_mask,
            (ascending_diagonals | position) >> 1,
            full_mask,
            queen_columns,
            solutions,
            n,
        )
        queen_columns.pop()


def solve_n_queens(n: int) -> List[List[str]]:
    solutions: List[List[str]] = []
    full_mask = (1 << n) - 1

    place_queens(0, 0, 0, 0, full_mask, [], solutions, n)
    return solutions


class Solution:
    def solveNQueens(self, n: int) -> List[List[str]]:
        return solve_n_queens(n)
