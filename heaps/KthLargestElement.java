/*
 * KTH LARGEST ELEMENT
 *
 * Problem: Kth Largest Element in an Array
 * LeetCode: 215
 * Difficulty: Medium
 *
 * We are given an integer array and an integer k.
 *
 * Return the kth largest element in the array.
 *
 * APPROACH:
 * 1. Use Min Heap (PriorityQueue).
 * 2. Insert all elements into the heap.
 * 3. Maintain heap size K.
 * 4. If heap size exceeds K, remove the smallest element.
 * 5. At the end, the root of the Min Heap is the kth largest element.
 *
 * Time: O(n log k)
 * Space: O(k)
 */

package heaps;

import java.util.PriorityQueue;

public class KthLargestElement {

    public static int kthLargest(int[] array, int k) {

        // Create Min Heap
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        // Maintain heap size K
        for (int i = 0; i < array.length; i++) {

            minHeap.add(array[i]);

            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }

        // Return kth largest element
        return minHeap.peek();
    }

    public static void main(String[] args) {

        int[] array = {3, 2, 1, 5, 6, 4};

        int k = 2;

        System.out.println("Kth Largest Element: "
                + kthLargest(array, k));
    }
}