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
        reverser.reverse();
        return reverser.getHead();
    }

    /**
     * Encapsulates a singly linked list and the operation of reversing it in place.
     */
    private static class LinkedListReverser {

        private ListNode head;

        LinkedListReverser(ListNode head) {
            this.head = head;
        }

        ListNode getHead() {
            return head;
        }

        void reverse() {
            ListNode previous = null;
            ListNode current = head;

            while (current != null) {
                ListNode next = current.next;
                current.next = previous;
                previous = current;
                current = next;
            }

            head = previous;
        }
    }
}
