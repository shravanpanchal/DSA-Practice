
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
    

    // ============================================================
    // APPROACH 3 : USING NSL AND NSR
    //
    // 1. Find Next Smaller Left (NSL) for every bar.
    // 2. Find Next Smaller Right (NSR) for every bar.
    // 3. If no smaller element exists on left, use -1.
    // 4. If no smaller element exists on right, use n.
    // 5. Calculate width using:
    //       width = NSR[i] - NSL[i] - 1
    // 6. Calculate area using:
    //       area = width * height[i]
    // 7. Update maximum area.
    //
    // Time Complexity:  O(n)
    // Space Complexity: O(n)
    // ============================================================

    public static int largestRectangleNSLNSR(int[] height) {

        int n = height.length;

        if (n == 0) {
            return 0;
        }

        int[] nsl = new int[n];
        int[] nsr = new int[n];

        Stack<Integer> st = new Stack<>();

        // FIND NEXT SMALLER LEFT (NSL)

        for (int i = 0; i < n; i++) {

            while (!st.isEmpty() &&
                    height[i] <= height[st.peek()]) {
                st.pop();
            }

            nsl[i] = st.isEmpty() ? -1 : st.peek();

            st.push(i);
        }

        // CLEAR STACK BEFORE FINDING NSR

        st.clear();

        // FIND NEXT SMALLER RIGHT (NSR)

        for (int i = n - 1; i >= 0; i--) {

            while (!st.isEmpty() &&
                    height[i] <= height[st.peek()]) {
                st.pop();
            }

            nsr[i] = st.isEmpty() ? n : st.peek();

            st.push(i);
        }

        // CALCULATE MAXIMUM RECTANGLE AREA

        int maxArea = 0;

        for (int i = 0; i < n; i++) {

            int width = nsr[i] - nsl[i] - 1;

            int area = width * height[i];

            maxArea = Math.max(maxArea, area);
        }

        return maxArea;
    }



    // MAIN METHOD

    public static void main(String[] args) {

    	
        System.out.println("\nTIME AND SPACE COMPLEXITY");

        System.out.println("------------------------------------");

        System.out.println("1. BRUTE FORCE");

        System.out.println("   Time Complexity:  O(n^2)");

        System.out.println("   Space Complexity: O(1)");

        System.out.println();

        System.out.println("2. MONOTONIC STACK");

        System.out.println("   Time Complexity:  O(n)");

        System.out.println("   Space Complexity: O(n)");

        System.out.println();

        System.out.println("3. NSL + NSR");

        System.out.println("   Time Complexity:  O(n)");

        System.out.println("   Space Complexity: O(n)");

        System.out.println("------------------------------------");
        
        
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

            int nslNsr = largestRectangleNSLNSR(height);

            System.out.println("\nInput: " +
                    java.util.Arrays.toString(height));

            System.out.println("Brute Force: " + bruteForce);

            System.out.println("Optimal Stack: " + optimal);

            System.out.println("NSL + NSR: " + nslNsr);

            System.out.println("Results Match: " +
                    (bruteForce == optimal && optimal == nslNsr));

            System.out.println("------------------------------------");
        }


    }
}
