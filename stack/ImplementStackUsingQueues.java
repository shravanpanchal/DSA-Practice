
/*
 * IMPLEMENT STACK USING TWO QUEUES
 *
 * LeetCode: 225
 * Problem: Implement Stack using Queues
 * Difficulty: Easy
 *
 * A Stack follows the LIFO (Last In, First Out) principle.
 * Implement a Stack using two Queues.
 *
 * Main Operations:
 * 1. Push  - Adds an element to the top of the Stack.
 * 2. Pop   - Removes and returns the top element.
 * 3. Top   - Returns the top element without removing it.
 * 4. Empty - Checks whether the Stack is empty.
 *
 * APPROACHES:
 * 1. Brute Force - Costly Pop
 * 2. Optimal - Costly Push
 *
 * Example:
 *
 * Push: 10, 20, 30
 * Pop:  30
 * Top:  20
 *
 * Stack: 10, 20
 */

package stack;

import java.util.ArrayDeque;
import java.util.Queue;

public class ImplementStackUsingQueues {


    // ============================================================
    // APPROACH 1: BRUTE FORCE (COSTLY POP)
    //
    // 1. Use two queues: q and qq.
    // 2. Push: Add element to the non-empty queue.
    // 3. Pop: Transfer all elements except the last one
    //    to the other queue and remove the last element.
    // 4. Top: Transfer elements, check the last element,
    //    and restore it to the other queue.
    // 5. Empty: Check whether both queues are empty.
    //
    // Time: Push O(1) | Pop O(n) | Top O(n) | Empty O(1)
    // Space: O(n)
    // ============================================================

    static class StackBruteCostlyPop {

        private Queue<Integer> q;
        private Queue<Integer> qq;

        public StackBruteCostlyPop() {
            q = new ArrayDeque<>();
            qq = new ArrayDeque<>();
        }

        // Add element to Stack
        public void push(int val) {

            if (q.isEmpty()) {
                qq.add(val);
            } else {
                q.add(val);
            }
        }

        // Remove top element from Stack
        public Integer pop() {

            if (empty()) {
                return null;
            }

            // Transfer all elements except the last one
            if (q.isEmpty()) {

                while (qq.size() > 1) {
                    q.add(qq.poll());
                }

                return qq.poll();
            }
            else {

                while (q.size() > 1) {
                    qq.add(q.poll());
                }

                return q.poll();
            }
        }

        // Check top element of Stack
        public Integer top() {

            if (empty()) {
                return null;
            }

            // Transfer all elements except the last one
            if (q.isEmpty()) {

                while (qq.size() > 1) {
                    q.add(qq.poll());
                }

                // Get top element
                int top = qq.peek();

                // Restore top element
                q.add(qq.poll());

                return top;
            }
            else {

                while (q.size() > 1) {
                    qq.add(q.poll());
                }

                // Get top element
                int top = q.peek();

                // Restore top element
                qq.add(q.poll());

                return top;
            }
        }

        // Check whether Stack is empty
        public boolean empty() {
            return q.isEmpty() && qq.isEmpty();
        }
    }


    // ============================================================
    // APPROACH 2: OPTIMAL (COSTLY PUSH)
    //
    // 1. Use two queues: q and qq.
    // 2. Push: Transfer all elements from q to qq.
    //    Insert the new element into q.
    //    Transfer all elements back from qq to q.
    // 3. Pop: Remove the front element from q.
    // 4. Top: Return the front element of q.
    // 5. Empty: Check whether q is empty.
    //
    // Time: Push O(n) | Pop O(1) | Top O(1) | Empty O(1)
    // Space: O(n)
    // ============================================================

    static class StackOptimal {

        private Queue<Integer> q;
        private Queue<Integer> qq;

        public StackOptimal() {
            q = new ArrayDeque<>();
            qq = new ArrayDeque<>();
        }

        // Add element to Stack
        public void push(int val) {

            // Transfer all elements to qq
            while (!q.isEmpty()) {
                qq.offer(q.poll());
            }

            // Insert new element at front
            q.offer(val);

            // Restore all elements to q
            while (!qq.isEmpty()) {
                q.offer(qq.poll());
            }
        }

        // Remove top element from Stack
        public Integer pop() {

            if (empty()) {
                return null;
            }

            return q.poll();
        }

        // Check top element of Stack
        public Integer top() {

            if (empty()) {
                return null;
            }

            return q.peek();
        }

        // Check whether Stack is empty
        public boolean empty() {
            return q.isEmpty();
        }
    }


    public static void main(String[] args) {

        // Test input elements
        int a = 10;
        int b = 20;
        int c = 30;


        // ========================================================
        // APPROACH 1: BRUTE FORCE
        // ========================================================

        StackBruteCostlyPop sb = new StackBruteCostlyPop();

        // Add elements to Stack
        sb.push(a);
        sb.push(b);
        sb.push(c);

        System.out.println("APPROACH 1: BRUTE FORCE");
        System.out.println("Push: O(1)");
        System.out.println("Pop: O(n)");
        System.out.println("Top: O(n)");
        System.out.println("Empty: O(1)");
        System.out.println("Space Complexity: O(n)");

        // Remove top element
        System.out.println("Stack Pop: " + sb.pop());

        // Check top element
        System.out.println("Stack Top: " + sb.top());

        // Check whether Stack is empty
        System.out.println("Stack Empty: " + sb.empty());


        // ========================================================
        // APPROACH 2: OPTIMAL
        // ========================================================

        StackOptimal so = new StackOptimal();

        // Add elements to Stack
        so.push(a);
        so.push(b);
        so.push(c);

        System.out.println("\nAPPROACH 2: OPTIMAL");
        System.out.println("Push: O(n)");
        System.out.println("Pop: O(1)");
        System.out.println("Top: O(1)");
        System.out.println("Empty: O(1)");
        System.out.println("Space Complexity: O(n)");

        // Remove top element
        System.out.println("Stack Pop: " + so.pop());

        // Check top element
        System.out.println("Stack Top: " + so.top());

        // Check whether Stack is empty
        System.out.println("Stack Empty: " + so.empty());
    }
}
