from typing import List


def solve_n_queens(n: int) -> List[List[str]]:
    solutions = []
    cols_of_row = [0] * n  # cols_of_row[r] = column of the queen in row r
    used_cols = [False] * n
    used_diag = [False] * (2 * n - 1)  # r + c
    used_anti = [False] * (2 * n - 1)  # r - c + n - 1

    def backtrack(row: int) -> None:
        if row == n:
            solutions.append(["." * c + "Q" + "." * (n - c - 1) for c in cols_of_row])
            return
        for col in range(n):
            d = row + col
            a = row - col + n - 1
            if used_cols[col] or used_diag[d] or used_anti[a]:
                continue
            used_cols[col] = used_diag[d] = used_anti[a] = True
            cols_of_row[row] = col
            backtrack(row + 1)
            used_cols[col] = used_diag[d] = used_anti[a] = False

    backtrack(0)
    return solutions


if __name__ == "__main__":
    print(solve_n_queens(4))
    print(solve_n_queens(1))
    print([len(solve_n_queens(i)) for i in range(1, 10)])
