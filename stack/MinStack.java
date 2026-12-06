

/*
 * MIN STACK
 *
 * Operations:
 * 1. push(val) : Push an element.
 * 2. pop()     : Remove and return the top element.
 * 3. top()     : Return the top element.
 * 4. getMin()  : Return the minimum element.
 *
 * All operations take O(1) time.
 *
 * NOTE 1:
 * LeetCode requires pop() to remove the top element without
 * returning it (void pop()).
 *
 * Here, pop() removes AND returns the removed element.
 *
 * NOTE 2:
 * Do not push null values because all approaches expect
 * valid Integer values, especially mathematical encoding.
 */


package stack;

import java.util.ArrayList;

public class MinStack {

    // ============================================================
    // APPROACH 1: STACK (PAIR / ARRAYLIST)
    //
    // Store each element along with the minimum element so far.
    //
    // Time: O(1) for all operations
    // Space: O(n)
    // ============================================================

    static class MinStackPair {

        static class Pair {
            Integer val;
            Integer min;

            Pair(Integer val, Integer min) {
                this.val = val;
                this.min = min;
            }
        }

        ArrayList<Pair> items;

        MinStackPair() {
            items = new ArrayList<>();
        }

        public void push(Integer val) {

            // Find the minimum including the new element.
            int min = items.isEmpty()
                    ? val
                    : Math.min(val, items.get(items.size() - 1).min);

            // Store the element along with its minimum.
            items.add(new Pair(val, min));
        }

        public Integer pop() {
            if (items.isEmpty()) return null;

            // Remove and return the top element.
            return items.remove(items.size() - 1).val;
        }

        public Integer top() {
            if (items.isEmpty()) return null;

            // Return the top element without removing it.
            return items.get(items.size() - 1).val;
        }

        public Integer getMin() {
            if (items.isEmpty()) return null;

            // Return the minimum stored in the top pair.
            return items.get(items.size() - 1).min;
        }
    }


    // ============================================================
    // APPROACH 2: TWO STACKS (ARRAYLIST)
    //
    // items    : Stores actual elements.
    // minValue : Stores minimum element at each index.
    //
    // Time: O(1) for all operations
    // Space: O(n)
    // ============================================================

    static class TwoStackMinStack {

        ArrayList<Integer> items;
        ArrayList<Integer> minValue;

        TwoStackMinStack() {
            items = new ArrayList<>();
            minValue = new ArrayList<>();
        }

        public void push(Integer val) {

            // Push the actual element.
            items.add(val);

            // Store the minimum up to the current index.
            minValue.add(
                minValue.isEmpty()
                    ? val
                    : Math.min(val, minValue.get(minValue.size() - 1))
            );
        }

        public Integer pop() {
            if (items.isEmpty()) return null;

            // Remove the corresponding minimum.
            minValue.remove(minValue.size() - 1);

            // Remove and return the actual top element.
            return items.remove(items.size() - 1);
        }

        public Integer top() {
            if (items.isEmpty()) return null;

            // Return the actual top element.
            return items.get(items.size() - 1);
        }

        public Integer getMin() {
            if (minValue.isEmpty()) return null;

            // Return the current minimum.
            return minValue.get(minValue.size() - 1);
        }
    }


    // ============================================================
    // APPROACH 3: MATHEMATICAL ENCODING (SINGLE STACK)
    //
    // Encoded Value = 2 * val - min
    // Previous Min  = 2 * min - encodedValue
    //
    // Time: O(1) for all operations
    // Space: O(n)
    //
    // Integer is sufficient for the assumed range -100 to +100.
    // ============================================================

    static class MinStackMathApproach {

        ArrayList<Integer> items;
        Integer min;

        MinStackMathApproach() {
            items = new ArrayList<>();
        }

        public void push(Integer val) {

            if (items.isEmpty()) {

                // Initialize the minimum with the first element.
                min = val;
                items.add(val);

            } else {

                if (val < min) {

                    // Encode the new minimum.
                    items.add(2 * val - min);

                    // Update the current minimum.
                    min = val;

                } else {

                    // Store normally if it is not a new minimum.
                    items.add(val);
                }
            }
        }

        public Integer pop() {

            if (items.isEmpty()) return null;

            // Remove the encoded or actual top value.
            Integer value = items.remove(items.size() - 1);

            if (value < min) {

                // The current minimum is the actual popped value.
                int poppedValue = min;

                // Restore the previous minimum.
                min = 2 * min - value;

                // Reset minimum when the stack becomes empty.
                if (items.isEmpty()) {
                    min = null;
                }

                return poppedValue;
            }

            // Return the actual value if it was not encoded.
            return value;
        }

        public Integer top() {

            if (items.isEmpty()) return null;

            // Read the top value without removing it.
            Integer value = items.get(items.size() - 1);

            // Decode the actual top when it represents a new minimum.
            if (value < min) {
                return min;
            }

            return value;
        }

        public Integer getMin() {
            if (items.isEmpty()) return null;

            // Return the current minimum.
            return min;
        }
    }


    // ============================================================
    // APPROACH 4: LINKED LIST
    //
    // Each node stores:
    // 1. Actual element.
    // 2. Minimum element so far.
    // 3. Reference to the next node.
    //
    // Time: O(1) for all operations
    // Space: O(n)
    // ============================================================

