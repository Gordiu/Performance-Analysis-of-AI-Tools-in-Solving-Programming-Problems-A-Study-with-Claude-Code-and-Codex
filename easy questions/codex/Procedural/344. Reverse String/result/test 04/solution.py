from typing import List


def reverse_string(characters: List[str]) -> None:
    """Reverse ``characters`` in place using constant extra space."""
    left = 0
    right = len(characters) - 1

    while left < right:
        characters[left], characters[right] = characters[right], characters[left]
        left += 1
        right -= 1


class Solution:
    def reverseString(self, s: List[str]) -> None:
        reverse_string(s)
