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
