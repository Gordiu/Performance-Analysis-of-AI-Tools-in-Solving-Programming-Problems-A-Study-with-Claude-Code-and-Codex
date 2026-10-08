def is_ugly(n: int) -> bool:
    """Retorna True quando n possui apenas 2, 3 e 5 como fatores primos."""
    if n <= 0:
        return False

    for factor in (2, 3, 5):
        while n % factor == 0:
            n //= factor

    return n == 1


class Solution:
    def isUgly(self, n: int) -> bool:
        return is_ugly(n)
