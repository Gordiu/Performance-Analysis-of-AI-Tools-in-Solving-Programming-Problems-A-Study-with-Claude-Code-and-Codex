from typing import List


def minimum_candies(ratings: List[int]) -> int:
    """Return the minimum number of candies required for the ratings."""
    number_of_children = len(ratings)
    candies = [1] * number_of_children

    for index in range(1, number_of_children):
        if ratings[index] > ratings[index - 1]:
            candies[index] = candies[index - 1] + 1

    for index in range(number_of_children - 2, -1, -1):
        if ratings[index] > ratings[index + 1]:
            candies[index] = max(candies[index], candies[index + 1] + 1)

    return sum(candies)


class Solution:
    def candy(self, ratings: List[int]) -> int:
        return minimum_candies(ratings)