    static class MinStackListNode {

        static class ListNode {
            Integer val;
            Integer min;
            ListNode next;

            ListNode(int val, int min) {
                this.val = val;
                this.min = min;
            }
        }

        ListNode head;

        MinStackListNode() {
            head = null;
        }

        public void push(Integer val) {

            if (head == null) {

                // Create the first node.
                head = new ListNode(val, val);

            } else {

                // Store the minimum between the new value and old minimum.
                ListNode node = new ListNode(
                    val,
                    Math.min(val, head.min)
                );

                // Insert the new node at the beginning.
                node.next = head;
                head = node;
            }
        }

        public Integer pop() {

            if (head == null) return null;

            // Store the top value before removing the node.
            int val = head.val;

            // Move head to the next node.
            ListNode node = head;
            head = head.next;

            // Disconnect the removed node.
            node.next = null;

            return val;
        }

        public Integer top() {
            if (head == null) return null;

            // Return the head node's value.
            return head.val;
        }

        public Integer getMin() {
            if (head == null) return null;

            // Return the minimum stored in the head node.
            return head.min;
        }
    }


    public static void main(String[] args) {

        // --------------------------------------------------------
        // APPROACH 1: STACK (PAIR / ARRAYLIST)
        // --------------------------------------------------------

        MinStackPair st = new MinStackPair();

        System.out.println("APPROACH 1: STACK (PAIR / ARRAYLIST)");
        System.out.println("Time Complexity : O(1)");
        System.out.println("Space Complexity: O(n)");

        System.out.println("\n--- Push Operations ---");

        st.push(5);
        st.push(3);
        st.push(7);
        st.push(2);

        System.out.println("Minimum Element : " + st.getMin());
        System.out.println("Top Element     : " + st.top());

        System.out.println("\n--- Pop Operations ---");

        System.out.println("Popped Element  : " + st.pop());
        System.out.println("Top Element     : " + st.top());
        System.out.println("Minimum Element : " + st.getMin());

        System.out.println("Popped Element  : " + st.pop());
        System.out.println("Top Element     : " + st.top());
        System.out.println("Minimum Element : " + st.getMin());


        // --------------------------------------------------------
        // APPROACH 2: TWO STACKS (ARRAYLIST)
        // --------------------------------------------------------

        TwoStackMinStack sta = new TwoStackMinStack();

        System.out.println("\n\nAPPROACH 2: TWO STACKS (ARRAYLIST)");
        System.out.println("Time Complexity : O(1)");
        System.out.println("Space Complexity: O(n)");

        System.out.println("\n--- Push Operations ---");

        sta.push(5);
        sta.push(3);
        sta.push(7);
        sta.push(2);

        System.out.println("Minimum Element : " + sta.getMin());
        System.out.println("Top Element     : " + sta.top());

        System.out.println("\n--- Pop Operations ---");

        System.out.println("Popped Element  : " + sta.pop());
        System.out.println("Top Element     : " + sta.top());
        System.out.println("Minimum Element : " + sta.getMin());

        System.out.println("\n--- More Pop Operations ---");

        System.out.println("Popped Element  : " + sta.pop());
        System.out.println("Top Element     : " + sta.top());
        System.out.println("Minimum Element : " + sta.getMin());


        // --------------------------------------------------------
        // APPROACH 3: MATHEMATICAL ENCODING (SINGLE STACK)
        // --------------------------------------------------------

        MinStackMathApproach math = new MinStackMathApproach();

        System.out.println("\n\nAPPROACH 3: MATHEMATICAL ENCODING");
        System.out.println("Time Complexity : O(1)");
        System.out.println("Space Complexity: O(n)");

        System.out.println("\n--- Push Operations ---");

        math.push(5);
        math.push(3);
        math.push(7);
        math.push(2);

        System.out.println("Minimum Element : " + math.getMin());
        System.out.println("Top Element     : " + math.top());

        System.out.println("\n--- Pop Operations ---");

        System.out.println("Popped Element  : " + math.pop());
        System.out.println("Top Element     : " + math.top());
        System.out.println("Minimum Element : " + math.getMin());

        System.out.println("\n--- More Pop Operations ---");

        System.out.println("Popped Element  : " + math.pop());
        System.out.println("Top Element     : " + math.top());
        System.out.println("Minimum Element : " + math.getMin());


        // --------------------------------------------------------
        // APPROACH 4: LINKED LIST
        // --------------------------------------------------------

        MinStackListNode list = new MinStackListNode();

        System.out.println("\n\nAPPROACH 4: LINKED LIST");
        System.out.println("Time Complexity : O(1)");
        System.out.println("Space Complexity: O(n)");

        System.out.println("\n--- Push Operations ---");

        list.push(5);
        list.push(3);
        list.push(7);
        list.push(2);

        System.out.println("Minimum Element : " + list.getMin());
        System.out.println("Top Element     : " + list.top());

        System.out.println("\n--- Pop Operations ---");

        System.out.println("Popped Element  : " + list.pop());
        System.out.println("Top Element     : " + list.top());
        System.out.println("Minimum Element : " + list.getMin());

        System.out.println("\n--- More Pop Operations ---");

        System.out.println("Popped Element  : " + list.pop());
        System.out.println("Top Element     : " + list.top());
        System.out.println("Minimum Element : " + list.getMin());
    }
}
