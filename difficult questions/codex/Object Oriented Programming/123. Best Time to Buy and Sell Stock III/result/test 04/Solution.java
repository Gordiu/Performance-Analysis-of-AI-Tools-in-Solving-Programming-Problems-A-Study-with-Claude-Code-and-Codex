public class Solution {
    private static final int MAX_TRANSACTIONS = 2;

    public int maxProfit(int[] prices) {
        return new ProfitCalculator(MAX_TRANSACTIONS).calculate(prices);
    }

    private static final class ProfitCalculator {
        private final int transactionLimit;

        private ProfitCalculator(int transactionLimit) {
            this.transactionLimit = transactionLimit;
        }

        private int calculate(int[] prices) {
            TransactionState state = new TransactionState(transactionLimit);

            for (int price : prices) {
                state.processPrice(price);
            }

            return state.getMaximumProfit();
        }
    }

    private static final class TransactionState {
        private final int transactionLimit;
        private final int[] profitAfterBuy;
        private final int[] profitAfterSell;

        private TransactionState(int transactionLimit) {
            this.transactionLimit = transactionLimit;
            this.profitAfterBuy = new int[transactionLimit + 1];
            this.profitAfterSell = new int[transactionLimit + 1];

            for (int transaction = 1; transaction <= transactionLimit; transaction++) {
                profitAfterBuy[transaction] = Integer.MIN_VALUE;
            }
        }

        private void processPrice(int price) {
            for (int transaction = 1; transaction <= transactionLimit; transaction++) {
                profitAfterBuy[transaction] = Math.max(
                        profitAfterBuy[transaction],
                        profitAfterSell[transaction - 1] - price);

                profitAfterSell[transaction] = Math.max(
                        profitAfterSell[transaction],
                        profitAfterBuy[transaction] + price);
            }
        }

        private int getMaximumProfit() {
            return profitAfterSell[transactionLimit];
        }
    }
}
