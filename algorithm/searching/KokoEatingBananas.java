/*
 * KOKO EATING BANANAS
 *
 * Koko is eating bananas from several piles.
 *
 * She can choose an eating speed of k bananas per hour.
 *
 * Each hour, she chooses one pile and eats up to k bananas.
 *
 * Given an array of piles and the maximum number of hours h,
 * return the minimum eating speed required to finish all bananas.
 *
 *
 * Example:
 *
 * Input:
 * piles = [3, 6, 7, 11]
 * h = 8
 *
 * Output:
 * 4
 *
 *
 * APPROACH:
 *
 * 1. K ranges from 1 to max(piles).
 * 2. Apply Binary Search on Answer.
 * 3. Check if mid speed satisfies the condition.
 * 4. If valid, search left for a smaller K.
 * 5. If invalid, search right for a larger K.
 * 6. Return left (minimum valid K).
 *
 * IMPORTANT:
 *
 * (pile + speed - 1) / speed
 *
 * This performs ceiling division using integer arithmetic.
 *
 *
 * Time: O(n * log m)
 * Space: O(1)
 *
 * n = Number of piles
 * m = Maximum number of bananas in a pile
 *
 */


package algorithm.searching;


public class KokoEatingBananas {


    // ============================================================
    // APPROACH: BINARY SEARCH ON ANSWER
    // Time: O(n * log m)
    // Space: O(1)
    // ============================================================


    public static int minEatingSpeed(int[] piles, int h) {


        // Define the search space.

        int left = 1;
        int right = 0;


        // Find the maximum pile size.

        for (int pile : piles) {

            right = Math.max(pile, right);
        }


        // Apply Binary Search on Answer.

        while (left <= right) {


            // Calculate the middle eating speed.

            int mid = left + (right - left) / 2;


            // Check whether Koko can finish all piles
            // within the given number of hours.

            if (canFinish(piles, mid, h)) {


                // Current speed is valid.
                // Try to find a smaller valid speed.

                right = mid - 1;
            }

            else {


                // Current speed is too slow.
                // Try a larger eating speed.

                left = mid + 1;
            }
        }


        // left represents the minimum valid eating speed.

        return left;
    }



    // ============================================================
    // HELPER METHOD: CHECK IF KOKO CAN FINISH
    // Time: O(n)
    // Space: O(1)
    // ============================================================


    public static boolean canFinish(int[] piles, int speed, int h) {


        // Total hours required for all piles.

        long hours = 0;


        // Calculate the hours required for each pile.

        for (int pile : piles) {


        	// java floors all integer divisions 
        	// By adding (speed - 1), we push the quotient upward
        	// when there is a remainder, without changing exact divisions.
        	//
        	// Let a = bQ + C, where 0 <= C < b.
        	//
        	// Therefore:
        	// a / b = Q + C / b
        	//
        	// Since 0 <= C / b < 1:
            hours += (pile + speed - 1) / speed;
        }


        // Check whether Koko can finish within h hours.

        return hours <= h;
    }



    public static void main(String[] args) {


        int[] piles = {3, 6, 7, 11};

        int h = 8;


        int result = minEatingSpeed(piles, h);	


        System.out.println("KOKO EATING BANANAS");

        System.out.println("Minimum Eating Speed: " + result);


        System.out.println();

        System.out.println("Time Complexity: O(n * log m)");

        System.out.println("Space Complexity: O(1)");
    }
}