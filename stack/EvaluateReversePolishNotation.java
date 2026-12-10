
/*
 * EVALUATE REVERSE POLISH NOTATION
 *
 * LeetCode: 150
 *
 * Evaluate an arithmetic expression in Reverse Polish Notation.
 *
 * Operators: +, -, *, /
 *
 * Example:
 * Input:  "23+4*"
 * Output: 20
 *
 * Explanation:
 * (2 + 3) * 4 = 20
 */

package stack;

import java.util.Deque;
import java.util.ArrayDeque;

public class EvaluateReversePolishNotation {

    // ============================================================
    // APPROACH 1: STACK USING DEQUE
    //
    // 1. Traverse the expression character by character.
    // 2. Push operands onto the stack.
    // 3. For operators, pop operands, perform the operation,
    //    and push the result back.
    // 4. Return the final stack element.
    //
    // Time Complexity:  O(n)
    // Space Complexity: O(n)
    // ============================================================

    public static int evaluate(String str) {

        Deque<Integer> stack = new ArrayDeque<>();

        for (char c : str.toCharArray()) {

            switch (c) {

                case '+': {
                    stack.push(stack.pop() + stack.pop());
                    break;
                }

                case '-': {
                    int a = stack.pop();
                    int b = stack.pop();
                    stack.push(b - a);
                    break;
                }

                case '*': {
                    stack.push(stack.pop() * stack.pop());
                    break;
                }

                case '/': {
                    int a = stack.pop();
                    int b = stack.pop();
                    stack.push(b / a);
                    break;
                }

                default: {
                    stack.push(c - '0');
                }
            }
        }

        return stack.pop();
    }


    // ============================================================
    // APPROACH 2: STACK USING ARRAY
    //
    // 1. Use an integer array as a stack with top = -1.
    // 2. Push operands and pop them for operators.
    // 3. Perform the operation and push the result.
    // 4. Return stack[top].
    //
    // Time Complexity:  O(n)
    // Space Complexity: O(n)
    // ============================================================

    public static int evaluateStack(String str) {

        int[] stack = new int[str.length()];
        int top = -1;

        for (char c : str.toCharArray()) {

            switch (c) {

                case '+': {
                    int a = stack[top--];
                    int b = stack[top--];
                    stack[++top] = b + a;
                    break;
                }

                case '-': {
                    int a = stack[top--];
                    int b = stack[top--];
                    stack[++top] = b - a;
                    break;
                }

                case '*': {
                    int a = stack[top--];
                    int b = stack[top--];
                    stack[++top] = b * a;
                    break;
                }

                case '/': {
                    int a = stack[top--];
                    int b = stack[top--];
                    stack[++top] = b / a;
                    break;
                }

                default: {
                    stack[++top] = c - '0';
                }
            }
        }

        return stack[top];
    }


    // MAIN METHOD

    public static void main(String[] args) {

        // Test Cases

        String str1 = "234+*56+*";       // (2 * (3 + 4)) * (5 + 6) = 154
        String str2 = "82/34*+";         // (8 / 2) + (3 * 4) = 16
        String str3 = "123*+45*+";       // (1 + (2 * 3)) + (4 * 5) = 27
        String str4 = "567*+82-/";       // (5 + (6 * 7)) / (8 - 2) = 7
        String str5 = "234*+56*+78*+";   // 2 + (3 * 4) + (5 * 6) + (7 * 8) = 100

        String[] testCases = {str1, str2, str3, str4, str5};


        // APPROACH 1: STACK USING DEQUE

        System.out.println("==================================");
        System.out.println("APPROACH 1: STACK USING DEQUE");
        System.out.println("==================================");

        System.out.println("Time Complexity: O(n)");
        System.out.println("Space Complexity: O(n)");

        for (int i = 0; i < testCases.length; i++) {
            System.out.println("Test Case " + (i + 1) + ": " + evaluate(testCases[i]));
        }


        // APPROACH 2: STACK USING ARRAY

        System.out.println("\n==================================");
        System.out.println("APPROACH 2: STACK USING ARRAY");
        System.out.println("==================================");

        System.out.println("Time Complexity: O(n)");
        System.out.println("Space Complexity: O(n)");

        for (int i = 0; i < testCases.length; i++) {
            System.out.println("Test Case " + (i + 1) + ": " + evaluateStack(testCases[i]));
        }
    }
}
