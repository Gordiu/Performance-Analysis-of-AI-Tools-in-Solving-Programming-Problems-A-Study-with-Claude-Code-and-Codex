from typing import List


def get_row(row_index: int) -> List[int]:
    """Return the row_index-th (0-indexed) row of Pascal's triangle."""
    row = [1] * (row_index + 1)

    # Build each row in place, right to left, so that the values of the
    # previous row are still available when they are needed.
    for current in range(2, row_index + 1):
        for position in range(current - 1, 0, -1):
            row[position] += row[position - 1]

    return row


class Solution:
    # LeetCode entry point: only delegates to the procedural function.
    def getRow(self, rowIndex: int) -> List[int]:
        return get_row(rowIndex)


if __name__ == "__main__":
    print(get_row(3))  # [1, 3, 3, 1]
    print(get_row(0))  # [1]
    print(get_row(1))  # [1, 1]
