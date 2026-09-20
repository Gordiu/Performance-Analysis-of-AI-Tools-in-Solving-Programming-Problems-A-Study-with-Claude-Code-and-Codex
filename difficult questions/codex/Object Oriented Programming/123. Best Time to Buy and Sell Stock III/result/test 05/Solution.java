public class Solution {
    public int maxProfit(int[] prices) {
        PriceHistory priceHistory = new PriceHistory(prices);
        ProfitStrategy strategy = new TwoTransactionProfitStrategy();
        return strategy.calculate(priceHistory);
    }

    private interface ProfitStrategy {
        int calculate(PriceHistory priceHistory);
    }

    private static final class PriceHistory {
        private final int[] prices;

        private PriceHistory(int[] prices) {
            this.prices = prices;
        }

        private boolean isEmpty() {
            return prices == null || prices.length == 0;
        }

        private int numberOfDays() {
            return prices.length;
        }

        private int priceOn(int day) {
            return prices[day];
        }
    }

    private static final class TwoTransactionProfitStrategy implements ProfitStrategy {
        @Override
        public int calculate(PriceHistory priceHistory) {
            if (priceHistory.isEmpty()) {
                return 0;
            }

            int firstPurchaseBalance = Integer.MIN_VALUE;
            int firstSaleProfit = 0;
            int secondPurchaseBalance = Integer.MIN_VALUE;
            int secondSaleProfit = 0;

            for (int day = 0; day < priceHistory.numberOfDays(); day++) {
                int price = priceHistory.priceOn(day);

                firstPurchaseBalance = Math.max(firstPurchaseBalance, -price);
                firstSaleProfit = Math.max(firstSaleProfit, firstPurchaseBalance + price);
                secondPurchaseBalance = Math.max(
                        secondPurchaseBalance,
                        firstSaleProfit - price);
                secondSaleProfit = Math.max(
                        secondSaleProfit,
                        secondPurchaseBalance + price);
            }

            return secondSaleProfit;
        }
    }
}
