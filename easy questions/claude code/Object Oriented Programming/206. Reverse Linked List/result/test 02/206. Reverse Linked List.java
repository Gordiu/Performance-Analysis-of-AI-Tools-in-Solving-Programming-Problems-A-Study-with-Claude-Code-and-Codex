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
 * Encapsulates a singly linked list and the operations that can be performed on it.
 */
class SinglyLinkedList {
    private ListNode head;

    SinglyLinkedList(ListNode head) {
        this.head = head;
    }

    ListNode getHead() {
        return head;
    }

    /**
     * Reverses the list in place by redirecting each node's pointer to its predecessor.
     * Time: O(n) | Space: O(1)
     */
    void reverse() {
        ListNode previous = null;
        ListNode current = head;

        while (current != null) {
            ListNode following = current.next;
            current.next = previous;
            previous = current;
            current = following;
        }

        head = previous;
    }
}

class Solution {
    public ListNode reverseList(ListNode head) {
        SinglyLinkedList list = new SinglyLinkedList(head);
        list.reverse();
        return list.getHead();
    }
}
