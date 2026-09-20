public class Solution {
    public int maxProfit(int[] prices) {
        return new StockProfitCalculator(2).calculate(prices);
    }

    private static final class StockProfitCalculator {
        private final int maximumTransactions;

        private StockProfitCalculator(int maximumTransactions) {
            this.maximumTransactions = maximumTransactions;
        }

        private int calculate(int[] prices) {
            int[] profitAfterBuying = new int[maximumTransactions + 1];
            int[] profitAfterSelling = new int[maximumTransactions + 1];

            for (int transaction = 1; transaction <= maximumTransactions; transaction++) {
                profitAfterBuying[transaction] = Integer.MIN_VALUE;
            }

            for (int price : prices) {
                for (int transaction = 1; transaction <= maximumTransactions; transaction++) {
                    profitAfterBuying[transaction] = Math.max(
                            profitAfterBuying[transaction],
                            profitAfterSelling[transaction - 1] - price);

                    profitAfterSelling[transaction] = Math.max(
                            profitAfterSelling[transaction],
                            profitAfterBuying[transaction] + price);
                }
            }

            return profitAfterSelling[maximumTransactions];
        }
    }
}
