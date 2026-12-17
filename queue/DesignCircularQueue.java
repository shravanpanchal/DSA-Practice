
/*
 * IMPLEMENT CIRCULAR QUEUE
 *
 * LeetCode: 622
 * Problem: Design Circular Queue
 * Difficulty: Medium
 *
 * A Circular Queue follows the FIFO (First In, First Out)
 * principle, where the last position connects back to
 * the first position.
 *
 * Main Operations:
 * 1. EnQueue - Inserts an element into the Circular Queue.
 * 2. DeQueue - Removes an element from the Circular Queue.
 * 3. Front   - Returns the front element.
 * 4. Rear    - Returns the last element.
 * 5. IsEmpty - Checks whether the Queue is empty.
 * 6. IsFull  - Checks whether the Queue is full.
 *
 * APPROACH:
 * 1. Optimal - Use an array with front and rear pointers.
 *    Use modulo (%) for circular movement.
 *
 * Time: All Operations O(1)
 * Space: O(n)
 */

package queue;

public class DesignCircularQueue {

    private int[] arr;
    private int front;
    private int rear;
    private int capacity;

    // Constructor
    public DesignCircularQueue(int k) {
        arr = new int[k];
        front = -1;
        rear = -1;
        capacity = k;
    }

    // Insert element at rear of Circular Queue
    public boolean enQueue(int value) {

        if (isFull()) {
            return false;
        }

        // First element insertion
        if (isEmpty()) {
            front = 0;
            rear = 0;
        }

        else {
            // Move rear circularly
            rear = (rear + 1) % capacity;
        }

        arr[rear] = value;

        return true;
    }

    // Remove front element from Circular Queue
    public boolean deQueue() {

        if (isEmpty()) {
            return false;
        }

        // Only one element exists
        if (front == rear) {
            front = -1;
            rear = -1;
        }

        else {
            // Move front circularly
            front = (front + 1) % capacity;
        }

        return true;
    }

    // Get front element
    public int Front() {

        if (isEmpty()) {
            return -1;
        }

        return arr[front];
    }

    // Get rear element
    public int Rear() {

        if (isEmpty()) {
            return -1;
        }

        return arr[rear];
    }

    // Check whether Queue is empty
    public boolean isEmpty() {
        return front == -1;
    }

    // Check whether Queue is full
    public boolean isFull() {
        return (rear + 1) % capacity == front;
    }
    
    public static void main(String[] args) {

        DesignCircularQueue queue = new DesignCircularQueue(3);

        System.out.println("==================================");
        System.out.println("       CIRCULAR QUEUE TEST");
        System.out.println("==================================");

        // 1. EnQueue Operations
        System.out.println("\n--- EnQueue Operations ---");
        System.out.println("\n--- Size = 3 ---");

        System.out.println("EnQueue(10): " + queue.enQueue(10));
        System.out.println("EnQueue(20): " + queue.enQueue(20));
        System.out.println("EnQueue(30): " + queue.enQueue(30));
        System.out.println("EnQueue(40): " + queue.enQueue(40));

        // 2. Front and Rear Operations
        System.out.println("\n--- Front and Rear ---");

        System.out.println("Front Element: " + queue.Front());
        System.out.println("Rear Element : " + queue.Rear());

        // 3. IsFull and IsEmpty Operations
        System.out.println("\n--- Queue Status ---");

        System.out.println("Is Full : " + queue.isFull());
        System.out.println("Is Empty: " + queue.isEmpty());

        // 4. DeQueue Operation
        System.out.println("\n--- DeQueue Operation ---");

        System.out.println("DeQueue: " + queue.deQueue());
        System.out.println("Front After DeQueue: " + queue.Front());

        // 5. Circular Insertion
        System.out.println("\n--- Circular Insertion ---");

        System.out.println("EnQueue(40): " + queue.enQueue(40));
        System.out.println("Front Element: " + queue.Front());
        System.out.println("Rear Element : " + queue.Rear());

        // 6. Remove All Elements
        System.out.println("\n--- Removing All Elements ---");

        System.out.println("DeQueue: " + queue.deQueue());
        System.out.println("DeQueue: " + queue.deQueue());
        System.out.println("DeQueue: " + queue.deQueue());

        // 7. Empty Queue Checks
        System.out.println("\n--- Empty Queue Checks ---");

        System.out.println("Is Empty: " + queue.isEmpty());
        System.out.println("Front   : " + queue.Front());
        System.out.println("Rear    : " + queue.Rear());
        System.out.println("DeQueue : " + queue.deQueue());

        // 8. Complexity Analysis
        System.out.println("\n==================================");
        System.out.println("       COMPLEXITY ANALYSIS");
        System.out.println("==================================");

        System.out.println("EnQueue() : O(1)");
        System.out.println("DeQueue() : O(1)");
        System.out.println("Front()   : O(1)");
        System.out.println("Rear()    : O(1)");
        System.out.println("isEmpty() : O(1)");
        System.out.println("isFull()  : O(1)");

        System.out.println("----------------------------------");
        System.out.println("Time Complexity : O(1) per operation");
        System.out.println("Space Complexity: O(n)");
        System.out.println("==================================");
    }
}
