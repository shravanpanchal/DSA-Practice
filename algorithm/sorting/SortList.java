
/*
 * SORT LIST
 *
 * Given the head of a linked list, return the list
 * after sorting it in ascending order.
 *
 * Example:
 *
 * Input:
 * 4 -> 2 -> 1 -> 3 -> null
 *
 * Output:
 * 1 -> 2 -> 3 -> 4 -> null
 *
 * APPROACH:
 *
 * 1. Merge Sort
 *    Time: O(n log n)
 *    Space: O(log n) - Recursion Stack
 */

package algorithm.sorting;


class ListNode {

    int val;
    ListNode next;

    ListNode(int val) {
        this.val = val;
    }
}


public class SortList {


    // ============================================================
    // APPROACH: MERGE SORT
    //
    // 1. Find the middle node of the linked list.
    //
    // 2. Split the linked list into two halves.
    //
    // 3. Recursively sort the left half.
    //
    // 4. Recursively sort the right half.
    //
    // 5. Merge both sorted halves into one sorted linked list.
    //
    // Time: O(n log n)
    // Space: O(log n) - Recursion Stack
    // ============================================================


    public static ListNode sortList(ListNode head) {

        // Base case:
        // If the list is empty or contains only one node,
        // it is already sorted.

        if (head == null || head.next == null) {

            return head;
        }


        // Find middle and split the linked list

        ListNode mid = getMid(head);


        // Recursively sort the left half

        ListNode left = sortList(head);


        // Recursively sort the right half

        ListNode right = sortList(mid);


        // Merge both sorted halves

        return merge(left, right);
    }



    // ============================================================
    // FIND MIDDLE AND SPLIT LINKED LIST
    //
    // 1. Use slow and fast pointer technique.
    //
    // 2. Fast pointer moves two steps.
    //
    // 3. Prev pointer moves one step.
    //
    // 4. Once fast reaches the end, prev is at the
    //    last node of the left half.
    //
    // 5. prev.next gives the starting node of the right half.
    //
    // 6. Set prev.next = null to split the linked list.
    //
    // Time: O(n)
    // Space: O(1)
    // ============================================================


    private static ListNode getMid(ListNode head) {

        ListNode prev = null;

        while (head != null && head.next != null) {

            prev = (prev == null) ? head : prev.next;

            head = head.next.next;
        }


        // Starting node of right half

        ListNode mid = prev.next;


        // Break the connection between two halves

        prev.next = null;


        return mid;
    }



    // ============================================================
    // MERGE TWO SORTED LINKED LISTS
    //
    // 1. Create a dummy node to simplify merging.
    //
    // 2. Use tail pointer to attach nodes to the merged list.
    //
    // 3. Compare values of both linked lists.
    //
    // 4. Attach the smaller node to tail.next.
    //
    // 5. Move the corresponding list pointer forward.
    //
    // 6. Move tail forward.
    //
    // 7. Attach the remaining nodes after one list becomes null.
    //
    // Time: O(n + m)
    // Space: O(1)
    // ============================================================


    private static ListNode merge(ListNode list1, ListNode list2) {

        // Dummy node acts as the starting point

        ListNode dummy = new ListNode(0);


        // Tail always points to the last node
        // of the merged linked list

        ListNode tail = dummy;


        while (list1 != null && list2 != null) {

            // If list1 has the smaller value

            if (list1.val < list2.val) {

                tail.next = list1;

                list1 = list1.next;
            }

            // If list2 has the smaller or equal value

            else {

                tail.next = list2;

                list2 = list2.next;
            }


            // Move tail to the newly attached node

            tail = tail.next;
        }


        // Attach the remaining nodes

        tail.next = (list1 != null) ? list1 : list2;


        // Return actual sorted list, skipping dummy node

        return dummy.next;
    }



    // ============================================================
    // MAIN METHOD
    //
    // Create a linked list and test Merge Sort.
    // ============================================================


    public static void main(String[] args) {

        // Create linked list

        ListNode head = new ListNode(4);

        head.next = new ListNode(2);

        head.next.next = new ListNode(1);

        head.next.next.next = new ListNode(3);


        // Sort linked list

        head = sortList(head);


        // Print sorted linked list

        System.out.println("SORTED LINKED LIST");

        while (head != null) {

            System.out.print(head.val + " -> ");

            head = head.next;
        }

        System.out.println("null");


        // Complexity

        System.out.println();

        System.out.println("Time Complexity: O(n log n)");

        System.out.println("Space Complexity: O(log n)");
    }
}
