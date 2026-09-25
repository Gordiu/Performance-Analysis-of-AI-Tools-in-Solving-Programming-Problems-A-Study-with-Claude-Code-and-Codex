from typing import List


def min_candies(ratings: List[int]) -> int:
    n = len(ratings)
    candies = [1] * n

    # Left to right: a child rated higher than the left neighbor gets one more.
    for i in range(1, n):
        if ratings[i] > ratings[i - 1]:
            candies[i] = candies[i - 1] + 1

    # Right to left: a child rated higher than the right neighbor must also
    # beat that neighbor, keeping the larger of both requirements.
    for i in range(n - 2, -1, -1):
        if ratings[i] > ratings[i + 1] and candies[i] <= candies[i + 1]:
            candies[i] = candies[i + 1] + 1

    return sum(candies)


# Wrapper required by LeetCode; all logic lives in the procedural function above.
class Solution:
    def candy(self, ratings: List[int]) -> int:
        return min_candies(ratings)
