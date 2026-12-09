class Solution {
    public int candy(int[] ratings) {
        ChildLine line = new ChildLine(ratings);
        CandyDistributor distributor = new CandyDistributor(line);
        return distributor.minimumCandies();
    }
}

class ChildLine {
    private final int[] ratings;

    ChildLine(int[] ratings) {
        this.ratings = ratings;
    }

    int size() {
        return ratings.length;
    }

    boolean ratedHigherThanLeft(int index) {
        return index > 0 && ratings[index] > ratings[index - 1];
    }

    boolean ratedHigherThanRight(int index) {
        return index < ratings.length - 1 && ratings[index] > ratings[index + 1];
    }
}

class CandyDistributor {
    private final ChildLine line;
    private final int[] candies;

    CandyDistributor(ChildLine line) {
        this.line = line;
        this.candies = new int[line.size()];
    }

    int minimumCandies() {
        giveEachChildOneCandy();
        satisfyLeftNeighbors();
        satisfyRightNeighbors();
        return totalCandies();
    }

    private void giveEachChildOneCandy() {
        for (int i = 0; i < candies.length; i++) {
            candies[i] = 1;
        }
    }

    private void satisfyLeftNeighbors() {
        for (int i = 1; i < candies.length; i++) {
            if (line.ratedHigherThanLeft(i)) {
                candies[i] = candies[i - 1] + 1;
            }
        }
    }

    private void satisfyRightNeighbors() {
        for (int i = candies.length - 2; i >= 0; i--) {
            if (line.ratedHigherThanRight(i)) {
                candies[i] = Math.max(candies[i], candies[i + 1] + 1);
            }
        }
    }

    private int totalCandies() {
        int total = 0;
        for (int count : candies) {
            total += count;
        }
        return total;
    }
}
