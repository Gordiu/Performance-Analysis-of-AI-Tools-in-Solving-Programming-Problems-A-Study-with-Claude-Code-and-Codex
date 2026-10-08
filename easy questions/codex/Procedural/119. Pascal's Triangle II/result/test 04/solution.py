from typing import List


class Solution:
    def getRow(self, rowIndex: int) -> List[int]:
        row = [1] * (rowIndex + 1)

        for position in range(1, rowIndex):
            row[position] = (
                row[position - 1] * (rowIndex - position + 1) // position
            )

        return row
