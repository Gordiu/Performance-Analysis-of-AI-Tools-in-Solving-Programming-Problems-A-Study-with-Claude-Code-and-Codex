from typing import List


def reverse_string(s: List[str]) -> None:
    left = 0
    right = len(s) - 1

    while left < right:
        s[left], s[right] = s[right], s[left]
        left += 1
        right -= 1


# LeetCode entry point: the judge calls Solution().reverseString(s).
class Solution:
    def reverseString(self, s: List[str]) -> None:
        """
        Do not return anything, modify s in-place instead.
        """
        reverse_string(s)


if __name__ == "__main__":
    example_1 = ["h", "e", "l", "l", "o"]
    reverse_string(example_1)
    print(example_1)

    example_2 = ["H", "a", "n", "n", "a", "h"]
    reverse_string(example_2)
    print(example_2)
