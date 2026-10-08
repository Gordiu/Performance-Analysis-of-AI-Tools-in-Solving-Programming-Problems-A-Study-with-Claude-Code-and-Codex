/**
 * Definition for singly-linked list.
 */
class ListNode {
    int val;
    ListNode next;

    ListNode() {
    }

    ListNode(int val) {
        this.val = val;
    }

    ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }
}

/**
 * Encapsulates the in-place reversal of a singly linked list.
 */
class LinkedListReverser {
    private ListNode reversedHead;
    private ListNode current;

    LinkedListReverser(ListNode head) {
        this.reversedHead = null;
        this.current = head;
    }

    ListNode reverse() {
        while (hasRemainingNodes()) {
            moveCurrentNodeToReversedList();
        }
        return reversedHead;
    }

    private boolean hasRemainingNodes() {
        return current != null;
    }

    private void moveCurrentNodeToReversedList() {
        ListNode next = current.next;
        current.next = reversedHead;
        reversedHead = current;
        current = next;
    }
}

class Solution {
    public ListNode reverseList(ListNode head) {
        return new LinkedListReverser(head).reverse();
    }
}
