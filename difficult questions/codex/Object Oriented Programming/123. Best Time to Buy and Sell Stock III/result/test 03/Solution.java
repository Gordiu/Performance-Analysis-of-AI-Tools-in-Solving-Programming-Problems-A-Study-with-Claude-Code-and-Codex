public class Solution {
    private static final int MAX_TRANSACTIONS = 2;

    public int maxProfit(int[] prices) {
        if (prices == null || prices.length < 2) {
            return 0;
        }

        return new StockProfitCalculator(MAX_TRANSACTIONS).calculate(prices);
    }

    private static final class StockProfitCalculator {
        private final int transactionLimit;

        private StockProfitCalculator(int transactionLimit) {
            this.transactionLimit = transactionLimit;
        }

        private int calculate(int[] prices) {
            TradingState state = new TradingState(transactionLimit);

            for (int price : prices) {
                state.processDay(price);
            }

            return state.maximumRealizedProfit();
        }
    }

    private static final class TradingState {
        private static final int IMPOSSIBLE = Integer.MIN_VALUE / 2;

        private final int[] holdingProfit;
        private final int[] realizedProfit;

        private TradingState(int transactionLimit) {
            holdingProfit = new int[transactionLimit + 1];
            realizedProfit = new int[transactionLimit + 1];

            for (int transactions = 0; transactions <= transactionLimit; transactions++) {
                holdingProfit[transactions] = IMPOSSIBLE;
            }
        }

        private void processDay(int price) {
            for (int transactions = holdingProfit.length - 1; transactions >= 1; transactions--) {
                realizedProfit[transactions] = Math.max(
                        realizedProfit[transactions],
                        holdingProfit[transactions] + price
                );
                holdingProfit[transactions] = Math.max(
                        holdingProfit[transactions],
                        realizedProfit[transactions - 1] - price
                );
            }
        }

        private int maximumRealizedProfit() {
            return realizedProfit[realizedProfit.length - 1];
        }
    }
}
