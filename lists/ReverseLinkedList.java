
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
 *    Time: O(N)
 *    Space: O(1)
 */

package lists;


public class ReverseLinkedList {


    /*
     * APPROACH: ITERATIVE TWO-POINTER REVERSAL
     *
     * Steps:
     * 1. Initialize prev to null.
     * 2. Initialize curr to head.
     * 3. Save curr.next in next.
     * 4. Reverse curr.next to point to prev.
     * 5. Advance prev and curr.
     * 6. Repeat until curr becomes null.
     * 7. Return prev.
     *
     * Time: O(N)
     * Space: O(1)
     */

    public static ListNode reverseList(ListNode head) {

        ListNode prev = null;
        ListNode curr = head;

        while (curr != null) {

            // Save next node

            ListNode next = curr.next;


            // Reverse current node's pointer

            curr.next = prev;


            // Advance pointers

            prev = curr;
            curr = next;
        }


        // Return new head

        return prev;
    }


    /*
     * MAIN METHOD
     */

    public static void main(String[] args) {

        // Create linked list

        ListNode head = ListNode.createList(1, 2, 3, 4);


        // Print original list

        System.out.println("ORIGINAL LINKED LIST");

        ListNode.printList(head);


        // Reverse linked list

        head = reverseList(head);


        // Print reversed linked list

        System.out.println("\nREVERSED LINKED LIST");

        ListNode.printList(head);


        // Test helper methods

        System.out.println("\nHELPER METHODS");

        System.out.println("Length: " + ListNode.getLength(head));

        System.out.println("Search 3: " + ListNode.search(head, 3));

        System.out.println("Middle Node: " + ListNode.getMiddle(head).value);


        // Complexity

        System.out.println("\nCOMPLEXITY");

        System.out.println("Time Complexity: O(N)");
        System.out.println("Space Complexity: O(1)");

    }

}
