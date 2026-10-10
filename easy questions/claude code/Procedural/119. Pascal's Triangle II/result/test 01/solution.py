from typing import List


def get_row(row_index: int) -> List[int]:
    row = [1] * (row_index + 1)
    for i in range(2, row_index + 1):
        # Walk right to left so each update still reads the previous row's values.
        for j in range(i - 1, 0, -1):
            row[j] += row[j - 1]
    return row


# LeetCode's Python judge only calls Solution().getRow, so this is a thin
# entry point that delegates to the procedural function above.
class Solution:
    def getRow(self, rowIndex: int) -> List[int]:
        return get_row(rowIndex)


if __name__ == "__main__":
    print(get_row(3))  # [1, 3, 3, 1]
    print(get_row(0))  # [1]
    print(get_row(1))  # [1, 1]
