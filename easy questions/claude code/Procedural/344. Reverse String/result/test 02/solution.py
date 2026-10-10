from typing import List


def swap(s: List[str], i: int, j: int) -> None:
    temp = s[i]
    s[i] = s[j]
    s[j] = temp


def reverse_string(s: List[str]) -> None:
    n = len(s)

    for i in range(n // 2):
        swap(s, i, n - 1 - i)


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
