from typing import List


def is_safe(queens: List[int], row: int, col: int) -> bool:
    for prev_row in range(row):
        prev_col = queens[prev_row]
        if prev_col == col or abs(prev_col - col) == row - prev_row:
            return False
    return True


def render_board(queens: List[int], n: int) -> List[str]:
    return ["." * col + "Q" + "." * (n - col - 1) for col in queens]


def backtrack(row: int, n: int, queens: List[int], results: List[List[str]]) -> None:
    if row == n:
        results.append(render_board(queens, n))
        return
    for col in range(n):
        if is_safe(queens, row, col):
            queens[row] = col
            backtrack(row + 1, n, queens, results)


def solve_n_queens(n: int) -> List[List[str]]:
    results: List[List[str]] = []
    queens = [0] * n
    backtrack(0, n, queens, results)
    return results


# LeetCode entry point: delegates to the procedural functions above.
class Solution:
    def solveNQueens(self, n: int) -> List[List[str]]:
        return solve_n_queens(n)
