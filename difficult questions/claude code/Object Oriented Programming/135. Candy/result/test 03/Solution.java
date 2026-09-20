/**
 * Computes the minimum number of candies using a single pass that tracks
 * ascending and descending runs of ratings (O(n) time, O(1) extra space).
 */
class CandyDistributor {
    private final int[] ratings;

    CandyDistributor(int[] ratings) {
        this.ratings = ratings;
    }

    int minimumCandies() {
        int total = 1;   // first child always gets one candy
        int up = 0;      // length of the current ascending run
        int down = 0;    // length of the current descending run
        int peak = 0;    // length of the ascending run leading to the last peak

        for (int i = 1; i < ratings.length; i++) {
            if (ratings[i] > ratings[i - 1]) {
                up++;
                peak = up;
                down = 0;
                total += 1 + up;
            } else if (ratings[i] == ratings[i - 1]) {
                up = 0;
                peak = 0;
                down = 0;
                total += 1;
            } else {
                up = 0;
                down++;
                // The peak child must exceed the descending run; bump it if needed.
                total += 1 + down - (peak >= down ? 1 : 0);
            }
        }
        return total;
    }
}

public class Solution {
    public int candy(int[] ratings) {
        return new CandyDistributor(ratings).minimumCandies();
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.candy(new int[]{1, 0, 2})); // 5
        System.out.println(solution.candy(new int[]{1, 2, 2})); // 4
    }
}
