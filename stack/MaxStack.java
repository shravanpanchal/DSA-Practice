
/*
 * MAX STACK
 *
 * Operations:
 * 1. push(val)  : Push an element.
 * 2. pop()      : Remove and return the top element.
 * 3. top()      : Return the top element.
 * 4. peekMax()  : Return the maximum element.
 * 5. popMax()   : Remove and return the maximum element.
 *
 * NOTE:
 * popMax() removes the maximum element wherever it occurs
 * in the stack while preserving the order of remaining elements.
 */

package stack;

import java.util.Stack;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;

public class MaxStack {

    // ============================================================
    // APPROACH 1: TWO STACKS
    //
    // stack    : Stores actual elements.
    // maxStack : Stores maximum element at each index.
    //
    // Time:
    // push()    : O(1)
    // pop()     : O(1)
    // top()     : O(1)
    // peekMax() : O(1)
    // popMax()  : O(n)
    //
    // Space: O(n)
    // ============================================================

    static class TwoStackMaxStack {

        Stack<Integer> stack;
        Stack<Integer> maxStack;

        TwoStackMaxStack() {
            stack = new Stack<>();
            maxStack = new Stack<>();
        }

        public void push(Integer val) {

            if (stack.isEmpty()) {

                // Push the first element into both stacks.
                stack.push(val);
                maxStack.push(val);

            } else {

                // Push the actual element.
                stack.push(val);

                // Store the maximum up to the current index.
                maxStack.push(Math.max(val, maxStack.peek()));
            }
        }

        public Integer pop() {
            if (stack.isEmpty()) return null;

            // Remove the corresponding maximum.
            maxStack.pop();

            // Remove and return the actual top element.
            return stack.pop();
        }

        public Integer top() {
            if (stack.isEmpty()) return null;

            // Return the top element without removing it.
            return stack.peek();
        }

        public Integer peekMax() {
            if (maxStack.isEmpty()) return null;

            // Return the current maximum.
            return maxStack.peek();
        }

        public Integer popMax() {
            if (stack.isEmpty()) return null;

            // Store the current maximum.
            Integer max = maxStack.peek();

            // Temporary stack to preserve remaining elements.
            Stack<Integer> temp = new Stack<>();

            // Move elements until the maximum reaches the top.
            while (!stack.peek().equals(max)) {

                temp.push(stack.pop());
                maxStack.pop();
            }

            // Remove the maximum element.
            pop();

            // Restore the temporarily removed elements.
            while (!temp.isEmpty()) {
                push(temp.pop());
            }

            return max;
        }
    }


    // ============================================================
    // APPROACH 2: DOUBLY LINKED LIST + TREEMAP
    //
    // Doubly Linked List : Maintains stack order.
    // TreeMap            : Maintains sorted maximum values.
    // ArrayList<Node>    : Stores references to nodes with same value.
    //
    // head : Points to the top of the stack.
    //
    // Time:
    // push()    : O(log n)
    // pop()     : O(log n)
    // top()     : O(1)
    // peekMax() : O(log n)
    // popMax()  : O(log n)
    //
    // Space: O(n)
    // ============================================================

    static class LinkedListMaxStack {

        static class Node {

            Integer val;
            Node next;
            Node prev;

            Node(Integer val) {
                this.val = val;
            }
        }

        Node head;
        TreeMap<Integer, ArrayList<Node>> map;

        LinkedListMaxStack() {
            head = null;
            map = new TreeMap<>();
        }

        // Push
        public void push(Integer val) {

            if (head == null) {
                head = new Node(val);
            } else {
                head.next = new Node(val);
                head.next.prev = head;
                head = head.next;
            }

            // Store the actual node reference in TreeMap.
            map.computeIfAbsent(val, k -> new ArrayList<>()).add(head);
        }

        // Pop
        public Integer pop() {

            if (head == null) return null;

            Integer val = head.val;

            // Remove the topmost occurrence from TreeMap.
            ArrayList<Node> list = map.get(val);
            list.remove(list.size() - 1);

            // Remove the key if no occurrences remain.
            if (list.isEmpty()) {
                map.remove(val);
            }

            // Move head to the previous node.
            head = head.prev;

            if (head != null) {
                head.next = null;
            }

            return val;
        }

