from typing import List


def max_profit_at_most_two(prices: List[int]) -> int:
    buy1 = -prices[0]
    sell1 = 0
    buy2 = -prices[0]
    sell2 = 0

    for price in prices[1:]:
        buy1 = max(buy1, -price)
        sell1 = max(sell1, buy1 + price)
        buy2 = max(buy2, sell1 - price)
        sell2 = max(sell2, buy2 + price)

    return sell2


# LeetCode entry point: delegates to the procedural function above.
class Solution:
    def maxProfit(self, prices: List[int]) -> int:
        return max_profit_at_most_two(prices)
