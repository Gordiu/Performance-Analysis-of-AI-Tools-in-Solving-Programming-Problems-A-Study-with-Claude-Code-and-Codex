from typing import List


def calculate_max_profit(prices: List[int]) -> int:
    """Return the best profit obtainable with at most two transactions."""
    first_buy = float("-inf")
    first_sell = 0
    second_buy = float("-inf")
    second_sell = 0

    for price in prices:
        first_buy = max(first_buy, -price)
        first_sell = max(first_sell, first_buy + price)
        second_buy = max(second_buy, first_sell - price)
        second_sell = max(second_sell, second_buy + price)

    return int(second_sell)


class Solution:
    def maxProfit(self, prices: List[int]) -> int:
        return calculate_max_profit(prices)
