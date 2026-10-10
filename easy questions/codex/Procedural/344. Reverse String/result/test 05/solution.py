from typing import List


class Solution:
    def reverseString(self, s: List[str]) -> None:
        # Troca os caracteres simetricos sem criar outra lista.
        left = 0
        right = len(s) - 1

        while left < right:
            s[left], s[right] = s[right], s[left]
            left += 1
            right -= 1
