/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode reverseList(ListNode head) {
        LinkedListReverser reverser = new LinkedListReverser(head);
        return reverser.reverse();
    }
}

class LinkedListReverser {
    private ListNode reversedHead;
    private ListNode remaining;

    LinkedListReverser(ListNode head) {
        this.reversedHead = null;
        this.remaining = head;
    }

    ListNode reverse() {
        while (hasRemaining()) {
            moveNextToReversed();
        }
        return reversedHead;
    }

    private boolean hasRemaining() {
        return remaining != null;
    }

    private void moveNextToReversed() {
        ListNode node = remaining;
        remaining = node.next;
        node.next = reversedHead;
        reversedHead = node;
    }
}
