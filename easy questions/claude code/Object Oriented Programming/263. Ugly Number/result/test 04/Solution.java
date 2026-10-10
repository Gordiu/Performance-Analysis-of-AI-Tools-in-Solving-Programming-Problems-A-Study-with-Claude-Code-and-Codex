/**
 * 263. Ugly Number
 *
 * An ugly number is a positive integer which does not have a prime factor
 * other than 2, 3, and 5.
 */
class Solution {

    public boolean isUgly(int n) {
        UglyNumberChecker checker = new UglyNumberChecker(PrimeFactorSet.uglyFactors());
        return checker.isUgly(n);
    }
}

/**
 * Immutable set of prime factors that a number is allowed to have.
 */
final class PrimeFactorSet {

    private static final int[] UGLY_FACTORS = {2, 3, 5};

    private final int[] factors;

    private PrimeFactorSet(int[] factors) {
        this.factors = factors.clone();
    }

    static PrimeFactorSet uglyFactors() {
        return new PrimeFactorSet(UGLY_FACTORS);
    }

    /**
     * Divides the given value by every allowed factor as many times as possible
     * and returns what is left.
     */
    int removeAllFrom(int value) {
        int remaining = value;
        for (int factor : factors) {
            remaining = removeFactor(remaining, factor);
        }
        return remaining;
    }

    private int removeFactor(int value, int factor) {
        int remaining = value;
        while (remaining % factor == 0) {
            remaining /= factor;
        }
        return remaining;
    }
}

/**
 * Decides whether a number is ugly according to a set of allowed prime factors.
 */
final class UglyNumberChecker {

    private final PrimeFactorSet allowedFactors;

    UglyNumberChecker(PrimeFactorSet allowedFactors) {
        this.allowedFactors = allowedFactors;
    }

    boolean isUgly(int n) {
        if (n <= 0) {
            return false;
        }
        return allowedFactors.removeAllFrom(n) == 1;
    }
}
