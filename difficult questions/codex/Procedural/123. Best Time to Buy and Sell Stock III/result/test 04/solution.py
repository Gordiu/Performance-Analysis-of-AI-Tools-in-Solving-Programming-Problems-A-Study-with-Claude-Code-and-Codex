from typing import List


class Solution:
    def maxProfit(self, prices: List[int]) -> int:
        first_buy = -prices[0]
        first_sale = 0
        second_buy = -prices[0]
        second_sale = 0

        for price in prices[1:]:
            first_buy = max(first_buy, -price)
            first_sale = max(first_sale, first_buy + price)
            second_buy = max(second_buy, first_sale - price)
            second_sale = max(second_sale, second_buy + price)

        return second_sale
