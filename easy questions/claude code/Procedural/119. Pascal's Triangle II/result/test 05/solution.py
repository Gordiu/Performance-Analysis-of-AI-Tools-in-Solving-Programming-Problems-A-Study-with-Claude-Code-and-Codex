from typing import List


def get_row(row_index: int) -> List[int]:
    """Return the row_index-th (0-indexed) row of Pascal's triangle."""
    row = [1] * (row_index + 1)

    # Update the row in place, right to left, so each value still reads
    # the previous row's neighbours before they are overwritten.
    for i in range(2, row_index + 1):
        for j in range(i - 1, 0, -1):
            row[j] += row[j - 1]

    return row


class Solution:
    # LeetCode entry point: only delegates to the procedural function above.
    def getRow(self, rowIndex: int) -> List[int]:
        return get_row(rowIndex)


if __name__ == "__main__":
    assert get_row(3) == [1, 3, 3, 1]
    assert get_row(0) == [1]
    assert get_row(1) == [1, 1]
    assert get_row(4) == [1, 4, 6, 4, 1]
    assert Solution().getRow(3) == [1, 3, 3, 1]
    print("All tests passed.")
