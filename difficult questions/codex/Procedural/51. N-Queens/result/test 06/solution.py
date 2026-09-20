from typing import List


def solve_n_queens(n: int) -> List[List[str]]:
    solutions = []
    queens = [0] * n  # queens[row] = column of the queen placed in that row
    used_cols = [False] * n
    used_diag1 = [False] * (2 * n - 1)  # row + col
    used_diag2 = [False] * (2 * n - 1)  # row - col + n - 1

    row = 0
    col = 0
    # Iterative backtracking: `col` is the next column to try in `row`.
    while row >= 0:
        if row == n:
            board = []
            for r in range(n):
                board.append("." * queens[r] + "Q" + "." * (n - queens[r] - 1))
            solutions.append(board)
            row -= 1
            col = queens[row] + 1
            used_cols[queens[row]] = False
            used_diag1[row + queens[row]] = False
            used_diag2[row - queens[row] + n - 1] = False
            continue

        placed = False
        while col < n:
            if (not used_cols[col] and not used_diag1[row + col]
                    and not used_diag2[row - col + n - 1]):
                queens[row] = col
                used_cols[col] = True
                used_diag1[row + col] = True
                used_diag2[row - col + n - 1] = True
                placed = True
                break
            col += 1

        if placed:
            row += 1
            col = 0
        else:
            row -= 1
            if row >= 0:
                col = queens[row] + 1
                used_cols[queens[row]] = False
                used_diag1[row + queens[row]] = False
                used_diag2[row - queens[row] + n - 1] = False

    return solutions


if __name__ == "__main__":
    n = int(input().strip())
    print(solve_n_queens(n))
