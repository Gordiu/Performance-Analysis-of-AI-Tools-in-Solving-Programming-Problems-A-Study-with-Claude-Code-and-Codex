# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next


def reverse_list(head):
    previous = None
    current = head

    while current is not None:
        following = current.next
        current.next = previous
        previous = current
        current = following

    return previous


# LeetCode entry point: only delegates to the procedural function above.
class Solution:
    def reverseList(self, head):
        return reverse_list(head)
