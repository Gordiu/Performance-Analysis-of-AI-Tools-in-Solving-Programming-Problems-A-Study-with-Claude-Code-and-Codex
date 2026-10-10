from typing import List


def find_poisoned_duration(time_series: List[int], duration: int) -> int:
    total = 0
    poison_end = 0  # first second at which Ashe is no longer poisoned

    for attack in time_series:
        new_end = attack + duration
        # Count only the seconds not already covered by the previous poison.
        total += new_end - max(attack, poison_end)
        poison_end = new_end

    return total


# LeetCode requires this entry point; the logic lives in the function above.
class Solution:
    def findPoisonedDuration(self, timeSeries: List[int], duration: int) -> int:
        return find_poisoned_duration(timeSeries, duration)


if __name__ == "__main__":
    print(find_poisoned_duration([1, 4], 2))  # 4
    print(find_poisoned_duration([1, 2], 2))  # 3
