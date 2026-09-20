import java.util.Arrays;

public class Solution {
    public int candy(int[] ratings) {
        return new CandyDistributor(ratings).minimumCandies();
    }

    private static final class CandyDistributor {
        private final int[] ratings;
        private final int[] candies;

        private CandyDistributor(int[] ratings) {
            if (ratings == null || ratings.length == 0) {
                throw new IllegalArgumentException("Ratings must not be null or empty.");
            }

            this.ratings = ratings;
            this.candies = new int[ratings.length];
            Arrays.fill(this.candies, 1);
        }

        private int minimumCandies() {
            distributeFromLeftToRight();
            distributeFromRightToLeft();
            return totalCandies();
        }

        private void distributeFromLeftToRight() {
            for (int child = 1; child < ratings.length; child++) {
                if (ratings[child] > ratings[child - 1]) {
                    candies[child] = candies[child - 1] + 1;
                }
            }
        }

        private void distributeFromRightToLeft() {
            for (int child = ratings.length - 2; child >= 0; child--) {
                if (ratings[child] > ratings[child + 1]) {
                    candies[child] = Math.max(candies[child], candies[child + 1] + 1);
                }
            }
        }

        private int totalCandies() {
            int total = 0;
            for (int candyCount : candies) {
                total += candyCount;
            }
            return total;
        }
    }
}
