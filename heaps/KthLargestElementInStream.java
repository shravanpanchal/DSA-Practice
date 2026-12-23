/*
 * KTH LARGEST ELEMENT IN A STREAM
 *
 * LeetCode: 703
 * Problem: Kth Largest Element in a Stream
 * Difficulty: Easy
 *
 * We are given an integer K and an initial array of numbers.
 *
 * Design a class to find the Kth largest element in a stream.
 *
 * Every time a new value is added, return the Kth largest element.
 *
 * APPROACH:
 * 1. Use Min Heap (PriorityQueue).
 * 2. Maintain only the K largest elements in the heap.
 * 3. The smallest element stays at the root.
 * 4. Insert each initial number into the heap.
 * 5. If heap size exceeds K, remove the smallest element.
 * 6. When a new value arrives, compare it with the heap root.
 * 7. If it is larger, replace the smallest element.
 * 8. Return the heap root as the Kth largest element.
 *
 * Time: O(n log k) initialization, O(log k) per add
 * Space: O(k)
 */

package heaps;

import java.util.PriorityQueue;

public class KthLargestElementInStream {

    private PriorityQueue<Integer> minHeap;
    private int k;

    // Initialize Min Heap with K largest elements
    public KthLargestElementInStream(int k, int[] nums) {

        this.k = k;
        this.minHeap = new PriorityQueue<>();

        // Maintain heap size K
        for (int num : nums) {

            minHeap.add(num);

            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }
    }

    // Add new value and return Kth largest element
    public int add(int val) {

        // Insert if heap contains fewer than K elements
        if (minHeap.size() < k) {
            minHeap.offer(val);
        }

        // Replace smallest element if new value is larger
        else if (minHeap.peek() < val) {

            minHeap.poll();
            minHeap.offer(val);
        }

        // Root represents Kth largest element
        return minHeap.peek();
    }

    public static void main(String[] args) {

        int k = 3;

        int[] nums = {4, 5, 8, 2};

        KthLargestElementInStream kthLargest =
            new KthLargestElementInStream(k, nums);

        System.out.println("==============================");
        System.out.println(" KTH LARGEST ELEMENT IN STREAM");
        System.out.println("==============================");

        System.out.println("Add 3 : " + kthLargest.add(3));
        System.out.println("Add 5 : " + kthLargest.add(5));
        System.out.println("Add 10: " + kthLargest.add(10));
        System.out.println("Add 9 : " + kthLargest.add(9));
        System.out.println("Add 4 : " + kthLargest.add(4));

        System.out.println("==============================");
        System.out.println("Initialization: O(n log k)");
        System.out.println("Add Operation: O(log k)");
        System.out.println("Space Complexity: O(k)");
        System.out.println("==============================");
    }
}