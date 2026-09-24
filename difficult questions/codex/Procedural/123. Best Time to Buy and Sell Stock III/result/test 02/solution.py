from typing import List


def calculate_max_profit(prices: List[int]) -> int:
    """Return the largest profit obtainable with at most two transactions."""
    first_purchase = float("-inf")
    first_sale = 0
    second_purchase = float("-inf")
    second_sale = 0

    for price in prices:
        first_purchase = max(first_purchase, -price)
        first_sale = max(first_sale, first_purchase + price)
        second_purchase = max(second_purchase, first_sale - price)
        second_sale = max(second_sale, second_purchase + price)

    return int(second_sale)


class Solution:
    def maxProfit(self, prices: List[int]) -> int:
        return calculate_max_profit(prices)
