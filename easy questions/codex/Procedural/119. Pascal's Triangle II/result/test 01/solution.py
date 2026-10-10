class Solution:
    def getRow(self, rowIndex: int) -> list[int]:
        row = [1]

        for position in range(1, rowIndex + 1):
            next_value = row[-1] * (rowIndex - position + 1) // position
            row.append(next_value)

        return row
