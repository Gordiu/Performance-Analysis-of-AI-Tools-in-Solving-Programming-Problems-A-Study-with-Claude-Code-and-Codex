/**
 * 263. Ugly Number
 *
 * An ugly number is a positive integer which does not have a prime factor
 * other than 2, 3, and 5.
 */
class Solution {

    private static final int[] UGLY_PRIME_FACTORS = {2, 3, 5};

    public boolean isUgly(int n) {
        UglyNumberChecker checker = new UglyNumberChecker(UGLY_PRIME_FACTORS);
        return checker.isUgly(n);
    }
}

/**
 * Decides whether a number is composed exclusively of a given set of
 * allowed prime factors.
 */
class UglyNumberChecker {

    private final int[] allowedFactors;

    UglyNumberChecker(int[] allowedFactors) {
        this.allowedFactors = allowedFactors.clone();
    }

    boolean isUgly(int number) {
        if (number <= 0) {
            return false;
        }

        int remainder = number;
        for (int factor : allowedFactors) {
            remainder = removeFactor(remainder, factor);
        }

        return remainder == 1;
    }

    private int removeFactor(int value, int factor) {
        while (value % factor == 0) {
            value /= factor;
        }
        return value;
    }
}
