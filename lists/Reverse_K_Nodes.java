
/*
 * REVERSE NODES IN K GROUPS
 *
 * Given the head of a linked list, reverse the nodes
 * of the linked list k at a time.
 *
 * If the number of remaining nodes is less than k,
 * leave those nodes as they are.
 *
 * Example:
 *
 * Input:
 * List = 1 -> 2 -> 3 -> 4 -> 5 -> 6
 * K = 2
 *
 * Output:
 * 2 -> 1 -> 4 -> 3 -> 6 -> 5
 *
 * Requirements:
 * 1. Reverse linked list nodes in groups of K.
 * 2. Leave the remaining nodes unchanged if fewer than K.
 * 3. Reuse the original nodes.
 */

package lists;


public class Reverse_K_Nodes {


    /*
     * APPROACH 1: RECURSION
     *
     * Steps:
     * 1. Check whether K nodes are available.
     * 2. If fewer than K nodes are available, return the list.
     * 3. Reverse the first K nodes.
     * 4. Recursively reverse the remaining groups.
     * 5. Connect the current reversed group to the
     *    recursively reversed remaining list.
     * 6. Return prev as the new head.
     *
     * Time:
     * O(N)
     *
     * Space:
     * O(N / K)
     *
     * Space is used by recursive function calls.
     */

    public static ListNode reverseKGroupRecursive(
        ListNode list, int k) {

        // Handle null list or invalid K
        if (list == null || k <= 1) {
            return list;
        }


        // Check whether K nodes are available

        ListNode temp = list;

        for (int i = 0; i < k; i++) {

            // If fewer than K nodes remain,
            // return the original list

            if (temp == null) {
                return list;
            }

            temp = temp.next;
        }


        // Reverse first K elements

        ListNode prev = null;
        ListNode curr = list;
        ListNode next = null;

        for (int i = 0; i < k; i++) {

            next = curr.next;

            curr.next = prev;

            prev = curr;

            curr = next;
        }


        // Recursively reverse the remaining groups

        // After reversing:
        // prev = new head of current group
        // list = new tail of current group
        // curr = first node of next group

        // Connect current group's tail to
        // the recursively reversed remaining list

        list.next = reverseKGroupRecursive(curr, k);


        // Return new head of current reversed group

        return prev;
    }


    /*
     * APPROACH 2: ITERATION
     *
     * Steps:
     * 1. Create a dummy node before the head.
     * 2. Find the Kth node of the current group.
     * 3. If fewer than K nodes remain, stop.
     * 4. Store the node after the current group.
     * 5. Reverse the current K nodes.
     * 6. Connect the reversed group with the previous
     *    and next groups.
     * 7. Repeat until all groups are processed.
     *
     * Time:
     * O(N)
     *
     * Space:
     * O(1)
     */

    public static ListNode reverseKGroupIterative(
        ListNode list, int k) {

        // Handle null list or invalid K
        if (list == null || k <= 1) {
            return list;
        }


        // Dummy node before the original head

        ListNode dummy = new ListNode(0);
        dummy.next = list;

        // Points to the node before the current group

        ListNode groupPrev = dummy;


        while (true) {

            // Find the Kth node of the current group

            ListNode kth = groupPrev;

            for (int i = 0; i < k && kth != null; i++) {
                kth = kth.next;
            }


            // If fewer than K nodes remain, stop

            if (kth == null) {
                break;
            }


            // Node immediately after the current group

            ListNode groupNext = kth.next;


            // Reverse the K nodes

            // Initialize prev with groupNext so that
            // the reversed group's tail connects to
            // the remaining list automatically.

            ListNode prev = groupNext;
            ListNode curr = groupPrev.next;
            ListNode next = null;


            for (int i = 0; i < k; i++) {

                next = curr.next;

                curr.next = prev;

                prev = curr;

                curr = next;
            }


            // Connect the reversed group

            // Original first node becomes the last node
            // after reversal.

            ListNode temp = groupPrev.next;


            // Kth node becomes the new first node

            groupPrev.next = kth;


            // Move groupPrev to the last node
            // of the reversed group.

            groupPrev = temp;
        }


        // Return actual head, skipping dummy node

        return dummy.next;
    }


    /*
     * MAIN METHOD
     */

    public static void main(String[] args) {

        /*
         * Create input linked list:
         *
         * 1 -> 2 -> 3 -> 4 -> 5 -> 6
         *
         * K = 2
         */

        int k = 2;


        // Create original linked list using common helper

        ListNode original = ListNode.createList(1, 2, 3, 4, 5, 6);


        // Create separate lists for both approaches
        // because reversal modifies the original nodes.

        ListNode recursiveList = ListNode.copyList(original);

        ListNode iterativeList = ListNode.copyList(original);


        // Print original list

        System.out.println("ORIGINAL LINKED LIST");

        ListNode.printList(original);

        System.out.println("K = " + k + "\n");


        // Approach 1: Recursion

        ListNode recursiveResult = reverseKGroupRecursive(recursiveList, k);

        System.out.println("APPROACH 1: RECURSION");

        ListNode.printList(recursiveResult);

        System.out.println("Time Complexity: O(N)");
        System.out.println("Space Complexity: O(N / K)\n");


        // Approach 2: Iteration

        ListNode iterativeResult = reverseKGroupIterative(iterativeList, k);

        System.out.println("APPROACH 2: ITERATION");

        ListNode.printList(iterativeResult);

        System.out.println("Time Complexity: O(N)");
        System.out.println("Space Complexity: O(1)\n");


        // Verify both approaches produce the same result

        System.out.println("VERIFICATION");

        System.out.println("Both approaches produce same result: " +
            ListNode.areEqual(recursiveResult, iterativeResult));

    }

}
