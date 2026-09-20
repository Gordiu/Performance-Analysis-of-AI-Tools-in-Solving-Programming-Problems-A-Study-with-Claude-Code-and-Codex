import java.util.Arrays;

/**
 * Distributes candies to children in a line according to their ratings.
 * Rules: every child gets at least one candy, and a child with a higher
 * rating than a neighbor gets more candies than that neighbor.
 */
class CandyDistributor {
    private final int[] ratings;
    private final int[] candies;

    CandyDistributor(int[] ratings) {
        this.ratings = ratings;
        this.candies = new int[ratings.length];
        Arrays.fill(this.candies, 1);
    }

    int minimumCandies() {
        distributeLeftToRight();
        distributeRightToLeft();
        return totalCandies();
    }

    // Satisfies the constraint against the left neighbor.
    private void distributeLeftToRight() {
        for (int i = 1; i < ratings.length; i++) {
            if (ratings[i] > ratings[i - 1]) {
                candies[i] = candies[i - 1] + 1;
            }
        }
    }

    // Satisfies the constraint against the right neighbor without breaking the left one.
    private void distributeRightToLeft() {
        for (int i = ratings.length - 2; i >= 0; i--) {
            if (ratings[i] > ratings[i + 1]) {
                candies[i] = Math.max(candies[i], candies[i + 1] + 1);
            }
        }
    }

    private int totalCandies() {
        int total = 0;
        for (int c : candies) {
            total += c;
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
