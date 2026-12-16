
/*
 * LONGEST VALID PARENTHESES
 *
 * LeetCode: 32
 *
 * Given a string containing only '(' and ')',
 * find the length of the longest valid (well-formed)
 * parentheses substring.
 *
 * Example:
 * Input:  s = ")()())"
 * Output: 4
 *
 * Explanation:
 * The longest valid parentheses substring is "()()".
 *
 * Input:  s = ""
 * Output: 0
 */

package stack;

import java.util.Stack;

public class LongestValidParenthesis {

    // ============================================================
    // APPROACH 1 : BRUTE FORCE
    //
    // 1. Generate all possible even-length substrings.
    // 2. Check whether each substring contains valid parentheses.
    // 3. Update maximum length whenever a valid substring is found.
    //
    // Time Complexity:  O(n^3)
    // Space Complexity: O(n) - Due to substring creation
    // ============================================================

    public static int longestValidParenthesesBruteForce(String str) {
        int maxLen = 0;

        // Generate all possible starting positions
        for (int i = 0; i < str.length(); i++) {

            // Generate even-length substrings only
            for (int j = i + 1; j < str.length(); j += 2) {

                // Extract current substring
                String sub = str.substring(i, j + 1);

                // Check whether substring contains valid parentheses
                if (ValidParenthesis.checkParenthesisIfCondition(sub)) {
                    maxLen = Math.max(maxLen, j - i + 1);
                }
            }
        }
        return maxLen;
    }

    // ============================================================
    // APPROACH 2 : USING STACK
    //
    // 1. Initialize stack with -1 as the base index.
    // 2. Push the index of every opening parenthesis '('.
    // 3. When ')' is encountered, pop from the stack.
    // 4. If stack becomes empty, push current index as new base.
    // 5. Otherwise, calculate valid length using:
    //       i - stack.peek()
    // 6. Update maximum length.
    //
    // Time Complexity:  O(n)
    // Space Complexity: O(n)
    // ============================================================

    public static int longestValidParenthesesStack(String str) {
        int maxLen = 0;
        Stack<Integer> stack = new Stack<>();

        // Initialize base index
        stack.push(-1);

        // Traverse the string
        for (int i = 0; i < str.length(); i++) {

            // OPTION 1: OPENING PARENTHESIS
            if (str.charAt(i) == '(') {
                stack.push(i);
            }

            // OPTION 2: CLOSING PARENTHESIS
            else {
                // Remove the matching opening index or base index
                stack.pop();

                // No valid opening parenthesis available
                if (stack.isEmpty()) {
                    stack.push(i);
                }

                // Calculate valid substring length
                else {
                    int length = i - stack.peek();
                    maxLen = Math.max(maxLen, length);
                }
            }
        }
        return maxLen;
    }

    // ============================================================
    // APPROACH 3 : TWO POINTERS (LEFT AND RIGHT COUNTERS)
    //
    // 1. Initialize two counters: left and right.
    // 2. Traverse from left to right.
    // 3. If left == right, update maximum length.
    // 4. If right > left, reset both counters.
    // 5. Reset both counters before the second traversal.
    // 6. Traverse from right to left.
    // 7. If left == right, update maximum length.
    // 8. If left > right, reset both counters.
    //
    // Time Complexity:  O(n)
    // Space Complexity: O(1)
    // ============================================================

    public static int longestValidParenthesesTwoPointers(String str) {
        int maxLen = 0;
        int left = 0;
        int right = 0;

        // PASS 1: LEFT TO RIGHT
        // Handles extra closing parentheses ')'
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == '(') {
                left++;
            } else {
                right++;
            }

            // Valid substring found
            if (left == right) {
                maxLen = Math.max(maxLen, 2 * right);
            }

            // More closing parentheses than opening
            else if (right > left) {
                left = 0;
                right = 0;
            }
        }

        // PASS 2: RIGHT TO LEFT
        // Handles extra opening parentheses '('
        left = 0;
        right = 0;

        for (int i = str.length() - 1; i >= 0; i--) {
            if (str.charAt(i) == '(') {
                left++;
            } else {
                right++;
            }

            // Valid substring found
            if (left == right) {
                maxLen = Math.max(maxLen, 2 * left);
            }

            // More opening parentheses than closing
            else if (left > right) {
                left = 0;
                right = 0;
            }
        }
        return maxLen;
    }

    // MAIN METHOD

    public static void main(String[] args) {
        String[] testCases = {
                "",             // 0
                "()",           // 2
                ")()())",       // 4
                "(()",          // 2
                "()(()",        // 2
                "()(())",       // 6
                "((()))",       // 6
                "))))((("       // 0
        };

        for (String str : testCases) {
            int bruteForce = longestValidParenthesesBruteForce(str);
            int stack = longestValidParenthesesStack(str);
            int twoPointers = longestValidParenthesesTwoPointers(str);

            System.out.println("Input: " + str);
            System.out.println("Brute Force:  " + bruteForce);
            System.out.println("Stack:        " + stack);
            System.out.println("Two Pointers: " + twoPointers);
            System.out.println("Results Match: " +
                    (bruteForce == stack && stack == twoPointers));
            System.out.println("------------------------------------");
        }
    }
}
