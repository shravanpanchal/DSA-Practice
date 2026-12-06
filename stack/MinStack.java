/*
 * MIN STACK
 *
 * Design a stack that supports the following operations:
 * 1. push(val) : Push an element onto the stack.
 * 2. pop()     : Remove and return the top element.
 * 3. top()     : Return the top element.
 * 4. getMin()  : Return the minimum element in the stack.
 *
 * All operations should take O(1) time.
 *
 */

package stack;

import java.util.ArrayList;

public class MinStack {

    // ============================================================
    // APPROACH 1: STACK (PAIR / ARRAYLIST)
    //
    // 1. Store each element along with the minimum element so far.
    // 2. Update the minimum during every push operation.
    // 3. Use the top Pair to get the top and minimum elements.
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

        public void push(int val) {
            // Store the current minimum along with the element
            int min = items.isEmpty() ? val : Math.min(val, items.get(items.size() - 1).min);
            items.add(new Pair(val, min));
        }

        public Integer pop() {
            if (items.isEmpty()) return null;
            return items.remove(items.size() - 1).val;
        }

        public Integer top() {
            if (items.isEmpty()) return null;
            return items.get(items.size() - 1).val;
        }

        public Integer getMin() {
            if (items.isEmpty()) return null;
            return items.get(items.size() - 1).min;
        }
    }
    

    public static void main(String[] args) {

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

        System.out.println("\nPopped Element  : " + st.pop());
        System.out.println("Top Element     : " + st.top());
        System.out.println("Minimum Element : " + st.getMin());
    }

}
