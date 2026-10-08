from typing import List


def find_poisoned_duration(time_series: List[int], duration: int) -> int:
    total_poisoned_time = 0

    for index in range(1, len(time_series)):
        time_between_attacks = time_series[index] - time_series[index - 1]
        total_poisoned_time += min(time_between_attacks, duration)

    if time_series:
        total_poisoned_time += duration

    return total_poisoned_time


class Solution:
    def findPoisonedDuration(self, timeSeries: List[int], duration: int) -> int:
        return find_poisoned_duration(timeSeries, duration)
