from typing import List


def solve_n_queens(n: int) -> List[List[str]]:
    solutions = []
    queens = [0] * n  # queens[row] = column of the queen placed in that row
    full = (1 << n) - 1

    # Iterative backtracking using bitmasks for occupied columns and diagonals.
    # Per-row state: occupied masks on entry and the columns still untried.
    cols_stack = [0] * (n + 1)
    d1_stack = [0] * (n + 1)
    d2_stack = [0] * (n + 1)
    avail_stack = [full] * (n + 1)

    row = 0
    avail_stack[0] = full

    while row >= 0:
        avail = avail_stack[row]
        if avail == 0:
            row -= 1
            continue

        bit = avail & -avail
        avail_stack[row] = avail ^ bit
        queens[row] = bit.bit_length() - 1

        if row == n - 1:
            solutions.append(
                ["." * c + "Q" + "." * (n - c - 1) for c in queens]
            )
            continue

        cols = cols_stack[row] | bit
        d1 = ((d1_stack[row] | bit) << 1) & full
        d2 = (d2_stack[row] | bit) >> 1

        row += 1
        cols_stack[row] = cols
        d1_stack[row] = d1
        d2_stack[row] = d2
        avail_stack[row] = full & ~(cols | d1 | d2)

    return solutions


if __name__ == "__main__":
    print(solve_n_queens(4))
    print(solve_n_queens(1))
    print([len(solve_n_queens(i)) for i in range(1, 10)])
