/*
 * DAILY TEMPERATURES
 *
 * LeetCode: 739
 *
 * Given an array of daily temperatures, return an array answer
 * such that answer[i] is the number of days you have to wait
 * after the ith day to get a warmer temperature.
 *
 * If there is no future day for which this is possible,
 * answer[i] = 0.
 *
 * Example:
 *
 * Input:  temperatures = [73,74,75,71,69,72,76,73]
 * Output: [1,1,4,2,1,1,0,0]
 *
 * Input:  temperatures = [30,40,50,60]
 * Output: [1,1,1,0]
 *
 * Input:  temperatures = [30,60,90]
 * Output: [1,1,0]
 */

package stack;

import java.util.Stack;
import java.util.Arrays;


public class DailyTemperatures {


    // ============================================================
    // APPROACH 1: BRUTE FORCE (NESTED LOOPS)
    //
    // 1. Iterate through each day's temperature.
    // 2. Check all the following days.
    // 3. Find the first day with a warmer temperature.
    // 4. Store the difference between the two day indexes.
    // 5. If no warmer day exists, store 0.
    //
    // Time: O(n^2) | Space: O(1) Auxiliary
    // ============================================================

    public static int[] dailyTemperaturesBruteForce(int[] temperatures) {
    	int n = temperatures.length;
    	int[] answers = new int[n];
    	
    	for (int i = 0; i < n; i++) {
    		
    		for (int j = i + 1; j < n; j++) {
    			
    			if (temperatures[j] > temperatures[i]) {
    				answers[i] = j - i;
    				break;
    			}
    		}
    		
    	}
    	return answers;
    	
    }

    


    // ============================================================
    // APPROACH 2: STACK (MONOTONIC DECREASING STACK)
    //
    // 1. Create an answer array initialized with 0.
    // 2. Use a stack to store indexes of temperatures.
    // 3. Iterate through the temperature array.
    // 4. If the current temperature is greater than the
    //    temperature at the index on top of the stack:
    //       a. Pop the index from the stack.
    //       b. Calculate the number of days waited.
    //       c. Store the result in the answer array.
    // 5. Push the current index onto the stack.
    // 6. Remaining indexes have no warmer future day,
    //    so their answer remains 0.
    //
    // Time: O(n) | Space: O(n)
    // ============================================================

    public static int[] dailyTemperaturesStack(int[] temperatures) {

    	Stack<Integer> st = new Stack<>();
    	int n = temperatures.length;
    	int[] answers = new int[n];
    	
    	for (int i = 0; i < n; i++) {
			while (!st.isEmpty() && temperatures[i] > temperatures[st.peek()]) {
				int d = st.pop();
				answers[d] = i - d;
				
    			}
    			st.add(i);
    		}
        return answers;

    }


    public static void main(String[] args) {

        // Test input arrays
        int[] arr1 = {73, 74, 75, 71, 69, 72, 76, 73};

        int[] arr2 = {30, 40, 50, 60};

        int[] arr3 = {30, 60, 90};


        // Approach 1: Brute Force
        System.out.println("APPROACH 1: BRUTE FORCE");

        System.out.println("Time Complexity: O(n^2)");
        System.out.println("Space Complexity: O(1) Auxiliary");

        System.out.println(Arrays.toString(dailyTemperaturesBruteForce(arr1)));
        System.out.println(Arrays.toString(dailyTemperaturesBruteForce(arr2)));
        System.out.println(Arrays.toString(dailyTemperaturesBruteForce(arr3)));


        // Approach 2: Stack (Monotonic Decreasing Stack)
        System.out.println("\nAPPROACH 2: STACK");

        System.out.println("Time Complexity: O(n)");
        System.out.println("Space Complexity: O(n)");

        System.out.println(Arrays.toString(dailyTemperaturesStack(arr1)));
        System.out.println(Arrays.toString(dailyTemperaturesStack(arr2)));
        System.out.println(Arrays.toString(dailyTemperaturesStack(arr3)));
    }
}
