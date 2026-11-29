
/*
 * SEARCH IN ROTATED SORTED ARRAY
 *
 * Given an array sorted in ascending order and rotated
 * at an unknown pivot, search for the target element.
 *
 * Return the index of the target if found.
 * Otherwise, return -1.
 *
 * You must write an algorithm with O(log n) runtime complexity
 * 
 * Example:
 *
 * array = {4, 5, 6, 7, 0, 1, 2}
 * target = 4
 *
 * Output: 0
 *
 * APPROACHES:
 *
 * 1. Brute Force
 *    Time: O(log n)
 *    Space: O(1)
 *
 * 2. Binary Search
 *    Time: O(log n)
 *    Space: O(1)
 */

package algorithm.searching;

public class SearchInRotatedSortedArray {


    // ============================================================
    // APPROACH 1: BRUTE FORCE
    //
    // 1. Traverse the array from beginning to end.
    // 2. Compare each element with the target.
    // 3. If the target is found, return its index.
    // 4. If the target is not found, return -1.
    //
    // Time: O(n)
    // Space: O(1)
    // ============================================================
	
	public static int findNumBrute(int[] nums, int target) {
		
		int left = 0;
		int right = nums.length - 1;
		
		if (nums[left] <= nums [right]) {
			//return binary search target
		}
		boolean done = true;
		int temp = 0;

		while (done) {
			
			int mid = left + (right - left)/2;
			
			
			if (left <= right) {
				
				if (nums[mid] == target) {
					return mid;
				}
				
				else if (nums[mid] < nums[right]) {
					if (temp == 0) {
						temp  = mid;
					}
					
					left = mid + 1;
				}
				
				else {
					if (temp == 0) {
						temp -= mid;
					}
					
					right = mid - 1;
				}
			}
			else {
				if (temp < 0) {
					left = -(temp + 1);
					right = nums.length - 1;
				}
				else {
					left = 0;
					right = temp - 1;
				}
			}
			
		}
		return -1;
	}


    // ============================================================
    // APPROACH 2: BINARY SEARCH
    //
    // 1. Calculate mid using low and high.
    // 2. If array[mid] equals target, return mid.
    // 3. Check which half of the array is sorted.
    //
    // 4. If the right half is sorted:
    //    - Check whether target lies in the right half.
    //    - If yes, search right.
    //    - Otherwise, search left.
    //
    // 5. If the left half is sorted:
    //    - Check whether target lies in the left half.
    //    - If yes, search left.
    //    - Otherwise, search right.
    //
    // Time: O(log n)
    // Space: O(1)
    // ============================================================

    public static int findNum(int[] array, int target) {

        int low = 0;
        int high = array.length - 1;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            // Target found
            if (array[mid] == target) {

                return mid;
            }

            // Right half is sorted
            else if (array[mid] <= array[high]) {

                // Target lies in the right sorted half
                if (target > array[mid] && target <= array[high]) {

                    low = mid + 1;
                }

                // Search the left half
                else {

                    high = mid - 1;
                }
            }

            // Left half is sorted
            else {

                // Target lies in the left sorted half
                if (target >= array[low] && target < array[mid]) {

                    high = mid - 1;
                }

                // Search the right half
                else {

                    low = mid + 1;
                }
            }
        }

        return -1;
    }


    public static void main(String[] args) {

        int[] array = {4, 5, 6, 7, 0, 1, 2};

        int target = 4;

        // Approach 1: Brute Force
        System.out.println(
            "Brute Force\n" +
            "Time: O(n)\n" +
            "Space: O(1)\n" +
            "Target Index: " + findNumBrute(array, target)
        );

        System.out.println();

        // Approach 2: Binary Search
        System.out.println(
            "Binary Search\n" +
            "Time: O(log n)\n" +
            "Space: O(1)\n" +
            "Target Index: " + findNum(array, target)
        );
    }
}
