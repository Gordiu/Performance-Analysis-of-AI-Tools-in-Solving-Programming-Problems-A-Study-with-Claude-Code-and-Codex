from typing import List


def find_poisoned_duration(time_series: List[int], duration: int) -> int:
    total = 0
    poison_end = 0  # first second at which Ashe is no longer poisoned
    for attack in time_series:
        new_end = attack + duration
        if attack >= poison_end:
            total += duration
        else:
            total += new_end - poison_end
        poison_end = new_end
    return total


class Solution:
    def findPoisonedDuration(self, timeSeries: List[int], duration: int) -> int:
        return find_poisoned_duration(timeSeries, duration)


if __name__ == "__main__":
    print(find_poisoned_duration([1, 4], 2))  # 4
    print(find_poisoned_duration([1, 2], 2))  # 3
