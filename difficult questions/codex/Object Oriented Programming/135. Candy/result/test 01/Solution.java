public class Solution {
    public int candy(int[] ratings) {
        return new CandyDistributor(ratings).minimumCandies();
    }

    private static final class CandyDistributor {
        private final int[] ratings;
        private final int[] candies;

        private CandyDistributor(int[] ratings) {
            this.ratings = ratings;
            this.candies = new int[ratings.length];
        }

        private int minimumCandies() {
            assignFromLeftToRight();
            return adjustFromRightToLeftAndCount();
        }

        private void assignFromLeftToRight() {
            candies[0] = 1;

            for (int child = 1; child < ratings.length; child++) {
                candies[child] = 1;

                if (ratings[child] > ratings[child - 1]) {
                    candies[child] = candies[child - 1] + 1;
                }
            }
        }

        private int adjustFromRightToLeftAndCount() {
            int total = candies[ratings.length - 1];

            for (int child = ratings.length - 2; child >= 0; child--) {
                if (ratings[child] > ratings[child + 1]) {
                    candies[child] = Math.max(
                            candies[child],
                            candies[child + 1] + 1);
                }

                total += candies[child];
            }

            return total;
        }
    }
}
