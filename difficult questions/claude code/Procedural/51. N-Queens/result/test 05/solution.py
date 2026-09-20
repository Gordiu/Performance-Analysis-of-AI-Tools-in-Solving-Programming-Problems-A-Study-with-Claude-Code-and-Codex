from typing import List


def solve_n_queens(n: int) -> List[List[str]]:
    solutions = []
    queen_col = [-1] * n  # queen_col[row] = column of the queen placed in that row
    col_taken = [False] * n
    diag_taken = [False] * (2 * n - 1)  # indexed by row + col
    anti_taken = [False] * (2 * n - 1)  # indexed by row - col + n - 1

    # Iterative backtracking: next_col[row] is the next column to try in that row.
    next_col = [0] * n
    row = 0

    while row >= 0:
        if row == n:
            solutions.append(["." * c + "Q" + "." * (n - c - 1) for c in queen_col])
            row -= 1
            # Remove the queen from the last row before continuing.
            c = queen_col[row]
            col_taken[c] = diag_taken[row + c] = anti_taken[row - c + n - 1] = False
            next_col[row] = c + 1
            continue

        placed = False
        for c in range(next_col[row], n):
            if col_taken[c] or diag_taken[row + c] or anti_taken[row - c + n - 1]:
                continue
            col_taken[c] = diag_taken[row + c] = anti_taken[row - c + n - 1] = True
            queen_col[row] = c
            next_col[row] = c + 1
            row += 1
            if row < n:
                next_col[row] = 0
            placed = True
            break

        if not placed:
            row -= 1
            if row >= 0:
                c = queen_col[row]
                col_taken[c] = diag_taken[row + c] = anti_taken[row - c + n - 1] = False

    return solutions


if __name__ == "__main__":
    print(solve_n_queens(4))
    print(solve_n_queens(1))
    print([len(solve_n_queens(i)) for i in range(1, 10)])
