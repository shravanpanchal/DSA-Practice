
/*
 * COPY LIST WITH RANDOM POINTER
 *
 * Given a linked list where each node contains:
 * 1. value  - Stores the node's value.
 * 2. next   - Points to the next node.
 * 3. random - Points to any node in the list or null.
 *
 * Create a deep copy of the linked list.
 *
 * Example:
 * Original List: 1 -> 2 -> 3
 *
 * Random Pointers:
 * 1 -> 3
 * 2 -> 1
 * 3 -> 2
 *
 * APPROACHES:
 *
 * 1. RECURSIVE + HASHMAP
 *    Time: O(N) | Space: O(N)
 *
 * 2. ITERATIVE + HASHMAP
 *    Time: O(N) | Space: O(N)
 *
 * 3. INTERWEAVING NODES
 *    Time: O(N) | Space: O(1) auxiliary space
 */


package lists;

import java.util.HashMap;
import java.util.Map;


// Node Definition
class Node {
    int value;
    Node next;
    Node random;

    Node(int value) {
        this.value = value;
    }

    Node(int value, Node next, Node random) {
        this.value = value;
        this.next = next;
        this.random = random;
    }
}


public class CopyListWithRandomPointer {

    /*
     * APPROACH 1: RECURSIVE + HASHMAP
     */

    private final Map<Node, Node> visited = new HashMap<>();

    public Node copyRandomListRecursive(Node head) {

        if (head == null) return null;

        if (visited.containsKey(head)) return visited.get(head);

        Node clonedNode = new Node(head.value);
        visited.put(head, clonedNode);

        clonedNode.next = copyRandomListRecursive(head.next);
        clonedNode.random = copyRandomListRecursive(head.random);

        return clonedNode;
    }


    /*
     * APPROACH 2: ITERATIVE + HASHMAP
     */

    public Node copyRandomListIterative(Node head) {

        if (head == null) return null;

        Map<Node, Node> visited = new HashMap<>();

        // First pass: Create cloned nodes
        Node current = head;

        while (current != null) {
            visited.put(current, new Node(current.value));
            current = current.next;
        }

        // Second pass: Assign next and random pointers
        current = head;

        while (current != null) {
            Node clonedNode = visited.get(current);

            clonedNode.next = visited.get(current.next);
            clonedNode.random = visited.get(current.random);

            current = current.next;
        }

        return visited.get(head);
    }


    /*
     * APPROACH 3: INTERWEAVING NODES
     */

    public Node copyRandomListInterweaving(Node head) {

        if (head == null) return null;

        Node current = head;

        // Step 1: Insert cloned nodes after original nodes
        while (current != null) {
            Node clonedNode = new Node(current.value, current.next, null);
            current.next = clonedNode;
            current = clonedNode.next;
        }

        // Step 2: Assign random pointers
        current = head;

        while (current != null) {
            Node clonedNode = current.next;

            clonedNode.random = current.random == null ? null : current.random.next;
            current = clonedNode.next;
        }

        // Step 3: Separate original and cloned lists
        current = head;

        Node dummy = new Node(0);
        Node copyCurrent = dummy;

        while (current != null) {
            Node clonedNode = current.next;

            current.next = clonedNode.next;
            copyCurrent.next = clonedNode;

            copyCurrent = clonedNode;
            current = current.next;
        }

        return dummy.next;
    }


    /*
     * UTILITY: CREATE SAMPLE LINKED LIST
     */

    public static Node createSampleList() {

        Node node1 = new Node(1);
        Node node2 = new Node(2);
        Node node3 = new Node(3);

        node1.next = node2;
        node2.next = node3;

        node1.random = node3;
        node2.random = node1;
        node3.random = node2;

        return node1;
    }


    /*
     * UTILITY: PRINT LINKED LIST
     */

    public static void printList(Node head) {

        Node current = head;

        while (current != null) {
            System.out.println("Value: " + current.value + ", Random: " +
                    (current.random != null ? current.random.value : "null"));

            current = current.next;
        }
    }


    /*
     * MAIN METHOD: TEST ALL THREE APPROACHES
     */

    public static void main(String[] args) {

        CopyListWithRandomPointer solution = new CopyListWithRandomPointer();

        // TEST 1: RECURSIVE + HASHMAP
        Node original1 = createSampleList();
        Node copied1 = solution.copyRandomListRecursive(original1);

        System.out.println("========== RECURSIVE + HASHMAP ==========");
        System.out.println("Original List:");
        printList(original1);
        System.out.println("\nCopied List:");
        printList(copied1);


        // TEST 2: ITERATIVE + HASHMAP
        Node original2 = createSampleList();
        Node copied2 = solution.copyRandomListIterative(original2);

        System.out.println("\n========== ITERATIVE + HASHMAP ==========");
        System.out.println("Original List:");
        printList(original2);
        System.out.println("\nCopied List:");
        printList(copied2);


        // TEST 3: INTERWEAVING
        Node original3 = createSampleList();
        Node copied3 = solution.copyRandomListInterweaving(original3);

        System.out.println("\n========== INTERWEAVING ==========");
        System.out.println("Original List:");
        printList(original3);
        System.out.println("\nCopied List:");
        printList(copied3);
    }
}
