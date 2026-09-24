from typing import List


def format_solution(queen_cols: List[int], n: int) -> List[str]:
    return ["." * col + "Q" + "." * (n - col - 1) for col in queen_cols]


def search(row: int, n: int, cols: int, diag: int, anti: int,
           queen_cols: List[int], solutions: List[List[str]]) -> None:
    if row == n:
        solutions.append(format_solution(queen_cols, n))
        return
    full_mask = (1 << n) - 1
    free = full_mask & ~(cols | diag | anti)
    while free:
        bit = free & -free
        free ^= bit
        queen_cols[row] = bit.bit_length() - 1
        search(row + 1, n, cols | bit, ((diag | bit) << 1) & full_mask,
               (anti | bit) >> 1, queen_cols, solutions)


def solve_n_queens(n: int) -> List[List[str]]:
    solutions: List[List[str]] = []
    queen_cols = [0] * n
    search(0, n, 0, 0, 0, queen_cols, solutions)
    return solutions


# LeetCode entry point: delegates to the procedural functions above.
class Solution:
    def solveNQueens(self, n: int) -> List[List[str]]:
        return solve_n_queens(n)
