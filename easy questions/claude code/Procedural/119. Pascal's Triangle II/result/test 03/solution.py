from typing import List


def next_row(row: List[int]) -> List[int]:
    new_row = [1]

    for i in range(1, len(row)):
        new_row.append(row[i - 1] + row[i])

    new_row.append(1)
    return new_row


def get_row(row_index: int) -> List[int]:
    row = [1]

    for _ in range(row_index):
        row = next_row(row)

    return row


# LeetCode requires this entry point; the logic lives in the functions above.
class Solution:
    def getRow(self, rowIndex: int) -> List[int]:
        return get_row(rowIndex)


if __name__ == "__main__":
    print(get_row(3))  # [1, 3, 3, 1]
    print(get_row(0))  # [1]
    print(get_row(1))  # [1, 1]
