import java.util.Arrays;

/**
 * A line of children, each with a rating, that receives candies.
 * Encapsulates the candy allocation and the rules that validate it.
 */
class ChildrenLine {
    private final int[] ratings;
    private final int[] candies;

    ChildrenLine(int[] ratings) {
        this.ratings = ratings.clone();
        this.candies = new int[ratings.length];
        Arrays.fill(this.candies, 1); // rule 1: at least one candy each
    }

    int size() {
        return ratings.length;
    }

    boolean ratesHigher(int child, int neighbor) {
        return ratings[child] > ratings[neighbor];
    }

    int candiesOf(int child) {
        return candies[child];
    }

    void raiseCandies(int child, int minimum) {
        if (candies[child] < minimum) {
            candies[child] = minimum;
        }
    }

    long totalCandies() {
        long total = 0;
        for (int c : candies) {
            total += c;
        }
        return total;
    }
}

/**
 * Strategy that distributes candies with two sweeps over the line:
 * the left-to-right sweep honors the left neighbor, the right-to-left sweep
 * honors the right neighbor while keeping what the first sweep guaranteed.
 * Time O(n), extra space O(n).
 */
class TwoPassDistributor {
    long distribute(ChildrenLine line) {
        sweepLeftToRight(line);
        sweepRightToLeft(line);
        return line.totalCandies();
    }

    private void sweepLeftToRight(ChildrenLine line) {
        for (int i = 1; i < line.size(); i++) {
            if (line.ratesHigher(i, i - 1)) {
                line.raiseCandies(i, line.candiesOf(i - 1) + 1);
            }
        }
    }

    private void sweepRightToLeft(ChildrenLine line) {
        for (int i = line.size() - 2; i >= 0; i--) {
            if (line.ratesHigher(i, i + 1)) {
                line.raiseCandies(i, line.candiesOf(i + 1) + 1);
            }
        }
    }
}

public class Solution {
    public int candy(int[] ratings) {
        ChildrenLine line = new ChildrenLine(ratings);
        return (int) new TwoPassDistributor().distribute(line);
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.candy(new int[]{1, 0, 2}));       // 5
        System.out.println(solution.candy(new int[]{1, 2, 2}));       // 4
        System.out.println(solution.candy(new int[]{1, 3, 2, 2, 1})); // 7
        System.out.println(solution.candy(new int[]{5}));             // 1
    }
}
