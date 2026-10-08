from typing import List


class Solution:
    def findPoisonedDuration(self, timeSeries: List[int], duration: int) -> int:
        if not timeSeries or duration <= 0:
            return 0

        total_poisoned_time = 0

        for index in range(1, len(timeSeries)):
            interval_between_attacks = timeSeries[index] - timeSeries[index - 1]
            total_poisoned_time += min(duration, interval_between_attacks)

        # The final attack always contributes its complete duration.
        return total_poisoned_time + duration
