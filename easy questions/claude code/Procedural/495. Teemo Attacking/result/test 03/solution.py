from typing import List


def find_poisoned_duration(time_series: List[int], duration: int) -> int:
    total = 0

    for i in range(len(time_series) - 1):
        gap = time_series[i + 1] - time_series[i]
        if gap < duration:
            total += gap
        else:
            total += duration

    # The last attack always runs for its full duration.
    total += duration

    return total


# LeetCode requires this entry point; the logic lives in the function above.
class Solution:
    def findPoisonedDuration(self, timeSeries: List[int], duration: int) -> int:
        return find_poisoned_duration(timeSeries, duration)


if __name__ == "__main__":
    print(find_poisoned_duration([1, 4], 2))  # 4
    print(find_poisoned_duration([1, 2], 2))  # 3
