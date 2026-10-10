# Definition for singly-linked list (provided by LeetCode).
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next


def reverse_list(head):
    """Reverse a singly linked list in place and return its new head."""
    previous = None
    current = head

    while current is not None:
        following = current.next
        current.next = previous
        previous = current
        current = following

    return previous


# LeetCode entry point: the judge requires a Solution class, so it only
# delegates to the procedural function above.
class Solution:
    def reverseList(self, head):
        return reverse_list(head)
