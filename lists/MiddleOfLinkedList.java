/*
 * MIDDLE OF THE LINKED LIST
 *
 * Return the middle node of a singly linked list.
 * For two middle nodes (even length), return the second one.
 *
 * Case 1 (Odd - 1 middle):
 * Input:  1 -> 2 -> 3 -> 4 -> 5 -> null
 * Output: 3 -> 4 -> 5 -> null
 *
 * Case 2 (Even - 2 middles -> second one):
 * Input:  1 -> 2 -> 3 -> 4 -> null
 * Output: 3 -> 4 -> null
 *
 * APPROACH:
 * 1. Slow & Fast Pointer
 *    Time: O(n) | Space: O(1)
 */

package lists;


public class MiddleOfLinkedList {


    // ============================================================
    // APPROACH: SLOW & FAST POINTER
    //
    // 1. Start slow (temp1) and fast (temp2) at head.
    // 2. Check temp2 != null before temp2.next != null.
    // 3. Move slow by 1 step and fast by 2 steps.
    // 4. Slow lands on the middle (or second middle if even).
    //
    // Time: O(n) | Space: O(1)
    // ============================================================


    public static ListNode findMid(ListNode head) {

        if (head == null) {

            return null;
        }

        ListNode temp1 = head;
        ListNode temp2 = head;

        while (temp2 != null && temp2.next != null) {

            temp1 = temp1.next;       // 1 step
            temp2 = temp2.next.next;  // 2 steps
        }

        return temp1;
    }



    // ============================================================
    // HELPER METHOD
    // ============================================================


    private static void printList(ListNode node) {

        while (node != null) {

            System.out.print(node.value + " -> ");

            node = node.next;
        }

        System.out.println("null");
    }



    // ============================================================
    // MAIN METHOD
    // ============================================================


    public static void main(String[] args) {

        // Case 1: Odd length (1 middle -> 3)
        ListNode oddHead = new ListNode(1);
        oddHead.next = new ListNode(2);
        oddHead.next.next = new ListNode(3);
        oddHead.next.next.next = new ListNode(4);
        oddHead.next.next.next.next = new ListNode(5);

        System.out.println("CASE 1: ODD LENGTH (1 MIDDLE)");
        System.out.println("LINKED LIST");
        printList(oddHead);

        System.out.println("\nMIDDLE OF LINKED LIST");
        printList(findMid(oddHead));

        // Case 2: Even length (2 middles -> second one: 3)
        ListNode evenHead = new ListNode(1);
        evenHead.next = new ListNode(2);
        evenHead.next.next = new ListNode(3);
        evenHead.next.next.next = new ListNode(4);

        System.out.println("\nCASE 2: EVEN LENGTH (2 MIDDLES -> SECOND ONE)");
        System.out.println("LINKED LIST");
        printList(evenHead);

        System.out.println("\nMIDDLE OF LINKED LIST");
        printList(findMid(evenHead));

        System.out.println();
        System.out.println("Time Complexity: O(n)");
        System.out.println("Space Complexity: O(1)");
    }
}