
package lists;


public class ListNode {

    int value;
    ListNode next;


    /*
     * CONSTRUCTOR
     */

    public ListNode(int value) {

        this.value = value;
        this.next = null;
    }


    /*
     * HELPER 1: CREATE LINKED LIST
     *
     * Creates a linked list from given values.
     *
     * Example:
     * createList(1, 2, 3, 4)
     *
     * Output:
     * 1 -> 2 -> 3 -> 4 -> null
     */

    public static ListNode createList(int... values) {

        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;

        for (int value : values) {

            tail.next = new ListNode(value);

            tail = tail.next;
        }

        return dummy.next;
    }


    /*
     * HELPER 2: PRINT LINKED LIST
     *
     * Prints the complete linked list.
     */

    public static void printList(ListNode head) {

        ListNode curr = head;

        while (curr != null) {

            System.out.print(curr.value + " -> ");

            curr = curr.next;
        }

        System.out.println("null");
    }


    /*
     * HELPER 3: GET LINKED LIST LENGTH
     *
     * Returns the total number of nodes.
     *
     * Time: O(N)
     * Space: O(1)
     */

    public static int getLength(ListNode head) {

        int length = 0;

        ListNode curr = head;

        while (curr != null) {

            length++;

            curr = curr.next;
        }

        return length;
    }


    /*
     * HELPER 4: COPY LINKED LIST
     *
     * Creates a completely independent copy.
     *
     * Useful when testing multiple approaches
     * that modify the original linked list.
     *
     * Time: O(N)
     * Space: O(N)
     */

    public static ListNode copyList(ListNode head) {

        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;

        ListNode curr = head;

        while (curr != null) {

            tail.next = new ListNode(curr.value);

            tail = tail.next;

            curr = curr.next;
        }

        return dummy.next;
    }


    /*
     * HELPER 5: SEARCH ELEMENT
     *
     * Returns true if the target exists.
     *
     * Time: O(N)
     * Space: O(1)
     */

    public static boolean search(ListNode head, int target) {

        ListNode curr = head;

        while (curr != null) {

            if (curr.value == target) {
                return true;
            }

            curr = curr.next;
        }

        return false;
    }


    /*
     * HELPER 6: GET NODE AT INDEX
     *
     * Uses zero-based indexing.
     *
     * Example:
     * 1 -> 2 -> 3 -> 4
     *
     * Index 0 = 1
     * Index 1 = 2
     *
     * Returns null if index is invalid.
     */

    public static ListNode getNodeAtIndex(
        ListNode head, int index) {

        if (index < 0) {
            return null;
        }

        ListNode curr = head;

        int count = 0;

        while (curr != null) {

            if (count == index) {
                return curr;
            }

            count++;

            curr = curr.next;
        }

        return null;
    }


    /*
     * HELPER 7: GET MIDDLE NODE
     *
     * Uses slow and fast pointers.
     *
     * For even-sized lists, returns the second middle.
     *
     * Time: O(N)
     * Space: O(1)
     */

    public static ListNode getMiddle(ListNode head) {

        if (head == null) {
            return null;
        }

        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {

            slow = slow.next;

            fast = fast.next.next;
        }

        return slow;
    }


    /*
     * HELPER 8: REVERSE LINKED LIST
     *
     * Iterative reversal.
     *
     * Time: O(N)
     * Space: O(1)
     */

    public static ListNode reverseList(ListNode head) {

        ListNode prev = null;
        ListNode curr = head;

        while (curr != null) {

            ListNode next = curr.next;

            curr.next = prev;

            prev = curr;

            curr = next;
        }

        return prev;
    }


    /*
     * HELPER 9: COMPARE TWO LINKED LISTS
     *
     * Checks whether both lists contain
     * the same values in the same order.
     */

    public static boolean areEqual(
        ListNode l1, ListNode l2) {

        while (l1 != null && l2 != null) {

            if (l1.value != l2.value) {
                return false;
            }

            l1 = l1.next;
            l2 = l2.next;
        }

        return l1 == null && l2 == null;
    }


    /*
     * HELPER 10: CONVERT LINKED LIST TO ARRAY
     *
     * Useful for testing and debugging.
     */

    public static int[] toArray(ListNode head) {

        int[] result = new int[getLength(head)];

        ListNode curr = head;

        int index = 0;

        while (curr != null) {

            result[index++] = curr.value;

            curr = curr.next;
        }

        return result;
    }

}
