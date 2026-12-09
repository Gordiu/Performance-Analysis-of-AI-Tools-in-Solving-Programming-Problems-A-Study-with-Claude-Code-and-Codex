class Solution {
    public int candy(int[] ratings) {
        RatingLine line = new RatingLine(ratings);
        CandyAllocator allocator = new CandyAllocator(line);
        return allocator.allocate().total();
    }
}

class RatingLine {
    private final int[] ratings;

    RatingLine(int[] ratings) {
        this.ratings = ratings;
    }

    int length() {
        return ratings.length;
    }

    boolean isHigherThan(int child, int neighbor) {
        return ratings[child] > ratings[neighbor];
    }
}

class CandyAllocation {
    private final int[] candies;

    CandyAllocation(int size) {
        candies = new int[size];
        java.util.Arrays.fill(candies, 1);
    }

    int get(int index) {
        return candies[index];
    }

    void ensureMoreThan(int child, int neighbor) {
        if (candies[child] <= candies[neighbor]) {
            candies[child] = candies[neighbor] + 1;
        }
    }

    int total() {
        int sum = 0;
        for (int c : candies) {
            sum += c;
        }
        return sum;
    }
}

class CandyAllocator {
    private final RatingLine line;

    CandyAllocator(RatingLine line) {
        this.line = line;
    }

    CandyAllocation allocate() {
        CandyAllocation allocation = new CandyAllocation(line.length());
        passLeftToRight(allocation);
        passRightToLeft(allocation);
        return allocation;
    }

    private void passLeftToRight(CandyAllocation allocation) {
        for (int i = 1; i < line.length(); i++) {
            if (line.isHigherThan(i, i - 1)) {
                allocation.ensureMoreThan(i, i - 1);
            }
        }
    }

    private void passRightToLeft(CandyAllocation allocation) {
        for (int i = line.length() - 2; i >= 0; i--) {
            if (line.isHigherThan(i, i + 1)) {
                allocation.ensureMoreThan(i, i + 1);
            }
        }
    }
}
