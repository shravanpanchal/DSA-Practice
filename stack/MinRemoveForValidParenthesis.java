
/*
 * MINIMUM REMOVE TO MAKE VALID PARENTHESES
 *
 * LeetCode: 1249
 *
 * Given a string containing '(' and ')' along with other characters,
 * remove the minimum number of parentheses to make the string valid.
 *
 * Example:
 * Input:  "lee(t(c)o)de)"
 * Output: "lee(t(c)o)de"
 *
 * Explanation:
 * Remove the extra closing parenthesis.
 */

package stack;

import java.util.HashSet;
import java.util.Stack;

public class MinRemoveForValidParenthesis {

    // ============================================================
    // APPROACH 1: STACK + HASHSET
    //
    // 1. Push opening parenthesis indices onto the stack.
    // 2. For unmatched closing parentheses, store their indices.
    // 3. Store remaining opening parenthesis indices.
    // 4. Build the result by skipping all marked indices.
    //
    // Time Complexity:  O(n)
    // Space Complexity: O(n)
    // ============================================================

    public static String minRemove(String s) {

        HashSet<Integer> removeIndices = new HashSet<>();
        Stack<Integer> stack = new Stack<>();

        int n = s.length();

        for (int i = 0; i < n; i++) {

            char c = s.charAt(i);

            if (c == '(') {
                stack.push(i);
            }
            else if (c == ')') {

                if (stack.isEmpty()) {
                    removeIndices.add(i);
                }
                else {
                    stack.pop();
                }
            }
        }

        while (!stack.isEmpty()) {
            removeIndices.add(stack.pop());
        }

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < n; i++) {

            if (!removeIndices.contains(i)) {
                sb.append(s.charAt(i));
            }
        }

        return sb.toString();
    }


    // MAIN METHOD

    public static void main(String[] args) {

        // Test Cases

        String str1 = "((0) - (78))()((";           // (0) - (78)()
        String str2 = "lee(t(c)o)de)";              // lee(t(c)o)de
        String str3 = "a)b(c)d";                    // ab(c)d
        String str4 = "))((";                       // Empty String
        String str5 = "(a(b(c)d)";                  // a(b(c)d

        String[] testCases = {str1, str2, str3, str4, str5};


        // APPROACH 1: STACK + HASHSET

        System.out.println("==================================");
        System.out.println("APPROACH 1: STACK + HASHSET");
        System.out.println("==================================");

        System.out.println("Time Complexity: O(n)");
        System.out.println("Space Complexity: O(n)");

        for (int i = 0; i < testCases.length; i++) {

            System.out.println(
                "Test Case " + (i + 1) + ": " + minRemove(testCases[i])
            );
        }
    }
}
