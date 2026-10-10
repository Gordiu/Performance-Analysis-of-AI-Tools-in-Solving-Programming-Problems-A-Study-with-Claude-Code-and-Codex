from typing import List


def swap(chars: List[str], i: int, j: int) -> None:
    chars[i], chars[j] = chars[j], chars[i]


def reverse_in_place(chars: List[str]) -> None:
    left = 0
    right = len(chars) - 1

    while left < right:
        swap(chars, left, right)
        left += 1
        right -= 1


class Solution:
    def reverseString(self, s: List[str]) -> None:
        """
        Do not return anything, modify s in-place instead.
        """
        reverse_in_place(s)
