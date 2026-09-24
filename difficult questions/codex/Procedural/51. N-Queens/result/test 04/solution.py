from typing import List


def create_board(queen_positions: List[int], n: int) -> List[str]:
    board: List[str] = []

    for column in queen_positions:
        board.append("." * column + "Q" + "." * (n - column - 1))

    return board


def search_solutions(
    row: int,
    n: int,
    queen_positions: List[int],
    occupied_columns: set[int],
    occupied_main_diagonals: set[int],
    occupied_anti_diagonals: set[int],
    solutions: List[List[str]],
) -> None:
    if row == n:
        solutions.append(create_board(queen_positions, n))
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

        queen_positions.append(column)
        occupied_columns.add(column)
        occupied_main_diagonals.add(main_diagonal)
        occupied_anti_diagonals.add(anti_diagonal)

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
        occupied_columns.remove(column)
        occupied_main_diagonals.remove(main_diagonal)
        occupied_anti_diagonals.remove(anti_diagonal)


def solve_n_queens(n: int) -> List[List[str]]:
    solutions: List[List[str]] = []

    search_solutions(0, n, [], set(), set(), set(), solutions)

    return solutions


class Solution:
    def solveNQueens(self, n: int) -> List[List[str]]:
        return solve_n_queens(n)
