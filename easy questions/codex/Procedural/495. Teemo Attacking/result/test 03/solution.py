from typing import List


class Solution:
    def findPoisonedDuration(self, timeSeries: List[int], duration: int) -> int:
        if not timeSeries:
            return 0

        total_duration = 0

        for index in range(1, len(timeSeries)):
            time_between_attacks = timeSeries[index] - timeSeries[index - 1]
            total_duration += min(time_between_attacks, duration)

        return total_duration + duration
