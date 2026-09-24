from typing import List, Set


def save_board(board: List[List[str]], solutions: List[List[str]]) -> None:
    solutions.append(["".join(row) for row in board])


def search_solutions(
    row: int,
    n: int,
    board: List[List[str]],
    occupied_columns: Set[int],
    occupied_main_diagonals: Set[int],
    occupied_anti_diagonals: Set[int],
    solutions: List[List[str]],
) -> None:
    if row == n:
        save_board(board, solutions)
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

        board[row][column] = "Q"
        occupied_columns.add(column)
        occupied_main_diagonals.add(main_diagonal)
        occupied_anti_diagonals.add(anti_diagonal)

        search_solutions(
            row + 1,
            n,
            board,
            occupied_columns,
            occupied_main_diagonals,
            occupied_anti_diagonals,
            solutions,
        )

        board[row][column] = "."
        occupied_columns.remove(column)
        occupied_main_diagonals.remove(main_diagonal)
        occupied_anti_diagonals.remove(anti_diagonal)


def solve_n_queens(n: int) -> List[List[str]]:
    board = [["."] * n for _ in range(n)]
    solutions: List[List[str]] = []

    search_solutions(0, n, board, set(), set(), set(), solutions)
    return solutions


class Solution:
    def solveNQueens(self, n: int) -> List[List[str]]:
        return solve_n_queens(n)
