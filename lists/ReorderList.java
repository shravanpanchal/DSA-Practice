
 /*
  * REORDER LIST
  *
  * Given a singly linked list, reorder it in the following pattern:
  * L0 -> Ln -> L1 -> Ln-1 -> L2 -> Ln-2 -> ...
  *
  * Example:
  * Input:  1 -> 2 -> 3 -> 4 -> 5 -> null
  * Output: 1 -> 5 -> 2 -> 4 -> 3 -> null
  *
  * APPROACH:
  * 1. Find Middle (Slow & Fast Pointers)
  * 2. Split the list into two halves.
  * 3. Reverse the second half.
  * 4. Merge both halves alternately.
  *
  * Time: O(n) | Space: O(1)
  */

package lists;

public class ReorderList {

    // ============================================================
    // APPROACH: FIND MIDDLE + SPLIT + REVERSE + MERGE
    //
    // 1. Find the middle using slow and fast pointers.
    // 2. Split the list using slow.next = null.
    // 3. Reverse the second half using three pointers.
    // 4. Merge both halves alternately.
    //
    // Time: O(n) | Space: O(1)
    // ============================================================

    public static void reOrderLinkedList(ListNode head) {

        if (head == null || head.next == null) return;

        // Find middle element
        ListNode fast = head;
        ListNode slow = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // Split the list into two independent halves
        ListNode second = slow.next;
        slow.next = null;

        // Reverse the second half
        ListNode prev = null, curr = second, temp;

        while (curr != null) {
            temp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = temp;
        }

        ListNode first = head;
        second = prev;

        // Print both lists after splitting and reversal
        System.out.print("First List:  ");
        ListNode.printList(first);

        System.out.print("Second List: ");
        ListNode.printList(second);

        // Merge both lists alternately
        while (second != null) {
            temp = first.next;
            first.next = second;
            first = temp;

            temp = second.next;
            second.next = first;
            second = temp;
        }
    }

    public static void main(String[] args) {

        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(4);
        head.next.next.next.next = new ListNode(5);

        System.out.print("Original List: ");
        ListNode.printList(head);

        reOrderLinkedList(head);

        System.out.print("Reordered List: ");
        ListNode.printList(head);
    }
}
