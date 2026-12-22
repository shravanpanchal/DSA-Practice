
/*
 * Min Heap:
 * A Min Heap is a complete binary tree that follows the
 * Min Heap property. This means every parent node is
 * smaller than or equal to its child nodes.
 *
 * The smallest element is always present at the root (index 0).
 *
 * Main Operations:
 * 1. Insert     - Adds an element to the heap and restores
 *                 the Min Heap property using Heapify Up.
 * 2. ExtractMin - Removes and returns the smallest element.
 *                 Restores the heap using Heapify Down.
 * 3. Peek       - Returns the smallest element without removing it.
 * 4. Size       - Returns the number of elements in the heap.
 * 5. IsEmpty    - Checks whether the heap is empty.
 *
 * Helper Methods:
 * 1. Parent       - Returns the parent index of an element.
 * 2. LeftChild    - Returns the left child index.
 * 3. RightChild   - Returns the right child index.
 * 4. Swap         - Swaps two elements in the heap.
 * 5. HeapifyUp    - Moves an element upwards to restore heap property.
 * 6. HeapifyDown  - Moves an element downwards to restore heap property.
 *
 * Array Representation:
 * Parent Index     = (i - 1) / 2
 * Left Child Index = (2 * i) + 1
 * Right Child Index= (2 * i) + 2
 *
 * Time Complexity:
 * Insert       - O(log n)
 * ExtractMin   - O(log n)
 * Peek         - O(1)
 * Size         - O(1)
 * IsEmpty      - O(1)
 *
 * A Min Heap can be implemented using ArrayList or arrays.
 */

package heaps;

import java.util.ArrayList;

public class MinHeap {

    private ArrayList<Integer> heap;

    public MinHeap() {
        heap = new ArrayList<>();
    }

    // Get parent index
    private int parent(int i) {
        return (i - 1) / 2;
    }

    // Get right child index
    private int rightChild(int i) {
        return (i * 2) + 2;
    }

    // Get left child index
    private int leftChild(int i) {
        return (i * 2) + 1;
    }

    // Swap two elements in Heap
    private void swap(int i, int j) {

        int temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }

    // Restore Min Heap property upwards
    private void heapifyUp(int index) {

        while (index > 0 &&
               heap.get(index) < heap.get(parent(index))) {

            swap(index, parent(index));

            index = parent(index);
        }
    }

    // Restore Min Heap property downwards
    private void heapifyDown(int index) {

        int size = heap.size();

        while (true) {

            int smallest = index;

            int left = leftChild(index);
            int right = rightChild(index);

            if (left < size &&
                heap.get(smallest) > heap.get(left)) {

                smallest = left;
            }

            if (right < size &&
                heap.get(smallest) > heap.get(right)) {

                smallest = right;
            }

            if (index == smallest) {
                break;
            }

            swap(index, smallest);

            index = smallest;
        }
    }

    // Add element to Min Heap
    public void insert(int item) {

        heap.add(item);

        heapifyUp(heap.size() - 1);
    }

    // Remove and return minimum element
    public int extractMin() {

        if (heap.isEmpty()) {
            throw new IllegalStateException("Heap is Empty");
        }

        swap(0, heap.size() - 1);

        int min = heap.remove(heap.size() - 1);

        if (!heap.isEmpty()) {
            heapifyDown(0);
        }

        return min;
    }

    // Return minimum element without removing it
    public int peek() {

        if (heap.isEmpty()) {
            throw new IllegalStateException("Heap is Empty");
        }

        return heap.get(0);
    }

    // Get number of elements
    public int size() {
        return heap.size();
    }

    // Check whether Heap is empty
    public boolean isEmpty() {
        return heap.isEmpty();
    }

    public static void main(String[] args) {

        // Create Min Heap
        MinHeap minHeap = new MinHeap();

        // Insert elements
        minHeap.insert(20);
        minHeap.insert(10);
        minHeap.insert(30);
        minHeap.insert(5);
        minHeap.insert(15);

        // Get minimum element
        System.out.println("Min Heap Peek : " + minHeap.peek());

        // Remove minimum element
        System.out.println("Min Heap Extract : " + minHeap.extractMin());

        // Get heap size
        System.out.println("Min Heap Size : " + minHeap.size());

        // Check if heap is empty
        System.out.println("Is Heap Empty : " + minHeap.isEmpty());
    }
}
