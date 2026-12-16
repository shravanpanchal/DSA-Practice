
/*
 * LARGEST RECTANGLE IN HISTOGRAM
 *
 * LeetCode: 84
 *
 * Given an array of integers representing the heights of histogram bars,
 * where the width of each bar is 1, find the area of the largest rectangle
 * that can be formed in the histogram.
 *
 * Example:
 * Input:  height = [2, 1, 5, 6, 2, 3]
 * Output: 10
 *
 * Explanation:
 * The largest rectangle has height 5 and width 2.
 * Area = 5 * 2 = 10.
 */

package stack;

import java.util.Stack;

public class LargestRectangleInHistogram {

    // ============================================================
    // APPROACH 1 : BRUTE FORCE
    //
    // 1. Consider every possible starting index.
    // 2. Initialize minimum height as Integer.MAX_VALUE.
    // 3. Extend the rectangle towards the right.
    // 4. Update minimum height for every new bar.
    // 5. Calculate area using:
    //       width * minimum height
    // 6. Update maximum area.
    //
    // Time Complexity:  O(n^2)
    // Space Complexity: O(1)
    // ============================================================

    public static int largestRectangleBruteForce(int[] height) {

        int n = height.length;

        int maxArea = 0;

        // Generate all possible starting positions
        for (int i = 0; i < n; i++) {

            int minHeight = Integer.MAX_VALUE;

            // Extend rectangle towards the right
            for (int j = i; j < n; j++) {

                // Find minimum height in current range
                minHeight = Math.min(minHeight, height[j]);

                // Calculate current width
                int width = j - i + 1;

                // Calculate rectangle area
                int area = width * minHeight;

                maxArea = Math.max(maxArea, area);
            }
        }

        return maxArea;
    }

    // ============================================================
    // APPROACH 2 : OPTIMAL USING MONOTONIC STACK
    //
    // 1. Use a stack to store indices of histogram bars.
    // 2. Maintain indices in increasing order of bar heights.
    // 3. If current height is smaller than stack top height,
    //    pop the stack.
    // 4. The popped bar represents the rectangle height.
    // 5. Calculate width using:
    //       If stack is empty: width = i
    //       Otherwise: width = i - stack.peek() - 1
    // 6. Calculate area and update maximum area.
    // 7. Process remaining stack elements after traversal.
    //
    // Time Complexity:  O(n)
    // Space Complexity: O(n)
    // ============================================================

    public static int largestRectangleOptimal(int[] height) {

        int n = height.length;

        if (n == 0) {
            return 0;
        }

        int maxArea = 0;

        Stack<Integer> stack = new Stack<>();

        // Traverse the histogram
        for (int i = 0; i < n; i++) {

            // Pop bars whenever current height is smaller
            while (!stack.isEmpty() &&
                    height[i] < height[stack.peek()]) {

                // Height of the popped bar
                int h = height[stack.pop()];

                int width;

                // No smaller bar exists on the left
                if (stack.isEmpty()) {
                    width = i;
                }

                // Calculate width between smaller boundaries
                else {
                    width = i - stack.peek() - 1;
                }

                // Calculate rectangle area
                int area = width * h;

                maxArea = Math.max(maxArea, area);
            }

            // Push current bar index
            stack.push(i);
        }

        // ========================================================
        // PROCESS REMAINING ELEMENTS
        //
        // Remaining bars extend up to the end of the histogram.
        // ========================================================

        while (!stack.isEmpty()) {

            // Height of the popped bar
            int h = height[stack.pop()];

            int width;

            // No smaller bar exists on the left
            if (stack.isEmpty()) {
                width = n;
            }

            // Calculate width using previous smaller boundary
            else {
                width = n - stack.peek() - 1;
            }

            // Calculate rectangle area
            int area = width * h;

            maxArea = Math.max(maxArea, area);
        }

        return maxArea;
    }

    // MAIN METHOD

    public static void main(String[] args) {

        int[][] testCases = {
                {},
                {2},
                {2, 1, 5, 6, 2, 3},
                {2, 4},
                {2, 2, 2, 2},
                {6, 2, 5, 4, 5, 1, 6},
                {1, 2, 3, 4, 5},
                {5, 4, 3, 2, 1}
        };

        for (int[] height : testCases) {

            int bruteForce = largestRectangleBruteForce(height);

            int optimal = largestRectangleOptimal(height);

            System.out.println("Input: " +
                    java.util.Arrays.toString(height));

            System.out.println("Brute Force: " + bruteForce);

            System.out.println("Optimal:     " + optimal);

            System.out.println("Results Match: " +
                    (bruteForce == optimal));

            System.out.println("------------------------------------");
        }
    }
}
