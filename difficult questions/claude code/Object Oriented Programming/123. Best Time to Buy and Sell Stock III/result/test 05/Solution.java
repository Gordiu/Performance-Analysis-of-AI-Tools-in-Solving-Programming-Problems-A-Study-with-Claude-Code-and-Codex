public class Solution {

    public int maxProfit(int[] prices) {
        return new StockTrader(2).maxProfit(prices);
    }

    /**
     * Computes the maximum profit achievable with at most a given number of
     * transactions, tracking one state per transaction phase.
     */
    static class StockTrader {
        private final TransactionState[] states;

        StockTrader(int maxTransactions) {
            states = new TransactionState[maxTransactions];
            for (int i = 0; i < maxTransactions; i++) {
                states[i] = new TransactionState();
            }
        }

        int maxProfit(int[] prices) {
            for (TransactionState state : states) {
                state.reset();
            }
            for (int price : prices) {
                update(price);
            }
            return states.length == 0 ? 0 : states[states.length - 1].sellProfit();
        }

        private void update(int price) {
            int previousSell = 0;
            for (TransactionState state : states) {
                state.update(price, previousSell);
                previousSell = state.sellProfit();
            }
        }
    }

    /**
     * Best balances for a single transaction: after buying (holding a stock)
     * and after selling (holding cash).
     */
    static class TransactionState {
        private int buyBalance;
        private int sellBalance;

        TransactionState() {
            reset();
        }

        void reset() {
            buyBalance = Integer.MIN_VALUE;
            sellBalance = 0;
        }

        /**
         * @param price       today's price
         * @param profitSoFar profit secured by the previous transaction
         */
        void update(int price, int profitSoFar) {
            buyBalance = Math.max(buyBalance, profitSoFar - price);
            sellBalance = Math.max(sellBalance, buyBalance + price);
        }

        int sellProfit() {
            return sellBalance;
        }
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.maxProfit(new int[]{3, 3, 5, 0, 0, 3, 1, 4})); // 6
        System.out.println(solution.maxProfit(new int[]{1, 2, 3, 4, 5}));          // 4
        System.out.println(solution.maxProfit(new int[]{7, 6, 4, 3, 1}));          // 0
    }
}
