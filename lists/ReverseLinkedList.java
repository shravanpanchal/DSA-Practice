/*
 * REVERSE LINKED LIST
 *
 * Given the head of a singly linked list, reverse the list
 * and return the reversed list.
 *
 * Example:
 *
 * Input:
 * 1 -> 2 -> 3 -> 4 -> null
 *
 * Output:
 * 4 -> 3 -> 2 -> 1 -> null
 *
 * APPROACH:
 *
 * 1. Iterative Two-Pointer Reversal
 *    Time: O(n)
 *    Space: O(1)
 */

package lists;


class ListNode {

    ListNode next;
    int value;

    ListNode(int value) {

        this.value = value;
    }
    public static void printList(ListNode node) {
        while (node != null) {
            System.out.print(node.value + " -> ");
            node = node.next;
        }
        System.out.println("null");
    }
}


public class ReverseLinkedList {


    // ============================================================
    // APPROACH: ITERATIVE TWO-POINTER REVERSAL
    //
    // 1. Initialize prev pointer to null.
    //
    // 2. Initialize curr pointer to head.
    //
    // 3. Save curr.next in next before breaking the link.
    //
    // 4. Point curr.next to prev to reverse the link.
    //
    // 5. Advance prev to curr and curr to next.
    //
    // 6. Repeat until curr becomes null, then return prev.
    //
    // Time: O(n)
    // Space: O(1)
    // ============================================================


    public static ListNode reverseList(ListNode head) {

        ListNode prev = null;
        ListNode curr = head;

        while (curr != null) {

            // Save next node before overwriting link

            ListNode next = curr.next;


            // Reverse current node's pointer

            curr.next = prev;


            // Advance prev and curr pointers

            prev = curr;
            curr = next;
        }


        // prev is the new head of the reversed list

        return prev;
    }



    // ============================================================
    // MAIN METHOD
    //
    // Create a linked list and test iterative reversal.
    // ============================================================


    public static void main(String[] args) {

        // Create linked list

        ListNode head = new ListNode(1);

        head.next = new ListNode(2);

        head.next.next = new ListNode(3);

        head.next.next.next = new ListNode(4);

        // Print linked list

        System.out.println("LINKED LIST");
        
        ListNode curr = head;
        
        ListNode.printList(curr);
        
        System.out.println("null");

        // Reverse linked list

        head = reverseList(head);


        // Print reversed linked list

        System.out.println("\nREVERSED LINKED LIST");

        ListNode.printList(head);

        System.out.println("null");


        // Complexity

        System.out.println();

        System.out.println("Time Complexity: O(n)");

        System.out.println("Space Complexity: O(1)");
    }
}