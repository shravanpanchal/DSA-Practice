
/*
 * IMPLEMENT QUEUE USING TWO STACKS
 *
 * LeetCode: 232
 * Problem: Implement Queue using Stacks
 * Difficulty: Easy
 *
 * A Queue follows the FIFO (First In, First Out) principle.
 * Implement a Queue using two Stacks.
 *
 * Main Operations:
 * 1. Push  - Adds an element to the rear of the Queue.
 * 2. Pop   - Removes and returns the front element.
 * 3. Peek  - Returns the front element without removing it.
 * 4. Empty - Checks whether the Queue is empty.
 *
 * APPROACHES:
 * 1. Brute Force - Transfer elements between two stacks
 *    during every Pop and Peek operation.
 *
 * 2. Optimal - Transfer elements from input stack to output
 *    stack only when the output stack is empty.
 *
 * Example:
 *
 * Push: 10, 20, 30
 * Pop:  10
 * Peek: 20
 *
 * Queue: 20, 30
 */

package queue;

import java.util.Stack;

public class ImplementQueueUsingStacks {


	// ============================================================
	// APPROACH 1: BRUTE FORCE
	//
	// 1. Use two stacks: stack1 and stack2.
	// 2. Push: Add elements to stack1.
	// 3. Pop: Transfer elements to stack2, remove front,
	//	       and restore remaining elements.
	// 4. Peek: Transfer elements, check front, and restore.
	// 5. Empty: Check whether stack1 is empty.
	//
	// Time: Push O(1) | Pop O(n) | Peek O(n) | Empty O(1)
	// Space: O(n)
	// ============================================================

    static class QueueBrute {

        Stack<Integer> stack1;
        Stack<Integer> stack2;

        public QueueBrute() {
            stack1 = new Stack<>();
            stack2 = new Stack<>();
        }

        // Add element to Queue
        public void push(int val) {
            stack1.push(val);
        }

        // Remove front element from Queue
        public Integer pop() {

            if (stack1.isEmpty()) {
                return null;
            }

            // Move all elements except the last element
            while (stack1.size() > 1) {
                stack2.push(stack1.pop());
            }

            // Remove front element
            Integer front = stack1.pop();

            // Restore elements back to stack1
            while (!stack2.isEmpty()) {
                stack1.push(stack2.pop());
            }

            return front;
        }

        // Check front element of Queue
        public Integer peek() {

            if (stack1.isEmpty()) {
                return null;
            }

            // Move all elements except the last element
            while (stack1.size() > 1) {
                stack2.push(stack1.pop());
            }

            // Get front element without removing it
            Integer front = stack1.peek();

            // Restore elements back to stack1
            while (!stack2.isEmpty()) {
                stack1.push(stack2.pop());
            }

            return front;
        }

        // Check whether Queue is empty
        public boolean empty() {
            return stack1.isEmpty();
        }
    }


 // ============================================================
 // APPROACH 2: OPTIMAL
 //
 // 1. Use two stacks: in and out.
 // 2. Push: Add elements to in.
 // 3. Pop: Transfer in to out only when out is empty,
 //    then remove the top element.
 // 4. Peek: Return the top of out, transferring if needed.
 // 5. Empty: Check whether both stacks are empty.
 //
 // Time: Push O(1) | Pop O(1) Amortized 
 //       Peek O(1) Amortized | Empty O(1)
 // Space: O(n)
 // ============================================================
    
    static class QueueOptimal {

        Stack<Integer> in;
        Stack<Integer> out;

        public QueueOptimal() {
            in = new Stack<>();
            out = new Stack<>();
        }

        // Add element to Queue
        public void push(int val) {
            in.push(val);
        }

        // Remove front element from Queue
        public Integer pop() {

            // Transfer elements only if out stack is empty
            if (out.isEmpty()) {

                while (!in.isEmpty()) {
                    out.push(in.pop());
                }
            }

            // Check if Queue is empty
            if (out.isEmpty()) {
                return null;
            }

            // Remove front element
            return out.pop();
        }

        // Check front element of Queue
        public Integer peek() {

            // Transfer elements only if out stack is empty
            if (out.isEmpty()) {

                while (!in.isEmpty()) {
                    out.push(in.pop());
                }
            }

            // Check if Queue is empty
            if (out.isEmpty()) {
                return null;
            }

            // Return front element without removing it
            return out.peek();
        }

        // Check whether Queue is empty
        public boolean empty() {
            return in.isEmpty() && out.isEmpty();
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

        QueueBrute qb = new QueueBrute();

        // Add elements to Queue
        qb.push(a);
        qb.push(b);
        qb.push(c);

        System.out.println("APPROACH 1: BRUTE FORCE");
        System.out.println("Push: O(1)");
        System.out.println("Pop: O(n)");
        System.out.println("Peek: O(n)");
        System.out.println("Empty: O(1)");
        System.out.println("Space Complexity: O(n)");

        // Remove front element
        System.out.println("Queue Pop: " + qb.pop());

        // Check front element
        System.out.println("Queue Peek: " + qb.peek());

        // Check whether Queue is empty
        System.out.println("Queue Empty: " + qb.empty());


        // ========================================================
        // APPROACH 2: OPTIMAL
        // ========================================================

        QueueOptimal qo = new QueueOptimal();

        // Add elements to Queue
        qo.push(a);
        qo.push(b);
        qo.push(c);

        System.out.println("\nAPPROACH 2: OPTIMAL");
        System.out.println("Push: O(1)");
        System.out.println("Pop: O(1) Amortized");
        System.out.println("Peek: O(1) Amortized");
        System.out.println("Empty: O(1)");
        System.out.println("Space Complexity: O(n)");

        // Remove front element
        System.out.println("Queue Pop: " + qo.pop());

        // Check front element
        System.out.println("Queue Peek: " + qo.peek());

        // Check whether Queue is empty
        System.out.println("Queue Empty: " + qo.empty());
    }
}
