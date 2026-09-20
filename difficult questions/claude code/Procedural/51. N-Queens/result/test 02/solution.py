from typing import List


def solve_n_queens(n: int) -> List[List[str]]:
    solutions = []
    placement = [-1] * n  # placement[row] = column of the queen in that row
    cols = [False] * n
    diag1 = [False] * (2 * n - 1)  # row + col
    diag2 = [False] * (2 * n - 1)  # row - col + n - 1

    # Iterative backtracking: next_col[row] is the next column to try in that row.
    next_col = [0] * n
    row = 0

    while row >= 0:
        if row == n:
            solutions.append(
                ["." * c + "Q" + "." * (n - c - 1) for c in placement]
            )
            row -= 1
            continue

        # Undo the queen previously placed in this row (if any).
        prev = placement[row]
        if prev != -1:
            cols[prev] = diag1[row + prev] = diag2[row - prev + n - 1] = False
            placement[row] = -1

        placed = False
        col = next_col[row]
        while col < n:
            if not (cols[col] or diag1[row + col] or diag2[row - col + n - 1]):
                cols[col] = diag1[row + col] = diag2[row - col + n - 1] = True
                placement[row] = col
                next_col[row] = col + 1
                placed = True
                break
            col += 1

        if placed:
            row += 1
            if row < n:
                next_col[row] = 0
        else:
            next_col[row] = 0
            row -= 1

    return solutions


if __name__ == "__main__":
    print(solve_n_queens(4))
    print(solve_n_queens(1))
    print([len(solve_n_queens(i)) for i in range(1, 10)])
