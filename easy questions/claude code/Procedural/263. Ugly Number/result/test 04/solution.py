UGLY_PRIMES = (2, 3, 5)


def strip_factor(n, factor):
    while n % factor == 0:
        n //= factor
    return n


def is_ugly(n):
    if n <= 0:
        return False

    for prime in UGLY_PRIMES:
        n = strip_factor(n, prime)

    return n == 1


class Solution:
    def isUgly(self, n: int) -> bool:
        return is_ugly(n)
