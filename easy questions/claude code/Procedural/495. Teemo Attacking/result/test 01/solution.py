from typing import List


def find_poisoned_duration(time_series: List[int], duration: int) -> int:
    total = 0
    for i in range(len(time_series) - 1):
        gap = time_series[i + 1] - time_series[i]
        if gap < duration:
            total += gap
        else:
            total += duration
    return total + duration


class Solution:
    def findPoisonedDuration(self, timeSeries: List[int], duration: int) -> int:
        return find_poisoned_duration(timeSeries, duration)


if __name__ == "__main__":
    print(find_poisoned_duration([1, 4], 2))  # 4
    print(find_poisoned_duration([1, 2], 2))  # 3
