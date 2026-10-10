from typing import List


def build_row(row_index: int) -> List[int]:
    row = [1] * (row_index + 1)

    for i in range(2, row_index + 1):
        # Walk right to left so each update still reads the previous row's values.
        for j in range(i - 1, 0, -1):
            row[j] += row[j - 1]

    return row


# LeetCode requires this entry point; the logic lives in the function above.
class Solution:
    def getRow(self, rowIndex: int) -> List[int]:
        return build_row(rowIndex)


if __name__ == "__main__":
    print(build_row(3))  # [1, 3, 3, 1]
    print(build_row(0))  # [1]
    print(build_row(1))  # [1, 1]
