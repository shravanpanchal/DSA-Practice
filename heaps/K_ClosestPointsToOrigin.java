/*
 * K CLOSEST POINTS TO ORIGIN
 *
 * LeetCode: 973
 * Problem: K Closest Points to Origin
 * Difficulty: Medium
 *
 * We are given an array of points where points[i] = [x, y].
 *
 * Return the K closest points to the origin (0, 0).
 *
 * Distance Formula:
 * d = sqrt(x*x + y*y)
 *
 * We can ignore sqrt and compare squared distances:
 * d = x*x + y*y
 *
 * APPROACH:
 * 1. Use Max Heap (PriorityQueue).
 * 2. Store points based on their squared distance.
 * 3. The farthest point stays at the root.
 * 4. Insert each point into the heap.
 * 5. If heap size exceeds K, remove the farthest point.
 * 6. At the end, the heap contains K closest points.
 * 7. Convert the heap into a 2D array and return it.
 *
 * Time: O(n log k)
 * Space: O(k)
 */

package heaps;

import java.util.PriorityQueue;
import java.util.Arrays;

public class K_ClosestPointsToOrigin {

    public static int[][] kPoints(int[][] points, int k) {

        // Create Max Heap based on squared distance
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>(
            (a, b) -> Integer.compare(
                distance(b), distance(a)
            )
        );

        // Maintain heap size K
        for (int[] point : points) {

            maxHeap.add(point);

            if (maxHeap.size() > k) {
                maxHeap.poll();
            }
        }

        // Convert heap into 2D array
        return maxHeap.toArray(new int[0][]);
    }

    // Calculate squared distance
    private static int distance(int[] point) {
        return point[0] * point[0] + point[1] * point[1];
    }

    public static void main(String[] args) {

        int[][] points = {
            {1, 3},
            {-2, 2},
            {5, 8},
            {0, 1}
        };

        int k = 2;

        int[][] result = kPoints(points, k);

        System.out.println("==============================");
        System.out.println("    K CLOSEST POINTS");
        System.out.println("==============================");

        for (int[] point : result) {
            System.out.println(Arrays.toString(point));
        }

        System.out.println("==============================");
        System.out.println("Time Complexity : O(n log k)");
        System.out.println("Space Complexity: O(k)");
        System.out.println("==============================");
    }
}
