
/*
 * LeetCode 23. Merge K Sorted Lists
 *
 * You are given an array of k linked lists, each sorted
 * in ascending order.
 *
 * Merge all the linked lists into one sorted linked list
 * and return its head.
 *
 * Example:
 *
 * Input:
 * lists = [
 *     1 -> 4 -> 5,
 *     1 -> 3 -> 4,
 *     2 -> 6
 * ]
 *
 * Output:
 * 1 -> 1 -> 2 -> 3 -> 4 -> 4 -> 5 -> 6
 *
 * Requirements:
 * 1. Merge all K sorted linked lists.
 * 2. Return one sorted linked list.
 * 3. Reuse the original nodes.
 */

package lists;

import java.util.ArrayList;
import java.util.PriorityQueue;


public class Merge_K_SortedList {


    /*
     * APPROACH 1: MIN HEAP
     *
     * Steps:
     * 1. Insert the head of every non-null list into a Min Heap.
     * 2. Extract the smallest node from the heap.
     * 3. Attach it to the result linked list.
     * 4. Insert the next node from the extracted node's list.
     * 5. Repeat until the heap becomes empty.
     *
     * Time:
     * O(N log K)
     *
     * Space:
     * O(K)
     *
     * where:
     * N = total number of nodes
     * K = number of linked lists
     */

    public static ListNode MergeKListsMinHeap(ArrayList<ListNode> array) {

        // Handle null or empty input
        if (array == null || array.isEmpty()) {
            return null;
        }

        // Create Min Heap based on node values
        PriorityQueue<ListNode> minHeap =
            new PriorityQueue<>((a, b) ->
                Integer.compare(a.value, b.value));

        // Add non-null list heads
        for (ListNode list : array) {

            if (list != null) {
                minHeap.offer(list);
            }
        }

        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;

        while (!minHeap.isEmpty()) {

            // Extract smallest node
            ListNode smallest = minHeap.poll();

            // Save next node before detaching
            ListNode next = smallest.next;

            // Add next node from the same list
            if (next != null) {
                minHeap.offer(next);
            }

            // Detach extracted node
            smallest.next = null;

            // Attach to result
            tail.next = smallest;
            tail = smallest;
        }

        return dummy.next;
    }


    /*
     * APPROACH 2: K POINTERS
     *
     * Steps:
     * 1. Maintain K pointers, one for each linked list.
     * 2. Find the smallest node among all K pointers.
     * 3. Attach the smallest node to the result.
     * 4. Move only the selected pointer to its next node.
     * 5. Repeat until all pointers become null.
     *
     * Time:
     * O(N * K)
     *
     * Space:
     * O(K)
     */

    public static ListNode MergeKListsPointers(ArrayList<ListNode> array) {

        // Handle null or empty input
        if (array == null || array.isEmpty()) {
            return null;
        }

        int k = array.size();

        // Initialize K pointers
        ListNode[] pointers = new ListNode[k];

        for (int i = 0; i < k; i++) {
            pointers[i] = array.get(i);
        }

        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;

        while (true) {

            int minIndex = -1;

            // Find smallest among K pointers
            for (int i = 0; i < k; i++) {

                // Skip exhausted lists
                if (pointers[i] == null) {
                    continue;
                }

                if (minIndex == -1 ||
                    pointers[i].value < pointers[minIndex].value) {

                    minIndex = i;
                }
            }

            // All pointers are null
            if (minIndex == -1) {
                break;
            }

            // Extract smallest node
            ListNode smallest = pointers[minIndex];

            // Move selected pointer
            pointers[minIndex] = smallest.next;

            // Detach selected node
            smallest.next = null;

            // Attach to result
            tail.next = smallest;
            tail = smallest;
        }

        return dummy.next;
    }


