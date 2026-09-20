public class Solution {
    private static final int MAX_TRANSACTIONS = 2;

    public int maxProfit(int[] prices) {
        TradingStrategy strategy = new LimitedTransactionStrategy(MAX_TRANSACTIONS);
        return strategy.calculateMaximumProfit(prices);
    }

    private interface TradingStrategy {
        int calculateMaximumProfit(int[] prices);
    }

    private static final class LimitedTransactionStrategy implements TradingStrategy {
        private final int transactionLimit;

        private LimitedTransactionStrategy(int transactionLimit) {
            this.transactionLimit = transactionLimit;
        }

        @Override
        public int calculateMaximumProfit(int[] prices) {
            TransactionState[] states = createStates();

            for (int price : prices) {
                for (int transaction = 1; transaction <= transactionLimit; transaction++) {
                    states[transaction].buy(price, states[transaction - 1].getProfitAfterSale());
                    states[transaction].sell(price);
                }
            }

            return states[transactionLimit].getProfitAfterSale();
        }

        private TransactionState[] createStates() {
            TransactionState[] states = new TransactionState[transactionLimit + 1];
            states[0] = TransactionState.initialState();

            for (int transaction = 1; transaction <= transactionLimit; transaction++) {
                states[transaction] = TransactionState.pendingTransaction();
            }

            return states;
        }
    }

    private static final class TransactionState {
        private int profitAfterPurchase;
        private int profitAfterSale;

        private TransactionState(int profitAfterPurchase, int profitAfterSale) {
            this.profitAfterPurchase = profitAfterPurchase;
            this.profitAfterSale = profitAfterSale;
        }

        private static TransactionState initialState() {
            return new TransactionState(0, 0);
        }

        private static TransactionState pendingTransaction() {
            return new TransactionState(Integer.MIN_VALUE, 0);
        }

        private void buy(int price, int previousSaleProfit) {
            profitAfterPurchase = Math.max(profitAfterPurchase, previousSaleProfit - price);
        }

        private void sell(int price) {
            profitAfterSale = Math.max(profitAfterSale, profitAfterPurchase + price);
        }

        private int getProfitAfterSale() {
            return profitAfterSale;
        }
    }
}
