from typing import List


def max_profit_two_transactions(prices: List[int]) -> int:
    # States after processing each day:
    # buy1  - best balance after the first purchase
    # sell1 - best balance after the first sale
    # buy2  - best balance after the second purchase
    # sell2 - best balance after the second sale
    buy1 = -prices[0]
    sell1 = 0
    buy2 = -prices[0]
    sell2 = 0

    for i in range(1, len(prices)):
        price = prices[i]
        buy1 = max(buy1, -price)
        sell1 = max(sell1, buy1 + price)
        buy2 = max(buy2, sell1 - price)
        sell2 = max(sell2, buy2 + price)

    return sell2


# Wrapper required by LeetCode; the logic lives in the procedural function above.
class Solution:
    def maxProfit(self, prices: List[int]) -> int:
        return max_profit_two_transactions(prices)
