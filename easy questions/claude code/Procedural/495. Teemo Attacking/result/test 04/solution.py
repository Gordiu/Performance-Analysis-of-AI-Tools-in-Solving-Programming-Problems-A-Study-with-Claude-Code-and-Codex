from typing import List


def find_poisoned_duration(time_series: List[int], duration: int) -> int:
    if not time_series:
        return 0

    total = 0

    # Each attack contributes until the next one resets the timer,
    # capped at the full duration.
    for i in range(1, len(time_series)):
        total += min(time_series[i] - time_series[i - 1], duration)

    # The last attack always runs for its full duration.
    return total + duration


# LeetCode requires this entry point; the logic lives in the function above.
class Solution:
    def findPoisonedDuration(self, timeSeries: List[int], duration: int) -> int:
        return find_poisoned_duration(timeSeries, duration)


if __name__ == "__main__":
    print(find_poisoned_duration([1, 4], 2))  # 4
    print(find_poisoned_duration([1, 2], 2))  # 3
