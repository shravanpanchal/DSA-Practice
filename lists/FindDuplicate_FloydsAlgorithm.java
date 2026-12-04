
 /*
  * FIND DUPLICATE NUMBER - FLOYD'S ALGORITHM
  *
  * Given an array containing n + 1 integers where each number
  * is between 1 and n, find the duplicate number.
  *
  * Example:
  * Input:  [1, 2, 3, 4, 5, 6, 7, 8, 4]
  * Output: 4
  *
  * APPROACH:
  * 1. Treat array values as pointers to other indices.
  * 2. Use slow and fast pointers to detect a cycle.
  * 3. Reset fast to index 0.
  * 4. Move both pointers one step at a time to find cycle start.
  *
  * Time: O(n) | Space: O(1)
  */

package lists;

public class FindDuplicate_FloydsAlgorithm {

    // ============================================================
    // APPROACH: FLOYD'S CYCLE DETECTION
    //
    // 1. Use slow and fast pointers to detect a cycle.
    // 2. Reset fast to index 0.
    // 3. Move both pointers one step at a time.
    // 4. The meeting point is the duplicate number.
    //
    // Time: O(n) | Space: O(1)
    // ============================================================

    public static int findDuplicate(int[] array) {

        // Detect cycle
        int slow = array[0];
        int fast = array[array[0]];

        while (slow != fast) {
            slow = array[slow];
            fast = array[array[fast]];
        }

        // Find cycle starting point
        fast = 0;

        while (slow != fast) {
            slow = array[slow];
            fast = array[fast];
        }

        return slow;
    }

    public static void main(String[] args) {

        int[] array = {1, 2, 3, 4, 5, 6, 7, 8, 4};

        int result = findDuplicate(array);

        System.out.println("Duplicate Number: " + result + "\nTime: O(n) | Space: O(1)");
    }
}
