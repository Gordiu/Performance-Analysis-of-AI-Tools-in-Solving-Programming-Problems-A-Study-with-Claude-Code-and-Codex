/**
 * Walks the ratings once and tracks the current run of rising or falling
 * ratings, so the candy total is built in O(n) time and O(1) extra space.
 */
class CandyDistributor {
    private final int[] ratings;

    private long total;
    private int rising;   // length of the current strictly increasing run
    private int falling;  // length of the current strictly decreasing run
    private int peak;     // candies given to the top of the last rising run

    CandyDistributor(int[] ratings) {
        this.ratings = ratings.clone();
    }

    long minimumCandies() {
        if (ratings.length == 0) {
            return 0;
        }
        reset();
        for (int i = 1; i < ratings.length; i++) {
            step(ratings[i - 1], ratings[i]);
        }
        return total;
    }

    private void reset() {
        total = 1;
        rising = 0;
        falling = 0;
        peak = 1;
    }

    private void step(int previous, int current) {
        if (current > previous) {
            climb();
        } else if (current == previous) {
            flat();
        } else {
            descend();
        }
    }

    private void climb() {
        rising++;
        falling = 0;
        peak = rising + 1;
        total += peak;
    }

    private void flat() {
        rising = 0;
        falling = 0;
        peak = 1;
        total += 1;
    }

    private void descend() {
        rising = 0;
        falling++;
        total += falling;
        // The peak child needs more than the longest descent that follows it.
        if (peak <= falling) {
            total++;
        }
    }
}

public class Solution {
    public int candy(int[] ratings) {
        return (int) new CandyDistributor(ratings).minimumCandies();
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.candy(new int[]{1, 0, 2}));          // 5
        System.out.println(solution.candy(new int[]{1, 2, 2}));          // 4
        System.out.println(solution.candy(new int[]{1, 3, 2, 2, 1}));    // 7
        System.out.println(solution.candy(new int[]{5}));                // 1
        System.out.println(solution.candy(new int[]{1, 2, 87, 87, 87, 2, 1})); // 13
        System.out.println(solution.candy(new int[]{3, 2, 1, 0}));       // 10
    }
}
