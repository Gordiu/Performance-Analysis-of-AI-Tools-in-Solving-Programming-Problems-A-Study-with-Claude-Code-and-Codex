from typing import List


def create_board(queen_positions: List[int], n: int) -> List[str]:
    """Create a board from the column chosen for each row."""
    board: List[str] = []

    for column in queen_positions:
        board.append("." * column + "Q" + "." * (n - column - 1))

    return board


def search_solutions(
    row: int,
    n: int,
    queen_positions: List[int],
    occupied_columns: List[bool],
    occupied_main_diagonals: List[bool],
    occupied_anti_diagonals: List[bool],
    solutions: List[List[str]],
) -> None:
    """Place one queen per row using backtracking."""
    if row == n:
        solutions.append(create_board(queen_positions, n))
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

        queen_positions.append(column)
        occupied_columns[column] = True
        occupied_main_diagonals[main_diagonal] = True
        occupied_anti_diagonals[anti_diagonal] = True

        search_solutions(
            row + 1,
            n,
            queen_positions,
            occupied_columns,
            occupied_main_diagonals,
            occupied_anti_diagonals,
            solutions,
        )

        queen_positions.pop()
        occupied_columns[column] = False
        occupied_main_diagonals[main_diagonal] = False
        occupied_anti_diagonals[anti_diagonal] = False


def solve_n_queens(n: int) -> List[List[str]]:
    solutions: List[List[str]] = []

    search_solutions(
        0,
        n,
        [],
        [False] * n,
        [False] * (2 * n - 1),
        [False] * (2 * n - 1),
        solutions,
    )

    return solutions


class Solution:
    def solveNQueens(self, n: int) -> List[List[str]]:
        return solve_n_queens(n)
