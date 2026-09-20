/**
 * Distributes candies in a single pass with O(1) extra space.
 * The ratings line is seen as a sequence of upward slopes and downward slopes;
 * the peak of each mountain gets the larger of its two slope lengths.
 */
class SlopeCandyCounter {
    private final int[] ratings;

    SlopeCandyCounter(int[] ratings) {
        this.ratings = ratings;
    }

    int minimumCandies() {
        int total = 1;
        int up = 0;
        int down = 0;
        int peak = 0;

        for (int i = 1; i < ratings.length; i++) {
            if (ratings[i] > ratings[i - 1]) {
                up++;
                peak = up;
                down = 0;
                total += 1 + up;
            } else if (ratings[i] == ratings[i - 1]) {
                up = 0;
                down = 0;
                peak = 0;
                total += 1;
            } else {
                up = 0;
                down++;
                total += down;
                // The peak must be taller than the descent; add one candy if it is not.
                if (peak < down) {
                    total += 1;
                }
                // (peak stays as the height of the previous ascent)
            }
        }
        return total;
    }
}

public class Solution {
    public int candy(int[] ratings) {
        return new SlopeCandyCounter(ratings).minimumCandies();
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.candy(new int[]{1, 0, 2}));    // 5
        System.out.println(solution.candy(new int[]{1, 2, 2}));    // 4
        System.out.println(solution.candy(new int[]{1, 3, 2, 2, 1})); // 7
    }
}
