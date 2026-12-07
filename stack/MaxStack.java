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

public class MaxStack {

    // ============================================================
    // APPROACH 1: TWO STACKS
    //
    // stack    : Stores actual elements.
    // maxStack : Stores maximum element at each index.
    //
    // Time:
    // push()   : O(1)
    // pop()    : O(1)
    // top()    : O(1)
    // peekMax(): O(1)
    // popMax() : O(n)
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
                maxStack.push(
                    Math.max(val, maxStack.peek())
                );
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

            // Temporary stack to preserve the remaining elements.
            Stack<Integer> temp = new Stack<>();

            // Move elements until the maximum reaches the top.
            while (!stack.peek().equals(max)) {

                // Temporarily remove the top element.
                temp.push(stack.pop());

                // Remove its corresponding maximum.
                maxStack.pop();
            }

            // Remove the maximum element.
            pop();

            // Restore the temporarily removed elements.
            while (!temp.isEmpty()) {
                push(temp.pop());
            }

            // Return the removed maximum element.
            return max;
        }
    }


    public static void main(String[] args) {

        // --------------------------------------------------------
        // APPROACH 1: TWO STACKS
        // --------------------------------------------------------

        TwoStackMaxStack st = new TwoStackMaxStack();

        System.out.println("APPROACH 1: TWO STACKS");
        System.out.println("push(), pop(), top() and peekMax() Time Complexity   : O(1)");
        System.out.println("popMax() Time Complexity : O(n)");
        System.out.println("Space Complexity         : O(n)");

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
    }
}