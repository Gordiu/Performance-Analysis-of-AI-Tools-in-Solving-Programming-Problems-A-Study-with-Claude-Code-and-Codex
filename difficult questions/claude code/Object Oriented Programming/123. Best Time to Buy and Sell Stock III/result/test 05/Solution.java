class Solution {
    public int maxProfit(int[] prices) {
        StockTrader trader = new StockTrader(2);
        for (int price : prices) {
            trader.onPrice(price);
        }
        return trader.getMaxProfit();
    }
}

/**
 * Tracks the best balances for a single transaction slot:
 * after buying (holding the stock) and after selling it.
 */
class TransactionSlot {
    private int afterBuy = Integer.MIN_VALUE;
    private int afterSell = 0;

    public void apply(int price, int profitBefore) {
        afterBuy = Math.max(afterBuy, profitBefore - price);
        afterSell = Math.max(afterSell, afterBuy + price);
    }

    public int getAfterSell() {
        return afterSell;
    }
}

/**
 * Chains a fixed number of transaction slots, where each slot builds
 * on the profit accumulated by the previous one.
 */
class StockTrader {
    private final TransactionSlot[] slots;

    public StockTrader(int maxTransactions) {
        slots = new TransactionSlot[maxTransactions];
        for (int i = 0; i < maxTransactions; i++) {
            slots[i] = new TransactionSlot();
        }
    }

    public void onPrice(int price) {
        int profitBefore = 0;
        for (TransactionSlot slot : slots) {
            slot.apply(price, profitBefore);
            profitBefore = slot.getAfterSell();
        }
    }

    public int getMaxProfit() {
        return slots[slots.length - 1].getAfterSell();
    }
}
