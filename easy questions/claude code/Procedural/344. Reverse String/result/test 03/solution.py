from typing import List


def reverse_string(s: List[str]) -> None:
    """Reverse the list of characters in-place using two pointers."""
    left = 0
    right = len(s) - 1

    while left < right:
        s[left], s[right] = s[right], s[left]
        left += 1
        right -= 1


class Solution:
    # LeetCode entry point: only delegates to the procedural function.
    def reverseString(self, s: List[str]) -> None:
        """
        Do not return anything, modify s in-place instead.
        """
        reverse_string(s)


if __name__ == "__main__":
    example_1 = ["h", "e", "l", "l", "o"]
    reverse_string(example_1)
    print(example_1)  # ["o", "l", "l", "e", "h"]

    example_2 = ["H", "a", "n", "n", "a", "h"]
    reverse_string(example_2)
    print(example_2)  # ["h", "a", "n", "n", "a", "H"]
