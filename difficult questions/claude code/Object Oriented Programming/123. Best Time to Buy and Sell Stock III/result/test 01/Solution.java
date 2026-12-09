class Solution {
    public int maxProfit(int[] prices) {
        Trader trader = new Trader(2);
        for (int price : prices) {
            trader.processDay(price);
        }
        return trader.getBestProfit();
    }
}

/**
 * Represents one buy/sell transaction. Keeps the best balance achievable
 * while holding the stock and after selling it, building on the profit
 * obtained by the previous transactions.
 */
class Transaction {
    private int holding = Integer.MIN_VALUE;
    private int sold = 0;

    public void update(int price, int previousProfit) {
        holding = Math.max(holding, previousProfit - price);
        sold = Math.max(sold, holding + price);
    }

    public int getProfit() {
        return sold;
    }
}

/**
 * Manages a limited number of sequential transactions and feeds each
 * day's price through them in order.
 */
class Trader {
    private final Transaction[] transactions;

    public Trader(int maxTransactions) {
        transactions = new Transaction[maxTransactions];
        for (int i = 0; i < maxTransactions; i++) {
            transactions[i] = new Transaction();
        }
    }

    public void processDay(int price) {
        int previousProfit = 0;
        for (Transaction transaction : transactions) {
            transaction.update(price, previousProfit);
            previousProfit = transaction.getProfit();
        }
    }

    public int getBestProfit() {
        return transactions[transactions.length - 1].getProfit();
    }
}
