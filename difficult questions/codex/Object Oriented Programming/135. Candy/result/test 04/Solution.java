import java.util.Arrays;

public class Solution {
    public int candy(int[] ratings) {
        return new CandyDistribution(ratings).minimumRequiredCandies();
    }

    private static final class CandyDistribution {
        private final int[] ratings;
        private final int[] candies;

        private CandyDistribution(int[] ratings) {
            this.ratings = ratings;
            this.candies = new int[ratings.length];
        }

        private int minimumRequiredCandies() {
            giveOneCandyToEveryChild();
            satisfyLeftNeighbors();
            satisfyRightNeighbors();
            return totalCandies();
        }

        private void giveOneCandyToEveryChild() {
            Arrays.fill(candies, 1);
        }

        private void satisfyLeftNeighbors() {
            for (int child = 1; child < ratings.length; child++) {
                if (ratings[child] > ratings[child - 1]) {
                    candies[child] = candies[child - 1] + 1;
                }
            }
        }

        private void satisfyRightNeighbors() {
            for (int child = ratings.length - 2; child >= 0; child--) {
                if (ratings[child] > ratings[child + 1]) {
                    candies[child] = Math.max(
                            candies[child],
                            candies[child + 1] + 1);
                }
            }
        }

        private int totalCandies() {
            int total = 0;

            for (int amount : candies) {
                total += amount;
            }

            return total;
        }
    }
}
