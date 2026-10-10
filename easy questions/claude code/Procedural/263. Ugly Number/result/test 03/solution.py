def remove_factor(n, factor):
    while n % factor == 0:
        n //= factor
    return n


def is_ugly(n):
    if n <= 0:
        return False

    for factor in (2, 3, 5):
        n = remove_factor(n, factor)

    return n == 1


# LeetCode entry point: only delegates to the procedural function above.
class Solution:
    def isUgly(self, n: int) -> bool:
        return is_ugly(n)


if __name__ == "__main__":
    print(is_ugly(6))   # True
    print(is_ugly(1))   # True
    print(is_ugly(14))  # False
    print(is_ugly(0))   # False
    print(is_ugly(-6))  # False
