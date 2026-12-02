/*
 * REMOVE NTH NODE FROM END OF LIST
 *
 * Remove the nth node from the end of a singly linked list
 * and return its head.
 *
 * Example:
 * Input:  1 -> 2 -> 3 -> 4 -> 5 -> null, n = 2
 * Output: 1 -> 2 -> 3 -> 5 -> null
 *
 * APPROACH:
 * 1. Two-Pass Length Count (Brute/Baseline): Time: O(n) | Space: O(1)
 * 2. One-Pass Two Pointers (Optimal):       Time: O(n) | Space: O(1)
 */

package lists;

public class Remove_n_th_NodeFromEndOfList {

    public static ListNode removeFromEndBrute(ListNode head, int pos) {
        if (head == null || pos <= 0) return head;

        int length = 1;
        ListNode temp = head;
        while (temp.next != null) {
            temp = temp.next;
            length++; // Count total nodes
        }

        // Removing the head node when pos equals list length
        if (pos == length) {
            return head.next;
        }

        // Move (length - pos - 1) steps from head to land right before target node
        int stepsToPrev = length - pos - 1;
        temp = head;
        for (int i = 0; i < stepsToPrev; i++) {
            temp = temp.next;
        }

        temp.next = temp.next.next; // Unlink target node
        return head;
    }

    public static ListNode removeFromEndOptimal(ListNode head, int pos) {
        if (head == null || pos <= 0) return head;

        ListNode dummy = new ListNode(0); // Simplifies removing the head node
        dummy.next = head;

        ListNode prev = dummy;
        ListNode ahead = dummy;

        // Create a gap of `pos` nodes between ahead and prev
        for (int i = 0; i < pos; i++) {
            if (ahead.next == null) return head; // Guard if pos exceeds list length
            ahead = ahead.next;
        }

        // Advance both together until ahead reaches the last node
        while (ahead.next != null) {
            prev = prev.next;
            ahead = ahead.next;
        }

        prev.next = prev.next.next; // Unlink target node
        return dummy.next;
    }

    private static void printList(ListNode node) {
        while (node != null) {
            System.out.print(node.value + " -> ");
            node = node.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(4);
        head.next.next.next.next = new ListNode(5);

        System.out.print("Original: ");
        printList(head);

        head = removeFromEndOptimal(head, 2); // Removes 4

        System.out.print("After removing 2nd from end: ");
        printList(head);
    }
}