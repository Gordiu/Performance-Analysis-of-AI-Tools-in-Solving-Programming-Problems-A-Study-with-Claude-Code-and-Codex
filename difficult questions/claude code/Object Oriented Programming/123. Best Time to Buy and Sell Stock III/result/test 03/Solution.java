class Solution {
    public int maxProfit(int[] prices) {
        TradingStrategy strategy = new LimitedTransactionStrategy(2);
        return strategy.computeMaxProfit(prices);
    }
}

interface TradingStrategy {
    int computeMaxProfit(int[] prices);
}

class LimitedTransactionStrategy implements TradingStrategy {
    private final int maxTransactions;

    LimitedTransactionStrategy(int maxTransactions) {
        this.maxTransactions = maxTransactions;
    }

    @Override
    public int computeMaxProfit(int[] prices) {
        if (prices == null || prices.length < 2 || maxTransactions == 0) {
            return 0;
        }

        TransactionState[] states = new TransactionState[maxTransactions];
        for (int i = 0; i < maxTransactions; i++) {
            states[i] = new TransactionState();
        }

        for (int price : prices) {
            int previousSellProfit = 0;
            for (TransactionState state : states) {
                state.update(price, previousSellProfit);
                previousSellProfit = state.getSellProfit();
            }
        }

        return states[maxTransactions - 1].getSellProfit();
    }
}

class TransactionState {
    private int buyBalance = Integer.MIN_VALUE;
    private int sellProfit = 0;

    void update(int price, int previousSellProfit) {
        buyBalance = Math.max(buyBalance, previousSellProfit - price);
        sellProfit = Math.max(sellProfit, buyBalance + price);
    }

    int getSellProfit() {
        return sellProfit;
    }
}
