/**
 * 123. Best Time to Buy and Sell Stock III
 *
 * Object-Oriented solution: each transaction is modelled by a Transaction
 * object (buy + sell stage) and chained to the previous one. A StockTrader
 * feeds every daily price through the chain.
 */
class Transaction {
    private int bestAfterBuy = Integer.MIN_VALUE; // best balance while holding the stock
    private int bestAfterSell = 0;                // best balance after selling

    /**
     * Processes one day's price.
     *
     * @param price          today's price
     * @param balanceBefore  best balance available before this transaction starts
     * @return the best balance after this transaction's sell stage
     */
    int process(int price, int balanceBefore) {
        bestAfterBuy = Math.max(bestAfterBuy, balanceBefore - price);
        bestAfterSell = Math.max(bestAfterSell, bestAfterBuy + price);
        return bestAfterSell;
    }

    int getBestAfterSell() {
        return bestAfterSell;
    }
}

class StockTrader {
    private final Transaction[] transactions;

    StockTrader(int maxTransactions) {
        transactions = new Transaction[maxTransactions];
        for (int i = 0; i < maxTransactions; i++) {
            transactions[i] = new Transaction();
        }
    }

    void onNewPrice(int price) {
        int balance = 0;
        for (Transaction transaction : transactions) {
            balance = transaction.process(price, balance);
        }
    }

    int getMaxProfit() {
        return transactions.length == 0 ? 0 : transactions[transactions.length - 1].getBestAfterSell();
    }
}

class Solution {
    private static final int MAX_TRANSACTIONS = 2;

    public int maxProfit(int[] prices) {
        if (prices == null || prices.length < 2) {
            return 0;
        }
        StockTrader trader = new StockTrader(MAX_TRANSACTIONS);
        for (int price : prices) {
            trader.onNewPrice(price);
        }
        return trader.getMaxProfit();
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.maxProfit(new int[]{3, 3, 5, 0, 0, 3, 1, 4})); // 6
        System.out.println(solution.maxProfit(new int[]{1, 2, 3, 4, 5}));          // 4
        System.out.println(solution.maxProfit(new int[]{7, 6, 4, 3, 1}));          // 0
    }
}
