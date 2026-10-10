ALLOWED_PRIME_FACTORS = (2, 3, 5)


def remove_factor(n, factor):
    """Divide n by factor until it is no longer divisible by it."""
    while n % factor == 0:
        n //= factor
    return n


def is_ugly(n):
    """Return True if n is a positive integer whose only prime factors are 2, 3 and 5."""
    if n <= 0:
        return False

    for factor in ALLOWED_PRIME_FACTORS:
        n = remove_factor(n, factor)

    return n == 1


# LeetCode entry point: the judge requires this class, it only delegates
# to the procedural implementation above.
class Solution:
    def isUgly(self, n: int) -> bool:
        return is_ugly(n)


if __name__ == "__main__":
    test_cases = [
        (6, True),
        (1, True),
        (14, False),
        (0, False),
        (-6, False),
        (8, True),
        (30, True),
        (7, False),
        (2 ** 31 - 1, False),
        (-2 ** 31, False),
    ]

    for value, expected in test_cases:
        result = is_ugly(value)
        status = "OK" if result == expected else "FAIL"
        print(f"{status}: is_ugly({value}) = {result} (expected {expected})")
