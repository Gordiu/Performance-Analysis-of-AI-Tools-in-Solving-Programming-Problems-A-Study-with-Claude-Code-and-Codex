from typing import List


class Solution:
    def getRow(self, rowIndex: int) -> List[int]:
        row = [1]

        for column in range(1, rowIndex + 1):
            next_value = row[-1] * (rowIndex - column + 1) // column
            row.append(next_value)

        return row
