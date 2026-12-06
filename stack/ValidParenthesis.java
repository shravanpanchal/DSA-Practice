
/*
 * VALID PARENTHESIS
 *
 * Given a string containing '()', '{}' and '[]',
 * determine whether the brackets are valid.
 *
 * Conditions:
 * 1. Every opening bracket must have a matching closing bracket.
 * 2. Brackets must close in the correct order.
 * 3. All opening brackets must be matched.
 *
 * Example:
 * Input:  "{{[[]](()[])}}"
 * Output: true
 *
 * Input:  "{{}}()[[[]]"
 * Output: false
 */

package stack;

import java.util.Stack;
import java.util.HashMap;


public class ValidParenthesis {


    // ============================================================
    // APPROACH 1: STACK (IF-ELSE CONDITIONS)
    //
    // 1. Push opening brackets onto the stack.
    // 2. For closing brackets, check if the stack is empty.
    // 3. Pop and verify the corresponding opening bracket.
    // 4. Finally, check whether the stack is empty.
    //
    // Time: O(n) | Space: O(n)
    // ============================================================

    public static boolean checkParenthesisIfCondition(String str) {

        Stack<Character> st = new Stack<>();

        for (char c : str.toCharArray()) {

            // Push opening brackets
            if (c == '(' || c == '[' || c == '{') {
                st.push(c);
            }

            else {
                // Check if a matching opening bracket exists
                if (st.isEmpty()) return false;

                char top = st.pop();

                // Check if opening and closing brackets match
                if ((top == '(' && c != ')') ||
                    (top == '{' && c != '}') ||
                    (top == '[' && c != ']')) {
                    return false;
                }
            }
        }

        // All opening brackets must be matched
        return st.isEmpty();
    }


    // ============================================================
    // APPROACH 2: STACK (HASHMAP)
    //
    // 1. Store closing brackets as keys and opening brackets as values.
    // 2. Push opening brackets onto the stack.
    // 3. For closing brackets, pop and compare using HashMap.
    // 4. Return false if brackets do not match.
    // 5. Finally, check whether the stack is empty.
    //
    // Time: O(n) | Space: O(n)
    // ============================================================

    public static boolean checkParenthesisHashMap(String str) {

        HashMap<Character, Character> mapParenthesis = new HashMap<>();

        // Map closing brackets to their opening brackets
        mapParenthesis.put(']', '[');
        mapParenthesis.put(')', '(');
        mapParenthesis.put('}', '{');

        Stack<Character> st = new Stack<>();

        for (char c : str.toCharArray()) {

            // Push opening brackets
            if (c == '(' || c == '[' || c == '{') {
                st.push(c);
            }

            // Check closing brackets
            else if (mapParenthesis.containsKey(c)) {

                // Check if a matching opening bracket exists
                if (st.isEmpty()) return false;

                char top = st.pop();

                // Verify the matching bracket
                if (mapParenthesis.get(c) != top) {
                    return false;
                }
            }

            // Reject invalid characters
            else {
                return false;
            }
        }

        // All opening brackets must be matched
        return st.isEmpty();
    }


    public static void main(String[] args) {

        // Test input strings
        String st1 = "{{[[]](()[])}}";
        String st2 = "{{}}()[[[]]";

        // Approach 1: If-Else Conditions
        System.out.println("APPROACH 1: IF-ELSE CONDITIONS");
        System.out.println("Time Complexity: O(n)");
        System.out.println("Space Complexity: O(n)");
        System.out.println(st1 + " : " + checkParenthesisIfCondition(st1));
        System.out.println(st2 + " : " + checkParenthesisIfCondition(st2));

        // Approach 2: HashMap
        System.out.println("\nAPPROACH 2: HASHMAP");
        System.out.println("Time Complexity: O(n)");
        System.out.println("Space Complexity: O(n)");
        System.out.println(st1 + " : " + checkParenthesisHashMap(st1));
        System.out.println(st2 + " : " + checkParenthesisHashMap(st2));
    }
}
