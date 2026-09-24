from typing import List


def build_board(queen_columns: List[int], n: int) -> List[str]:
    board = []

    for column in queen_columns:
        board.append("." * column + "Q" + "." * (n - column - 1))

    return board


def place_queens(
    row: int,
    n: int,
    queen_columns: List[int],
    used_columns: List[bool],
    used_main_diagonals: List[bool],
    used_anti_diagonals: List[bool],
    solutions: List[List[str]],
) -> None:
    if row == n:
        solutions.append(build_board(queen_columns, n))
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

        queen_columns.append(column)
        used_columns[column] = True
        used_main_diagonals[main_diagonal] = True
        used_anti_diagonals[anti_diagonal] = True

        place_queens(
            row + 1,
            n,
            queen_columns,
            used_columns,
            used_main_diagonals,
            used_anti_diagonals,
            solutions,
        )

        queen_columns.pop()
        used_columns[column] = False
        used_main_diagonals[main_diagonal] = False
        used_anti_diagonals[anti_diagonal] = False


def solve_n_queens(n: int) -> List[List[str]]:
    solutions: List[List[str]] = []
    queen_columns: List[int] = []
    used_columns = [False] * n
    used_main_diagonals = [False] * (2 * n - 1)
    used_anti_diagonals = [False] * (2 * n - 1)

    place_queens(
        0,
        n,
        queen_columns,
        used_columns,
        used_main_diagonals,
        used_anti_diagonals,
        solutions,
    )

    return solutions


class Solution:
    def solveNQueens(self, n: int) -> List[List[str]]:
        return solve_n_queens(n)
