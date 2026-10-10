def reverse_linked_list(head):
    previous = None
    current = head

    while current is not None:
        next_node = current.next
        current.next = previous
        previous = current
        current = next_node

    return previous


class Solution:
    def reverseList(self, head):
        return reverse_linked_list(head)
