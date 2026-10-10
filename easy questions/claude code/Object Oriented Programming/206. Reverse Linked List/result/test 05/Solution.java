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
        LinkedListReverser reverser = new IterativeLinkedListReverser();
        return reverser.reverse(head);
    }

    /** Abstraction for any strategy capable of reversing a singly linked list. */
    private interface LinkedListReverser {
        ListNode reverse(ListNode head);
    }

    /** Reverses the list in place in O(n) time and O(1) extra space. */
    private static final class IterativeLinkedListReverser implements LinkedListReverser {

        @Override
        public ListNode reverse(ListNode head) {
            ReversalCursor cursor = new ReversalCursor(head);
            while (cursor.hasNext()) {
                cursor.advance();
            }
            return cursor.reversedHead();
        }
    }

    /** Holds the state of an in-place reversal while walking through the list. */
    private static final class ReversalCursor {

        private ListNode reversed;
        private ListNode remaining;

        ReversalCursor(ListNode head) {
            this.reversed = null;
            this.remaining = head;
        }

        boolean hasNext() {
            return remaining != null;
        }

        /** Detaches the next remaining node and puts it at the front of the reversed part. */
        void advance() {
            ListNode following = remaining.next;
            remaining.next = reversed;
            reversed = remaining;
            remaining = following;
        }

        ListNode reversedHead() {
            return reversed;
        }
    }
}
