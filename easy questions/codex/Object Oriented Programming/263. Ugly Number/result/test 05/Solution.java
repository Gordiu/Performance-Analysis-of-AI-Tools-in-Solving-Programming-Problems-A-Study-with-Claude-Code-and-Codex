/**
 * LeetCode 263 - Ugly Number.
 *
 * An ugly number is a positive integer whose prime factors are limited to
 * 2, 3, and 5.
 */
class Solution {
    private static final int[] ALLOWED_PRIME_FACTORS = {2, 3, 5};

    public boolean isUgly(int n) {
        if (n <= 0) {
            return false;
        }

        for (int factor : ALLOWED_PRIME_FACTORS) {
            while (n % factor == 0) {
                n /= factor;
            }
        }

        return n == 1;
    }
}
