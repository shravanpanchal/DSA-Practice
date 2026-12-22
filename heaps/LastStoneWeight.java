/*
 * LAST STONE WEIGHT
 *
 * LeetCode: 1046
 * Problem: Last Stone Weight
 * Difficulty: Easy
 *
 * We are given an array of stones where each element
 * represents the weight of a stone.
 *
 * Rules:
 * 1. Select the two heaviest stones.
 * 2. If both stones have equal weight, destroy both.
 * 3. If weights are different:
 *    - Destroy the smaller stone.
 *    - The larger stone is replaced with their difference.
 * 4. Repeat until at most one stone remains.
 *
 * Return the weight of the remaining stone.
 * Return 0 if all stones are destroyed.
 *
 * APPROACH:
 * 1. Use Max Heap (PriorityQueue).
 * 2. Insert all stones into the heap.
 * 3. Extract two maximum elements.
 * 4. Insert their difference if unequal.
 * 5. Repeat until at most one stone remains.
 *
 * Time: O(n log n)
 * Space: O(n)
 */

package heaps;

import java.util.PriorityQueue;

public class LastStoneWeight {

    public static int calc(int[] stones) {

        // Create Max Heap
        PriorityQueue<Integer> maxHeap =
                new PriorityQueue<>((a, b) -> Integer.compare(b, a));

        // Insert all stones
        for (int stone : stones) {
            maxHeap.offer(stone);
        }

        // Smash two heaviest stones
        while (maxHeap.size() > 1) {

            int a = maxHeap.poll();
            int b = maxHeap.poll();

            if (a != b) {
                maxHeap.offer(a - b);
            }
        }

        // Return remaining stone
        return maxHeap.isEmpty() ? 0 : maxHeap.poll();
    }

    public static void main(String[] args) {

        int[][] testCases = {
            {2, 7, 4, 1, 8, 1},
            {1},
            {2, 2},
            {5, 5, 5, 5},
            {10, 4, 3}
        };

        System.out.println("==================================");
        System.out.println("         LAST STONE WEIGHT");
        System.out.println("==================================");

        for (int i = 0; i < testCases.length; i++) {
            System.out.println("\nExample " + (i + 1));
            System.out.println("Stones: " +
                    java.util.Arrays.toString(testCases[i]));
            System.out.println("Result: " + calc(testCases[i]));
        }

        System.out.println("\n==================================");
        System.out.println("       COMPLEXITY ANALYSIS");
        System.out.println("==================================");
        System.out.println("Time Complexity : O(n log n)");
        System.out.println("Space Complexity: O(n)");
        System.out.println("==================================");
    }
}
