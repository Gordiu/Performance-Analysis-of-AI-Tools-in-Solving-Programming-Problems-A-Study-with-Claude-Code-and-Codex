/**
 * 123. Best Time to Buy and Sell Stock III
 *
 * Object-Oriented solution: the trading logic is modelled as a small state
 * machine (TradingState) that is fed one price per day by the Solution class.
 */
class TradingState {
    private static final int MAX_TRANSACTIONS = 2;

    // cash[k]  -> best balance after completing k sells (holding no stock)
    // stock[k] -> best balance while holding the stock bought for transaction k+1
    private final int[] cash = new int[MAX_TRANSACTIONS + 1];
    private final int[] stock = new int[MAX_TRANSACTIONS + 1];

    TradingState() {
        for (int k = 0; k < MAX_TRANSACTIONS; k++) {
            stock[k] = Integer.MIN_VALUE;
        }
    }

    /** Updates every state with the price of a new day. */
    void processPrice(int price) {
        // Iterate backwards so each transaction uses the previous day's values.
        for (int k = MAX_TRANSACTIONS; k >= 1; k--) {
            cash[k] = Math.max(cash[k], stock[k - 1] + price);   // sell
            stock[k - 1] = Math.max(stock[k - 1], cash[k - 1] - price); // buy
        }
    }

    int getMaxProfit() {
        int best = 0;
        for (int k = 0; k <= MAX_TRANSACTIONS; k++) {
            best = Math.max(best, cash[k]);
        }
        return best;
    }
}

class Solution {
    public int maxProfit(int[] prices) {
        if (prices == null || prices.length < 2) {
            return 0;
        }
        TradingState state = new TradingState();
        for (int price : prices) {
            state.processPrice(price);
        }
        return state.getMaxProfit();
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.maxProfit(new int[]{3, 3, 5, 0, 0, 3, 1, 4})); // 6
        System.out.println(solution.maxProfit(new int[]{1, 2, 3, 4, 5}));          // 4
        System.out.println(solution.maxProfit(new int[]{7, 6, 4, 3, 1}));          // 0
    }
}
