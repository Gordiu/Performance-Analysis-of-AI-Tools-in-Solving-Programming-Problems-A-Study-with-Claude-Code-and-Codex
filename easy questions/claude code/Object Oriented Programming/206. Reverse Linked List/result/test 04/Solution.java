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

/**
 * Contract for any strategy capable of reversing a singly linked list.
 */
interface ListReverser {
    ListNode reverse(ListNode head);
}

/**
 * Reverses a list in place by walking it once and redirecting each link.
 * Time: O(n) | Space: O(1)
 */
class IterativeListReverser implements ListReverser {

    @Override
    public ListNode reverse(ListNode head) {
        ReversalCursor cursor = new ReversalCursor(head);
        while (cursor.hasPending()) {
            cursor.advance();
        }
        return cursor.getReversedHead();
    }

    /**
     * Encapsulates the state of an in-progress reversal: the part of the list
     * already reversed and the part still waiting to be processed.
     */
    private static final class ReversalCursor {
        private ListNode reversedHead;
        private ListNode pending;

        ReversalCursor(ListNode head) {
            this.reversedHead = null;
            this.pending = head;
        }

        boolean hasPending() {
            return pending != null;
        }

        void advance() {
            ListNode following = pending.next;
            pending.next = reversedHead;
            reversedHead = pending;
            pending = following;
        }

        ListNode getReversedHead() {
            return reversedHead;
        }
    }
}

class Solution {
    private final ListReverser reverser;

    public Solution() {
        this(new IterativeListReverser());
    }

    Solution(ListReverser reverser) {
        this.reverser = reverser;
    }

    public ListNode reverseList(ListNode head) {
        return reverser.reverse(head);
    }
}
