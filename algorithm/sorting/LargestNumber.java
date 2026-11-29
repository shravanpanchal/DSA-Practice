
/*
 * LARGEST NUMBER
 *
 * Given a list of non-negative integers, arrange them such that
 * they form the largest possible number.
 *
 * Return the largest number as a string.
 *
 * Example:
 *
 * Input:
 * [3, 30, 34, 5, 9]
 *
 * Output:
 * "9534330"
 *
 *
 * APPROACH:
 *
 * 1. Convert integers into strings.
 * 2. Sort using a custom comparator:
 *    Compare (b + a) with (a + b).
 * 3. Concatenate sorted strings.
 * 4. Handle the all-zero case. 
 * 
 * Time: O(n log n * k)
 * Space: O(n * k)
 *
 * n = Number of elements
 * k = Maximum number of digits in an element
 * 
 */


package algorithm.sorting;

import java.util.Arrays;


public class LargestNumber {


    // ============================================================
    // APPROACH: CUSTOM COMPARATOR + GREEDY
    // Time: O(n log n * k)
    // Space: O(n * k)
    // ============================================================


    public static String largestNumber(int[] nums) {

        int n = nums.length;


        // Convert integer array into string array

        String[] array = new String[n];

        for (int i = 0; i < n; i++) {

            array[i] = String.valueOf(nums[i]);
        }


        // Sort using custom comparator
        //
        // Compare two possible combinations:
        //
        // a + b
        // b + a
        //
        // If (b + a) is greater, b should come first.
        //
        // compareTo() performs lexicographical comparison.

        Arrays.sort(array, (a, b) -> {

            return (b + a).compareTo(a + b);
        });


        // Handle the special case:
        // If the largest element is "0",
        // all elements must be zero.

        if (array[0].equals("0")) {

            return "0";
        }


        // Build the largest number

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < n; i++) {

            sb.append(array[i]);
        }


        // Return the final largest number

        return sb.toString();
    }



    public static void main(String[] args) {

        int[] nums = {3, 30, 34, 5, 9};



        String result = largestNumber(nums);


        System.out.println("LARGEST NUMBER");

        System.out.println(result);

        
        System.out.println();

        System.out.println("Time Complexity: O(n log n * k)");

        System.out.println("Space Complexity: O(n * k)");
    }
}
