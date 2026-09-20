/**
 * Models a trader whose state evolves day by day.
 * Each field holds the best cash balance achievable in a given phase.
 */
class Trader {
    private int firstBuy;
    private int firstSell;
    private int secondBuy;
    private int secondSell;

    Trader() {
        firstBuy = Integer.MIN_VALUE;
        secondBuy = Integer.MIN_VALUE;
        firstSell = 0;
        secondSell = 0;
    }

    void observe(int price) {
        firstBuy = Math.max(firstBuy, -price);
        firstSell = Math.max(firstSell, firstBuy + price);
        secondBuy = Math.max(secondBuy, firstSell - price);
        secondSell = Math.max(secondSell, secondBuy + price);
    }

    int getMaxProfit() {
        return secondSell;
    }
}

/**
 * Computes the maximum profit with at most two transactions.
 */
class ProfitCalculator {
    private final int[] prices;

    ProfitCalculator(int[] prices) {
        this.prices = prices;
    }

    int calculate() {
        Trader trader = new Trader();
        for (int price : prices) {
            trader.observe(price);
        }
        return trader.getMaxProfit();
    }
}

class Solution {
    public int maxProfit(int[] prices) {
        return new ProfitCalculator(prices).calculate();
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.maxProfit(new int[]{3, 3, 5, 0, 0, 3, 1, 4})); // 6
        System.out.println(s.maxProfit(new int[]{1, 2, 3, 4, 5}));          // 4
        System.out.println(s.maxProfit(new int[]{7, 6, 4, 3, 1}));          // 0
    }
}
