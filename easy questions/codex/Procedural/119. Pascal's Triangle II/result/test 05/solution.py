from typing import List


def generate_row(row_index: int) -> List[int]:
    """Return the row_index-th row of Pascal's triangle."""
    row = [1]

    for column in range(1, row_index + 1):
        next_value = row[-1] * (row_index - column + 1) // column
        row.append(next_value)

    return row


class Solution:
    def getRow(self, rowIndex: int) -> List[int]:
        return generate_row(rowIndex)
