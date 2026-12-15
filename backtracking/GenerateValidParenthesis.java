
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
import java.util.Stack;

public class GenerateValidParenthesis {

    // ============================================================
    // APPROACH 1 : BACKTRACKING
    //
    // 1. Start with an empty string and two counters.
    // 2. Add '(' if opening count < n.
    // 3. Add ')' if closing count < opening count.
    // 4. When string length becomes 2 * n, add it to the result.
    //
    // Time Complexity:  O(n * Cn)
    // Space Complexity: O(n^2) - Excluding output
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
            backpropogate(n, oCount + 1, cCount, current + "(", ans);
        }

        // OPTION 2: ADD CLOSING PARENTHESIS

        if (cCount < oCount) {
            backpropogate(n, oCount, cCount + 1, current + ")", ans);
        }

    }


    // ============================================================
    // APPROACH 2 : ITERATIVE USING STACK (DFS)
    //
    // 1. Use a stack to store intermediate states.
    // 2. Each state stores current string and two counters.
    // 3. Pop a state and check the base condition.
    // 4. Add the combination if string length == 2 * n.
    // 5. Push '(' if opening count < n.
    // 6. Push ')' if closing count < opening count.
    //
    // Time Complexity:  O(n * Cn)
    // Space Complexity: O(n * Cn)
    // ============================================================

    // STATE CLASS

    static class State {

        String current;
        int oCount;
        int cCount;

        State(int oCount, int cCount, String current) {
            this.current = current;
            this.oCount = oCount;
            this.cCount = cCount;
        }
    }


    public static ArrayList<String> generateParenthesisIterative(int n) {

        ArrayList<String> ans = new ArrayList<>();

        Stack<State> stack = new Stack<>();

        // Initialize stack with the initial state (0, 0, "")

        stack.push(new State(0, 0, ""));

        // Process states until the stack becomes empty

        while (!stack.isEmpty()) {

            // Pop the most recent state

            State state = stack.pop();

            int oCount = state.oCount;
            int cCount = state.cCount;
            String current = state.current;

            // BASE CASE

            if (current.length() == 2 * n) {
                ans.add(current);
                continue;
            }

            // OPTION 1: ADD OPENING PARENTHESIS

            if (oCount < n) {
                stack.push(new State(oCount + 1, cCount, current + "("));
            }

            // OPTION 2: ADD CLOSING PARENTHESIS

            if (cCount < oCount) {
                stack.push(new State(oCount, cCount + 1, current + ")"));
            }

        }

        return ans;
    }


    // ============================================================
    // MAIN METHOD
    // ============================================================

    public static void main(String[] args) {

        int[] testCases = {0, 1, 2, 3, 4};

        for (int n : testCases) {

            ArrayList<String> recursive = generateParenthesis(n);

            ArrayList<String> iterative = generateParenthesisIterative(n);

            System.out.println("n = " + n);

            System.out.println("Recursive Output: " + recursive);
            System.out.println("Stack Output:     " + iterative);

            System.out.println("Recursive Count: " + recursive.size());
            System.out.println("Stack Count:     " + iterative.size());

            System.out.println("Results Match: " +
                    (recursive.size() == iterative.size()
                    && recursive.containsAll(iterative)
                    && iterative.containsAll(recursive)));

            System.out.println("--------------------------------");
        }
    }

}
