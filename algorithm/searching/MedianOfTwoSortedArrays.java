/*
- MEDIAN OF TWO SORTED ARRAYS
 *
- Given two sorted arrays arr1 and arr2 of sizes m and n respectively,
- return the median of the two sorted arrays.
 *
- The overall run time complexity should be O(log(min(m, n))).
 *
 *
- Example 1:
 *
- Input:
- arr1 = [1, 3]
- arr2 = [2]
 *
- Output:
- 2.0
 *
 *
- Example 2:
 *
- Input:
- arr1 = [1, 2]
- arr2 = [3, 4]
 *
- Output:
- 2.5
 *
 *
- APPROACH:
 *
- 1. Ensure arr1 is the smaller array to minimize binary search range.
- 2. Partition both arrays so the left half has (m + n + 1) / 2 elements.
- 3. Apply Binary Search on partition1 (from 0 to m).
- 4. Derive partition2 = halfLength - partition1.
- 5. Check if max(left1, left2) <= min(right1, right2).
- 6. If valid, compute median based on odd or even total length.
- 7. If left1 > right2, move partition1 left; otherwise move right.
 *
- IMPORTANT:
 *
- left1 <= right2 && left2 <= right1
 *
- This ensures every element in the combined left partition is less than
- or equal to every element in the combined right partition.
 *
 *
- Time: O(log(min(m, n)))
- Space: O(1)
 *
- m = Length of smaller array
- n = Length of larger array
 *
 */


package algorithm.searching;


import java.util.Arrays;


public class MedianOfTwoSortedArrays {


    // ============================================================
    // APPROACH: BINARY SEARCH ON PARTITION
    // Time: O(log(min(m, n)))
    // Space: O(1)
    // ============================================================


    public static double findMedian(int[] arr1, int[] arr2) {


        // Handle null inputs safely.

        if (arr1 == null) arr1 = new int[0];
        if (arr2 == null) arr2 = new int[0];


        int m = arr1.length;
        int n = arr2.length;


        // Handle empty input edge case.

        if (m + n == 0) return -1;


        // Always perform binary search on the smaller array.

        if (m > n) {

            return findMedian(arr2, arr1);
        }


        // Total elements required in the combined left partition.

        int halfLength = (m + n + 1) / 2;


        // Define the binary search range for partition1.

        int left = 0;
        int right = m;


        // Apply Binary Search on the partition index.

        while (left <= right) {


            // Calculate partition indices for both arrays.

            int partition1 = left + (right - left) / 2;
            int partition2 = halfLength - partition1;


            // Determine boundary elements around the partitions.
            // Use sentinel values when a partition sits at an array edge.

            int left1 = (partition1 == 0) ? Integer.MIN_VALUE : arr1[partition1 - 1];
            int right1 = (partition1 == m) ? Integer.MAX_VALUE : arr1[partition1];

            int left2 = (partition2 == 0) ? Integer.MIN_VALUE : arr2[partition2 - 1];
            int right2 = (partition2 == n) ? Integer.MAX_VALUE : arr2[partition2];


            // Check if the current partition is valid.

            if (left1 <= right2 && left2 <= right1) {


                // If total length is odd, median is the max of left elements.

                if ((m + n) % 2 == 1) {

                    return Math.max(left1, left2);
                }


                // If total length is even, median is the average of the two middle elements.

                else {

                    return ((double) Math.max(left1, left2) + Math.min(right1, right2)) / 2;
                }
            }


            // Partition1 is too far right; move left.

            if (left1 > right2) {

                right = partition1 - 1;
            }


            // Partition1 is too far left; move right.

            else {

                left = partition1 + 1;
            }
        }


        // Input arrays were not sorted or invalid.

        return -1;
    }



    public static void main(String[] args) {


        int[] arr1 = {1, 2, 3, 8, 99};

        int[] arr2 = {3, 4, 122};


        double result = findMedian(arr1, arr2);


        System.out.println("MEDIAN OF TWO SORTED ARRAYS");

        System.out.println("Array 1: " + Arrays.toString(arr1));

        System.out.println("Array 2: " + Arrays.toString(arr2));

        System.out.println("Median: " + result);


        System.out.println();

        System.out.println("Time Complexity: O(log(min(m, n)))");

        System.out.println("Space Complexity: O(1)");
    }
}