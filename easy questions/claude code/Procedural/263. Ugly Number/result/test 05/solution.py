ALLOWED_FACTORS = (2, 3, 5)


def remove_factor(number, factor):
    while number % factor == 0:
        number //= factor
    return number


def is_ugly(n):
    if n <= 0:
        return False

    remaining = n
    for factor in ALLOWED_FACTORS:
        remaining = remove_factor(remaining, factor)

    return remaining == 1


class Solution:
    def isUgly(self, n: int) -> bool:
        return is_ugly(n)
