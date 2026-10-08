/**
 * LeetCode 263 - Ugly Number.
 *
 * An ugly number is a positive integer whose only prime factors are
 * 2, 3, and 5.
 */
class Solution {
    public boolean isUgly(int n) {
        if (n <= 0) {
            return false;
        }

        int[] allowedPrimeFactors = {2, 3, 5};

        for (int factor : allowedPrimeFactors) {
            while (n % factor == 0) {
                n /= factor;
            }
        }

        return n == 1;
    }
}