    /*
     * APPROACH 3: DIVIDE AND CONQUER
     *
     * Steps:
     * 1. Divide the K linked lists into pairs.
     * 2. Merge each pair using Merge2Lists().
     * 3. Double the interval after every merging round.
     * 4. Repeat until only one merged list remains.
     *
     * Time:
     * O(N log K)
     *
     * Space:
     * O(1) auxiliary space
     *
     * Note:
     * The implementation uses iterative merging.
     */

    public static ListNode MergeListsDivideConquer(ArrayList<ListNode> array) {

        // Handle null or empty input
        if (array == null || array.isEmpty()) {
            return null;
        }

        int k = array.size();

        // Merge lists in pairs
        for (int i = 1; i < k; i *= 2) {

            for (int j = 0; j + i < k; j += i * 2) {

                array.set(j,
                    Merge2Lists(array.get(j), array.get(j + i)));
            }
        }

        return array.get(0);
    }


    /*
     * HELPER METHOD: MERGE TWO SORTED LISTS
     *
     * Steps:
     * 1. Compare the heads of both lists.
     * 2. Attach the smaller node to the result.
     * 3. Move the corresponding pointer.
     * 4. Attach the remaining nodes.
     *
     * Time:
     * O(N1 + N2)
     *
     * Space:
     * O(1)
     */

    private static ListNode Merge2Lists(ListNode l1, ListNode l2) {

        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;

        while (l1 != null && l2 != null) {

            if (l1.value <= l2.value) {

                tail.next = l1;
                l1 = l1.next;

            } else {

                tail.next = l2;
                l2 = l2.next;
            }

            tail = tail.next;
        }

        // Attach remaining nodes
        tail.next = (l1 != null) ? l1 : l2;

        return dummy.next;
    }


    /*
     * MAIN METHOD
     */

    public static void main(String[] args) {

        /*
         * Create three sorted linked lists:
         *
         * List 1: 1 -> 4 -> 5
         * List 2: 1 -> 3 -> 4
         * List 3: 2 -> 6
         */

        ArrayList<ListNode> lists = new ArrayList<>();

        lists.add(createList(1, 4, 5));
        lists.add(createList(1, 3, 4));
        lists.add(createList(2, 6));

        // Create separate input lists for each approach
        // because merging modifies the original nodes.

        ArrayList<ListNode> lists1 = copyLists(lists);
        ArrayList<ListNode> lists2 = copyLists(lists);
        ArrayList<ListNode> lists3 = copyLists(lists);

        // Approach 1: Min Heap
        ListNode result1 = MergeKListsMinHeap(lists1);
        System.out.print("Min Heap : ");
        ListNode.printList(result1);
        System.out.println("Min Heap - Time: O(N log K), Space: O(K)\n");


        // Approach 2: K Pointers
        ListNode result2 = MergeKListsPointers(lists2);
        System.out.print("K Pointers : ");
        ListNode.printList(result2);
        System.out.println("K Pointers - Time: O(N * K), Space: O(K)\n");

        // Approach 3: Divide and Conquer
        ListNode result3 = MergeListsDivideConquer(lists3);
        System.out.print("Divide and Conquer : ");
        ListNode.printList(result3);
        System.out.println("Divide and Conquer - Time: O(N log K), Space: O(1)\n");

    }


    /*
     * HELPER: CREATE LINKED LIST
     */

    private static ListNode createList(int... values) {

        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;

        for (int value : values) {

            tail.next = new ListNode(value);
            tail = tail.next;
        }

        return dummy.next;
    }


    /*
     * HELPER: COPY K LINKED LISTS
     */

    private static ArrayList<ListNode> copyLists(
        ArrayList<ListNode> lists) {

        ArrayList<ListNode> result = new ArrayList<>();

        for (ListNode head : lists) {

            ListNode dummy = new ListNode(0);
            ListNode tail = dummy;

            while (head != null) {

                tail.next = new ListNode(head.value);
                tail = tail.next;

                head = head.next;
            }

            result.add(dummy.next);
        }

        return result;
    }


 
}

