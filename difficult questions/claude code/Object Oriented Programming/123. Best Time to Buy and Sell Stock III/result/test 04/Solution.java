class Solution {
    private static final int MAX_TRANSACTIONS = 2;

    public int maxProfit(int[] prices) {
        TradingStrategy strategy = new TradingStrategy(MAX_TRANSACTIONS);
        for (int price : prices) {
            strategy.processDay(price);
        }
        return strategy.getMaxProfit();
    }
}

/**
 * Represents the best balance achievable for one transaction slot:
 * the balance after buying (holding) and after selling (not holding).
 */
class Transaction {
    private int holdingBalance = Integer.MIN_VALUE;
    private int soldBalance = 0;

    public void update(int price, int previousSoldBalance) {
        holdingBalance = Math.max(holdingBalance, previousSoldBalance - price);
        soldBalance = Math.max(soldBalance, holdingBalance + price);
    }

    public int getSoldBalance() {
        return soldBalance;
    }
}

/**
 * Chains a fixed number of transactions, where each one starts
 * from the profit already realized by the previous one.
 */
class TradingStrategy {
    private final Transaction[] transactions;

    public TradingStrategy(int maxTransactions) {
        transactions = new Transaction[maxTransactions];
        for (int i = 0; i < maxTransactions; i++) {
            transactions[i] = new Transaction();
        }
    }

    public void processDay(int price) {
        int previousSoldBalance = 0;
        for (Transaction transaction : transactions) {
            transaction.update(price, previousSoldBalance);
            previousSoldBalance = transaction.getSoldBalance();
        }
    }

    public int getMaxProfit() {
        return transactions[transactions.length - 1].getSoldBalance();
    }
}
