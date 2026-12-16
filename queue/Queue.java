
/*
 * QUEUE IMPLEMENTATION USING ARRAYLIST
 *
 * A Queue is a linear data structure that follows FIFO:
 * First In, First Out.
 *
 * Elements are inserted from the rear and removed from the front.
 *
 * Operations:
 * 1. Enqueue - Insert an element.
 * 2. Dequeue - Remove the front element.
 * 3. Peek    - View the front element.
 * 4. isEmpty - Check whether queue is empty.
 * 5. size    - Return the number of elements.
 */

package queue;

import java.util.ArrayList;

public class Queue {

    private ArrayList<Integer> items;

    // CONSTRUCTOR

    public Queue() {
        items = new ArrayList<>();
    }

    // ============================================================
    // OPERATION 1 : ENQUEUE
    //
    // 1. Add the element at the end of the ArrayList.
    //
    // Time Complexity:  O(1) amortized
    // Space Complexity: O(1) auxiliary
    // ============================================================

    public void enqueue(int item) {
        items.add(item);
    }

    // ============================================================
    // OPERATION 2 : DEQUEUE
    //
    // 1. Check whether queue is empty.
    // 2. Remove and return the first element.
    // 3. Return null if queue is empty.
    //
    // Time Complexity:  O(n)
    // Space Complexity: O(1) auxiliary
    // ============================================================

    public Integer dequeue() {
        if (!items.isEmpty()) {
            return items.remove(0);
        }
        return null;
    }

    // ============================================================
    // OPERATION 3 : PEEK
    //
    // 1. Check whether queue is empty.
    // 2. Return the first element without removing it.
    // 3. Return null if queue is empty.
    //
    // Time Complexity:  O(1)
    // Space Complexity: O(1)
    // ============================================================

    public Integer peek() {
        if (!items.isEmpty()) {
            return items.get(0);
        }
        return null;
    }

    // ============================================================
    // OPERATION 4 : ISEMPTY
    //
    // 1. Check whether the ArrayList contains elements.
    //
    // Time Complexity:  O(1)
    // Space Complexity: O(1)
    // ============================================================

    public boolean isEmpty() {
        return items.isEmpty();
    }

    // ============================================================
    // OPERATION 5 : SIZE
    //
    // 1. Return the number of elements in the queue.
    //
    // Time Complexity:  O(1)
    // Space Complexity: O(1)
    // ============================================================

    public int size() {
        return items.size();
    }

    // MAIN METHOD

    public static void main(String[] args) {

        // Create Queue

        Queue queue = new Queue();

        // ENQUEUE ELEMENTS

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);

        System.out.println("Queue: " + queue.items);

        // DEQUEUE ELEMENT

        Integer removed = queue.dequeue();

        // PEEK FRONT ELEMENT

        Integer front = queue.peek();

        System.out.println("Queue Dequeue: " + removed);
        System.out.println("Queue Peek: " + front);
        System.out.println("Queue Size: " + queue.size());
        System.out.println("Queue Empty: " + queue.isEmpty());

        System.out.println("--------------------------------");

        System.out.println("Final Queue: " + queue.items);
    }
}