        // Top
        public Integer top() {
            return head == null ? null : head.val;
        }

        // Peek Maximum
        public Integer peekMax() {
            return map.isEmpty() ? null : map.lastKey();
        }

        // Pop Maximum
        public Integer popMax() {

            if (map.isEmpty()) return null;

            // Get the maximum value.
            Integer max = map.lastKey();

            // Get nodes having the maximum value.
            ArrayList<Node> list = map.get(max);

            // Get the topmost occurrence of maximum.
            Node node = list.remove(list.size() - 1);

            // Remove node from the doubly linked list.
            if (node.prev != null) {
                node.prev.next = node.next;
            }

            if (node.next != null) {
                node.next.prev = node.prev;
            }

            // Update head if the removed node was at the top.
            if (node == head) {
                head = node.prev;
            }

            // Remove key if no occurrences remain.
            if (list.isEmpty()) {
                map.remove(max);
            }

            return max;
        }
    }


    

    // ============================================================
    // MAIN METHOD
    // ============================================================

    public static void main(String[] args) {

        // --------------------------------------------------------
        // APPROACH 1: TWO STACKS
        // --------------------------------------------------------

        TwoStackMaxStack st = new TwoStackMaxStack();

        System.out.println("====================================");
        System.out.println("APPROACH 1: TWO STACKS");
        System.out.println("====================================");

        System.out.println("push(), pop(), top(), peekMax() : O(1)");
        System.out.println("popMax()                        : O(n)");
        System.out.println("Space Complexity                : O(n)");

        System.out.println("\n--- Push Operations ---");

        st.push(5);
        st.push(3);
        st.push(7);
        st.push(2);
        st.push(7);

        System.out.println("Maximum Element : " + st.peekMax());
        System.out.println("Top Element     : " + st.top());

        System.out.println("\n--- Pop Operations ---");

        System.out.println("Popped Element  : " + st.pop());
        System.out.println("Top Element     : " + st.top());
        System.out.println("Maximum Element : " + st.peekMax());

        System.out.println("\n--- Pop Maximum Operation ---");

        System.out.println("Popped Maximum  : " + st.popMax());
        System.out.println("Top Element     : " + st.top());
        System.out.println("Maximum Element : " + st.peekMax());

        System.out.println("\n--- More Pop Operations ---");

        System.out.println("Popped Element  : " + st.pop());
        System.out.println("Top Element     : " + st.top());
        System.out.println("Maximum Element : " + st.peekMax());


        // --------------------------------------------------------
        // APPROACH 2: DOUBLY LINKED LIST + TREEMAP
        // --------------------------------------------------------

        LinkedListMaxStack st2 = new LinkedListMaxStack();

        System.out.println("\n\n====================================");
        System.out.println("APPROACH 2: DOUBLY LINKED LIST + TREEMAP");
        System.out.println("====================================");

        System.out.println("push(), pop()                   : O(log n)");
        System.out.println("top()                           : O(1)");
        System.out.println("peekMax(), popMax()             : O(log n)");
        System.out.println("Space Complexity                : O(n)");

        System.out.println("\n--- Push Operations ---");

        st2.push(5);
        st2.push(3);
        st2.push(7);
        st2.push(2);
        st2.push(7);

        System.out.println("Maximum Element : " + st2.peekMax());
        System.out.println("Top Element     : " + st2.top());

        System.out.println("\n--- Pop Operations ---");

        System.out.println("Popped Element  : " + st2.pop());
        System.out.println("Top Element     : " + st2.top());
        System.out.println("Maximum Element : " + st2.peekMax());

        System.out.println("\n--- Pop Maximum Operation ---");

        System.out.println("Popped Maximum  : " + st2.popMax());
        System.out.println("Top Element     : " + st2.top());
        System.out.println("Maximum Element : " + st2.peekMax());

        System.out.println("\n--- More Pop Operations ---");

        System.out.println("Popped Element  : " + st2.pop());
        System.out.println("Top Element     : " + st2.top());
        System.out.println("Maximum Element : " + st2.peekMax());
    }
}
