from typing import List


def build_board(queen_cols: List[int], n: int) -> List[str]:
    board = []
    for col in queen_cols:
        board.append("." * col + "Q" + "." * (n - col - 1))
    return board


def is_safe(row: int, col: int, used_cols: List[bool],
            used_diag: List[bool], used_anti: List[bool], n: int) -> bool:
    return not (used_cols[col] or used_diag[row - col + n - 1] or used_anti[row + col])


def place_queens(row: int, n: int, queen_cols: List[int], used_cols: List[bool],
                 used_diag: List[bool], used_anti: List[bool],
                 solutions: List[List[str]]) -> None:
    if row == n:
        solutions.append(build_board(queen_cols, n))
        return
    for col in range(n):
        if not is_safe(row, col, used_cols, used_diag, used_anti, n):
            continue
        queen_cols.append(col)
        used_cols[col] = True
        used_diag[row - col + n - 1] = True
        used_anti[row + col] = True

        place_queens(row + 1, n, queen_cols, used_cols, used_diag, used_anti, solutions)

        queen_cols.pop()
        used_cols[col] = False
        used_diag[row - col + n - 1] = False
        used_anti[row + col] = False


def solve_n_queens(n: int) -> List[List[str]]:
    solutions: List[List[str]] = []
    used_cols = [False] * n
    used_diag = [False] * (2 * n - 1)
    used_anti = [False] * (2 * n - 1)
    place_queens(0, n, [], used_cols, used_diag, used_anti, solutions)
    return solutions


# LeetCode entry point: delegates to the procedural functions above.
class Solution:
    def solveNQueens(self, n: int) -> List[List[str]]:
        return solve_n_queens(n)
