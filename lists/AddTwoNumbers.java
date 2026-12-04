/*
 * ADD TWO NUMBERS (LINKED LIST)
 *
 * - Given two non-empty linked lists representing non-negative integers,
 *   add the two numbers and return the sum as a linked list.
 * - Digits are stored in reverse order, and each node contains a single digit.
 *
 * - Case 1 (No carry across final digits):
 * - Input:  L1: 2 -> 3 -> 4 -> 5 -> null
 *           L2: 2 -> 2 -> 2 -> 2 -> null
 * - Output: 4 -> 5 -> 6 -> 7 -> null
 *
 * - Case 2 (Different lengths + trailing carry):
 * - Input:  L1: 9 -> 9 -> null
 *           L2: 1 -> null
 * - Output: 0 -> 0 -> 1 -> null
 *
 * - APPROACH:
 * - 1. Dummy Head & Carry Simulation
 *      Time: O(max(m, n)) | Space: O(max(m, n))
 */

package lists;

public class AddTwoNumbers {

    // ============================================================
    // APPROACH: DUMMY HEAD & CARRY SIMULATION
    // Time: O(max(m, n)) | Space: O(max(m, n))
    // ============================================================

    public static ListNode addTwoNums(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;
        int carry = 0;

        // Loop until both lists end and no carry remains
        while (list1 != null || list2 != null || carry != 0) {
            int sum = carry;

            if (list1 != null) {
                sum += list1.value;
                list1 = list1.next;
            }

            if (list2 != null) {
                sum += list2.value;
                list2 = list2.next;
            }

            carry = sum / 10;
            curr.next = new ListNode(sum % 10); // Store current digit
            curr = curr.next;
        }

        return dummy.next;
    }

    // Helper to build a linked list from an array of values
    private static ListNode buildList(int[] values) {
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;
        for (int val : values) {
            curr.next = new ListNode(val);
            curr = curr.next;
        }
        return dummy.next;
    }

    public static void main(String[] args) {
        // Test 1: Equal length, no carry (2345 + 2222 in reverse = 4567)
        ListNode l1 = buildList(new int[] {2, 3, 4, 5});
        ListNode l2 = buildList(new int[] {2, 2, 2, 2});
        System.out.print("Test 1 (No carry): ");
        ListNode.printList(addTwoNums(l1, l2)); // 4 -> 5 -> 6 -> 7

        // Test 2: Different lengths + final carry (99 + 1 in reverse = 100)
        ListNode l3 = buildList(new int[] {9, 9});
        ListNode l4 = buildList(new int[] {1});
        System.out.print("Test 2 (Trailing carry): ");
        ListNode.printList(addTwoNums(l3, l4)); // 0 -> 0 -> 1

        // Test 3: Single zeros (0 + 0 = 0)
        ListNode l5 = buildList(new int[] {0});
        ListNode l6 = buildList(new int[] {0});
        System.out.print("Test 3 (Zeros):	 ");
        ListNode.printList(addTwoNums(l5, l6)); // 0
        
        System.out.println("Time: O(max(m, n)) | Space: O(max(m, n))");
    }
}