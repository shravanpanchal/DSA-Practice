/*
 * MERGE TWO SORTED LISTS
 *
 * Merge two sorted singly linked lists into one sorted list
 * by splicing together the existing nodes.
 *
 * Example:
 * Input:  list1 = 1 -> 2 -> 4 -> null
 *         list2 = 1 -> 3 -> 4 -> null
 * Output: 1 -> 1 -> 2 -> 3 -> 4 -> 4 -> null
 *
 * APPROACH:
 * 1. Two-Pointer In-Place Merge
 *    Time: O(n + m) | Space: O(1)
 */

package lists;

public class MergeSortedLists {

    public static ListNode mergeList(ListNode list1, ListNode list2) {
        if (list1 == null) return list2;
        if (list2 == null) return list1;

        ListNode head;
        if (list1.value <= list2.value) {
            head = list1;
            list1 = list1.next; // Advance past head node
        } else {
            head = list2;
            list2 = list2.next; // Advance past head node
        }

        ListNode temp = head; // Tracks tail of merged list

        while (list1 != null && list2 != null) {
            if (list1.value <= list2.value) {
                temp.next = list1;
                list1 = list1.next;
            } else {
                temp.next = list2;
                list2 = list2.next;
            }
            temp = temp.next; // Move tail pointer forward
        }

        temp.next = (list1 == null) ? list2 : list1; // Attach remaining nodes
        return head;
    }

    private static void printList(ListNode node) {
        while (node != null) {
            System.out.print(node.value + (node.next != null ? " -> " : ""));
            node = node.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        ListNode l1 = new ListNode(1);
        l1.next = new ListNode(2);
        l1.next.next = new ListNode(4);

        ListNode l2 = new ListNode(1);
        l2.next = new ListNode(3);
        l2.next.next = new ListNode(4);

        System.out.print("List 1: ");
        printList(l1);

        System.out.print("List 2: ");
        printList(l2);

        ListNode merged = mergeList(l1, l2); // Splices nodes in place

        System.out.print("Merged: ");
        printList(merged);
    }
}