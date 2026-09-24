from typing import List


def is_safe(row: int, col: int, used_cols: List[bool],
            used_diag: List[bool], used_anti_diag: List[bool], n: int) -> bool:
    return not (used_cols[col]
                or used_diag[row - col + n - 1]
                or used_anti_diag[row + col])


def mark(row: int, col: int, used_cols: List[bool],
         used_diag: List[bool], used_anti_diag: List[bool], n: int, value: bool) -> None:
    used_cols[col] = value
    used_diag[row - col + n - 1] = value
    used_anti_diag[row + col] = value


def build_board(queen_cols: List[int], n: int) -> List[str]:
    return ["." * col + "Q" + "." * (n - col - 1) for col in queen_cols]


def search(row: int, n: int, queen_cols: List[int], used_cols: List[bool],
           used_diag: List[bool], used_anti_diag: List[bool],
           solutions: List[List[str]]) -> None:
    if row == n:
        solutions.append(build_board(queen_cols, n))
        return
    for col in range(n):
        if not is_safe(row, col, used_cols, used_diag, used_anti_diag, n):
            continue
        mark(row, col, used_cols, used_diag, used_anti_diag, n, True)
        queen_cols[row] = col
        search(row + 1, n, queen_cols, used_cols, used_diag, used_anti_diag, solutions)
        mark(row, col, used_cols, used_diag, used_anti_diag, n, False)


def solve_n_queens(n: int) -> List[List[str]]:
    solutions: List[List[str]] = []
    queen_cols = [0] * n
    used_cols = [False] * n
    used_diag = [False] * (2 * n - 1)
    used_anti_diag = [False] * (2 * n - 1)
    search(0, n, queen_cols, used_cols, used_diag, used_anti_diag, solutions)
    return solutions


# LeetCode entry point: delegates to the procedural implementation.
class Solution:
    def solveNQueens(self, n: int) -> List[List[str]]:
        return solve_n_queens(n)
