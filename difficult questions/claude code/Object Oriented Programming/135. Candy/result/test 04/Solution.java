class Solution {
    public int candy(int[] ratings) {
        CandyDistributor distributor = new CandyDistributor(ratings);
        return distributor.minimumCandies();
    }
}

class CandyDistributor {
    private final int[] ratings;
    private final int[] candies;

    CandyDistributor(int[] ratings) {
        this.ratings = ratings;
        this.candies = new int[ratings.length];
    }

    int minimumCandies() {
        giveEveryoneOne();
        satisfyLeftNeighbors();
        satisfyRightNeighbors();
        return totalCandies();
    }

    private void giveEveryoneOne() {
        java.util.Arrays.fill(candies, 1);
    }

    private void satisfyLeftNeighbors() {
        for (int i = 1; i < ratings.length; i++) {
            if (ratings[i] > ratings[i - 1]) {
                candies[i] = candies[i - 1] + 1;
            }
        }
    }

    private void satisfyRightNeighbors() {
        for (int i = ratings.length - 2; i >= 0; i--) {
            if (ratings[i] > ratings[i + 1]) {
                candies[i] = Math.max(candies[i], candies[i + 1] + 1);
            }
        }
    }

    private int totalCandies() {
        int total = 0;
        for (int candy : candies) {
            total += candy;
        }
        return total;
    }
}
