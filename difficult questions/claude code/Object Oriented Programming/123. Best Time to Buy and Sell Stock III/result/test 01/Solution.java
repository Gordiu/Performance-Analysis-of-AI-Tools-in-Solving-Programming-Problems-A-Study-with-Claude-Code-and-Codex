public class Solution {
    public int maxProfit(int[] prices) {
        TradingStrategy strategy = new TradingStrategy(2);
        for (int price : prices) {
            strategy.observe(price);
        }
        return strategy.getMaxProfit();
    }

    /**
     * A single transaction slot (one buy followed by one sell). It tracks the
     * best cash balance while holding the stock and after selling it, given
     * the profit already secured by the previous transaction.
     */
    private static final class Transaction {
        private int balanceAfterBuy = Integer.MIN_VALUE;
        private int balanceAfterSell = 0;

        void update(int price, int profitBeforeThisTransaction) {
            balanceAfterBuy = Math.max(balanceAfterBuy, profitBeforeThisTransaction - price);
            balanceAfterSell = Math.max(balanceAfterSell, balanceAfterBuy + price);
        }

        int getProfit() {
            return balanceAfterSell;
        }
    }

    /**
     * Chains a fixed number of transactions together and feeds each daily
     * price through them in order, so that transaction k builds upon the
     * profit of transaction k-1.
     */
    private static final class TradingStrategy {
        private final Transaction[] transactions;

        TradingStrategy(int maxTransactions) {
            this.transactions = new Transaction[maxTransactions];
            for (int i = 0; i < maxTransactions; i++) {
                transactions[i] = new Transaction();
            }
        }

        void observe(int price) {
            int previousProfit = 0;
            for (Transaction transaction : transactions) {
                transaction.update(price, previousProfit);
                previousProfit = transaction.getProfit();
            }
        }

        int getMaxProfit() {
            return transactions[transactions.length - 1].getProfit();
        }
    }
}
