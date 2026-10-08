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
 * Encapsulates the reversal of a singly linked list, keeping the traversal
 * state (already reversed part and remaining part) inside the object.
 */
class LinkedListReverser {
    private ListNode reversedHead;
    private ListNode remaining;

    LinkedListReverser(ListNode head) {
        this.reversedHead = null;
        this.remaining = head;
    }

    ListNode reverse() {
        while (hasRemaining()) {
            moveNextNodeToReversed();
        }
        return reversedHead;
    }

    private boolean hasRemaining() {
        return remaining != null;
    }

    private void moveNextNodeToReversed() {
        ListNode node = remaining;
        remaining = node.next;
        node.next = reversedHead;
        reversedHead = node;
    }
}

class Solution {
    public ListNode reverseList(ListNode head) {
        return new LinkedListReverser(head).reverse();
    }
}
