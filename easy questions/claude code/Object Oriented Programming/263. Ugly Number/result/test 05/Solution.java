class Solution {
    public boolean isUgly(int n) {
        UglyNumberChecker checker = new UglyNumberChecker();
        return checker.isUgly(n);
    }
}

class UglyNumberChecker {
    private static final int[] ALLOWED_PRIME_FACTORS = {2, 3, 5};

    public boolean isUgly(int number) {
        if (number <= 0) {
            return false;
        }

        int remainder = number;
        for (int factor : ALLOWED_PRIME_FACTORS) {
            remainder = removeFactor(remainder, factor);
        }

        return remainder == 1;
    }

    private int removeFactor(int number, int factor) {
        while (number % factor == 0) {
            number /= factor;
        }
        return number;
    }
}
