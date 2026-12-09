class Solution {
    public int maxProfit(int[] prices) {
        TradingStrategy strategy = new LimitedTransactionStrategy(2);
        return strategy.computeMaxProfit(prices);
    }
}

interface TradingStrategy {
    int computeMaxProfit(int[] prices);
}

class Transaction {
    private int bestBuyBalance;
    private int bestSellBalance;

    Transaction() {
        this.bestBuyBalance = Integer.MIN_VALUE;
        this.bestSellBalance = 0;
    }

    void update(int price, int previousSellBalance) {
        bestBuyBalance = Math.max(bestBuyBalance, previousSellBalance - price);
        bestSellBalance = Math.max(bestSellBalance, bestBuyBalance + price);
    }

    int getBestSellBalance() {
        return bestSellBalance;
    }
}

class LimitedTransactionStrategy implements TradingStrategy {
    private final int maxTransactions;

    LimitedTransactionStrategy(int maxTransactions) {
        this.maxTransactions = maxTransactions;
    }

    @Override
    public int computeMaxProfit(int[] prices) {
        if (prices == null || prices.length < 2 || maxTransactions <= 0) {
            return 0;
        }

        Transaction[] transactions = createTransactions();

        for (int price : prices) {
            int previousSellBalance = 0;
            for (Transaction transaction : transactions) {
                transaction.update(price, previousSellBalance);
                previousSellBalance = transaction.getBestSellBalance();
            }
        }

        return transactions[transactions.length - 1].getBestSellBalance();
    }

    private Transaction[] createTransactions() {
        Transaction[] transactions = new Transaction[maxTransactions];
        for (int i = 0; i < maxTransactions; i++) {
            transactions[i] = new Transaction();
        }
        return transactions;
    }
}
