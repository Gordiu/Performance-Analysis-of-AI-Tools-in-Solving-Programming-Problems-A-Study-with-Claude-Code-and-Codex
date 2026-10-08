class Solution {
    /**
     * Calculates how long the target remains poisoned after all attacks.
     * Overlapping poison intervals are counted only once.
     *
     * @param timeSeries attack times in ascending order
     * @param duration poison duration caused by each attack
     * @return total poisoned time
     */
    public int findPoisonedDuration(int[] timeSeries, int duration) {
        if (timeSeries == null || timeSeries.length == 0 || duration <= 0) {
            return 0;
        }

        int totalDuration = 0;

        for (int index = 1; index < timeSeries.length; index++) {
            int timeBetweenAttacks = timeSeries[index] - timeSeries[index - 1];
            totalDuration += Math.min(timeBetweenAttacks, duration);
        }

        // The final attack always contributes its complete poison duration.
        return totalDuration + duration;
    }
}
