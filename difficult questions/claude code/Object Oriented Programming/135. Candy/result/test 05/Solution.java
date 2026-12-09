class Solution {
    public int candy(int[] ratings) {
        ChildrenLine line = new ChildrenLine(ratings);
        CandyDistribution distribution = new CandyDistribution(line);
        return distribution.minimumTotal();
    }
}

class ChildrenLine {
    private final int[] ratings;

    ChildrenLine(int[] ratings) {
        this.ratings = ratings;
    }

    int size() {
        return ratings.length;
    }

    boolean outranks(int child, int neighbor) {
        return ratings[child] > ratings[neighbor];
    }
}

class CandyDistribution {
    private final ChildrenLine line;
    private final int[] candies;

    CandyDistribution(ChildrenLine line) {
        this.line = line;
        this.candies = new int[line.size()];
        java.util.Arrays.fill(candies, 1);
    }

    int minimumTotal() {
        rewardOverLeftNeighbor();
        rewardOverRightNeighbor();
        return sum();
    }

    private void rewardOverLeftNeighbor() {
        for (int i = 1; i < line.size(); i++) {
            if (line.outranks(i, i - 1)) {
                candies[i] = candies[i - 1] + 1;
            }
        }
    }

    private void rewardOverRightNeighbor() {
        for (int i = line.size() - 2; i >= 0; i--) {
            if (line.outranks(i, i + 1)) {
                candies[i] = Math.max(candies[i], candies[i + 1] + 1);
            }
        }
    }

    private int sum() {
        int total = 0;
        for (int count : candies) {
            total += count;
        }
        return total;
    }
}
