from typing import List


def max_profit_two_transactions(prices: List[int]) -> int:
    buy_one = -prices[0]
    sell_one = 0
    buy_two = -prices[0]
    sell_two = 0

    for i in range(1, len(prices)):
        price = prices[i]
        buy_one = max(buy_one, -price)
        sell_one = max(sell_one, buy_one + price)
        buy_two = max(buy_two, sell_one - price)
        sell_two = max(sell_two, buy_two + price)

    return sell_two


# Wrapper required by LeetCode; all logic lives in the procedural function above.
class Solution:
    def maxProfit(self, prices: List[int]) -> int:
        return max_profit_two_transactions(prices)
