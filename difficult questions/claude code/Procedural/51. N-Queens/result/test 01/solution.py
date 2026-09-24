from typing import List


def build_board(placement: List[int], n: int) -> List[str]:
    board = []
    for row in range(n):
        col = placement[row]
        board.append("." * col + "Q" + "." * (n - col - 1))
    return board


def place_queens(row: int, n: int, placement: List[int], cols: List[bool],
                 diag1: List[bool], diag2: List[bool],
                 solutions: List[List[str]]) -> None:
    if row == n:
        solutions.append(build_board(placement, n))
        return
    for col in range(n):
        d1 = row + col
        d2 = row - col + n - 1
        if cols[col] or diag1[d1] or diag2[d2]:
            continue
        cols[col] = diag1[d1] = diag2[d2] = True
        placement[row] = col
        place_queens(row + 1, n, placement, cols, diag1, diag2, solutions)
        cols[col] = diag1[d1] = diag2[d2] = False


def solve_n_queens(n: int) -> List[List[str]]:
    solutions = []
    placement = [0] * n
    cols = [False] * n
    diag1 = [False] * (2 * n - 1)
    diag2 = [False] * (2 * n - 1)
    place_queens(0, n, placement, cols, diag1, diag2, solutions)
    return solutions


# LeetCode entry point: delegates to the procedural implementation.
class Solution:
    def solveNQueens(self, n: int) -> List[List[str]]:
        return solve_n_queens(n)
