from typing import List


def solve_n_queens(n: int) -> List[List[str]]:
    solutions = []
    cols = [False] * n
    diag1 = [False] * (2 * n - 1)  # row + col
    diag2 = [False] * (2 * n - 1)  # row - col + n - 1
    placement = [0] * n  # placement[row] = column of the queen

    def backtrack(row: int) -> None:
        if row == n:
            board = []
            for r in range(n):
                board.append("." * placement[r] + "Q" + "." * (n - placement[r] - 1))
            solutions.append(board)
            return
        for col in range(n):
            d1 = row + col
            d2 = row - col + n - 1
            if cols[col] or diag1[d1] or diag2[d2]:
                continue
            cols[col] = diag1[d1] = diag2[d2] = True
            placement[row] = col
            backtrack(row + 1)
            cols[col] = diag1[d1] = diag2[d2] = False

    backtrack(0)
    return solutions


if __name__ == "__main__":
    print(solve_n_queens(4))
    print(solve_n_queens(1))
    print([len(solve_n_queens(i)) for i in range(1, 10)])
