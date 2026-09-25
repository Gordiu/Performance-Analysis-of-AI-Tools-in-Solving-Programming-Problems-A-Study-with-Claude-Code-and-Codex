from typing import List


def calculate_minimum_candies(ratings: List[int]) -> int:
    """Calculate the minimum candies needed for the given ratings."""
    child_count = len(ratings)
    candies = [1] * child_count

    for index in range(1, child_count):
        if ratings[index] > ratings[index - 1]:
            candies[index] = candies[index - 1] + 1

    for index in range(child_count - 2, -1, -1):
        if ratings[index] > ratings[index + 1]:
            candies[index] = max(candies[index], candies[index + 1] + 1)

    return sum(candies)


class Solution:
    def candy(self, ratings: List[int]) -> int:
        return calculate_minimum_candies(ratings)
