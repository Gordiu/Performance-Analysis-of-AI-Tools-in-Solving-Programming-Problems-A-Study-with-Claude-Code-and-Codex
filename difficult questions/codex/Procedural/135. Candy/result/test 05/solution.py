from typing import List


def minimum_candies(ratings: List[int]) -> int:
    child_count = len(ratings)
    candies = [1] * child_count

    # Satisfy the rule in relation to each child's left neighbor.
    for index in range(1, child_count):
        if ratings[index] > ratings[index - 1]:
            candies[index] = candies[index - 1] + 1

    # Satisfy the rule in relation to each child's right neighbor.
    for index in range(child_count - 2, -1, -1):
        if ratings[index] > ratings[index + 1]:
            required_candies = candies[index + 1] + 1
            if required_candies > candies[index]:
                candies[index] = required_candies

    return sum(candies)


class Solution:
    def candy(self, ratings: List[int]) -> int:
        return minimum_candies(ratings)
