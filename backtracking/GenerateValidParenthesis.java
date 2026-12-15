/*
 * GENERATE VALID PARENTHESES
 *
 * LeetCode: 22
 *
 * Given n pairs of parentheses, generate all possible
 * combinations of well-formed parentheses.
 *
 * Example:
 * Input:  n = 3
 * Output: ["((()))", "(()())", "(())()", "()(())", "()()()"]
 *
 * Explanation:
 * Generate all valid combinations of 3 pairs of parentheses.
 */

package backtracking;

import java.util.ArrayList;

public class GenerateValidParenthesis {

    // ============================================================
    // APPROACH 1 : BACKTRACKING
    //
    // 1. Start with an empty string and two counters.
    // 2. Add '(' if opening count < n.
    // 3. Add ')' if closing count < opening count.
    // 4. When string length becomes 2 * n, add it to the result.
    //
    // Time Complexity:  O(n * 4^n / sqrt(n))
    // Space Complexity: O(n) - Excluding output
    // ============================================================

    public static ArrayList<String> generateParenthesis(int n) {

        ArrayList<String> ans = new ArrayList<>();

        backpropogate(n, 0, 0, "", ans);

        return ans;
    }


    // ============================================================
    // RECURSIVE BACKTRACKING
    //
    // 1. Stop when a complete combination is generated.
    // 2. Try adding '(' if opening parentheses are available.
    // 3. Try adding ')' if it does not make the combination invalid.
    // ============================================================

    private static void backpropogate(int n, int oCount, int cCount,
                                      String current, ArrayList<String> ans) {

        // Base Case

        if (current.length() == 2 * n) {
            ans.add(current);
            return;
        }


        // OPTION 1: ADD OPENING PARENTHESIS

        if (oCount < n) {
            String current1 = current.concat("(");
            backpropogate(n, oCount + 1, cCount, current1, ans);
        }


        // OPTION 2: ADD CLOSING PARENTHESIS

        if (cCount < oCount) {
            String current2 = current.concat(")");
            backpropogate(n, oCount, cCount + 1, current2, ans);
        }

    }


    // MAIN METHOD

    public static void main(String[] args) {

        // Test Case

        System.out.print(generateParenthesis(5));
    }
}