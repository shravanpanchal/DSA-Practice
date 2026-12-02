/*
 * LINKED LIST CYCLE
 *
 * Return true if a singly linked list has a cycle, else false.
 *
 * Case 1 (Cycle):
 * Input:  3 -> 2 -> 0 -> -4 (tail connects to node 2)
 * Output: true
 *
 * Case 2 (No cycle):
 * Input:  1 -> 2 -> null
 * Output: false
 *
 * APPROACH:
 * 1. Floyd's Slow & Fast Pointer
 *    Time: O(n) | Space: O(1)
 */

package lists;


public class LinkedListCycle {


    // ============================================================
    // APPROACH: FLOYD'S SLOW & FAST POINTER
    //
    // 1. Start slow (temp1) and fast (temp2) at head.
    // 2. Move slow by 1 step and fast by 2 steps.
    // 3. Return true if slow and fast meet.
    // 4. Return false if fast reaches null.
    //
    // Time: O(n) | Space: O(1)
    // ============================================================


    public static boolean checkCycle(ListNode head) {

        ListNode temp1 = head;
        ListNode temp2 = head;

        while (temp2 != null && temp2.next != null) {

            temp1 = temp1.next;       // 1 step
            temp2 = temp2.next.next;  // 2 steps

            if (temp1 == temp2) {

                return true;
            }
        }

        return false;
    }



    // ============================================================
    // HELPER METHOD
    // ============================================================


    private static void printList(ListNode head, int maxNodes) {

        ListNode curr = head;
        int count = 0;

        while (curr != null && count < maxNodes) {

            System.out.print(curr.value + " -> ");
            curr = curr.next;
            count++;
        }

        if (curr != null) {

            System.out.println("... (cycle at " + curr.value + ")");
        } else {

            System.out.println("null");
        }
    }


    public static void main(String[] args) {

        // Case 1: List with cycle (3 -> 2 -> 0 -> -4 -> back to 2)
        ListNode n1 = new ListNode(3);
        ListNode n2 = new ListNode(2);
        ListNode n3 = new ListNode(0);
        ListNode n4 = new ListNode(-4);

        n1.next = n2;
        n2.next = n3;
        n3.next = n4;
        n4.next = n2;

        System.out.println("CASE 1: LIST WITH CYCLE");
        printList(n1, 4);
        System.out.println("Has cycle: " + checkCycle(n1));

        // Case 2: List without cycle (1 -> 2 -> null)
        ListNode a1 = new ListNode(1);
        ListNode a2 = new ListNode(2);
        a1.next = a2;

        System.out.println("\nCASE 2: LIST WITHOUT CYCLE");
        printList(a1, 10);
        System.out.println("Has cycle: " + checkCycle(a1));

        System.out.println();
        System.out.println("Time Complexity: O(n)");
        System.out.println("Space Complexity: O(1)");
    }
}