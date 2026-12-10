
/*
 * CAR FLEET
 *
 * LeetCode: 853
 *
 * There are n cars going to the same destination along a one-lane road.
 *
 * Given:
 * - target: Destination position
 * - position[i]: Starting position of the ith car
 * - speed[i]: Speed of the ith car
 *
 * A car cannot pass another car. When a car catches up to another car,
 * it joins the fleet and travels at the slower car's speed.
 *
 * Return the number of car fleets that will arrive at the destination.
 *
 * Example 1:
 * Input:
 * target = 12
 * position = [10, 8, 0, 5, 3]
 * speed    = [2, 4, 1, 1, 3]
 * Output: 3
 *
 * Example 2:
 * Input:
 * target = 10
 * position = [3]
 * speed    = [3]
 * Output: 1
 */

package stack;

import java.util.Arrays;
import java.util.Stack;

public class CarFleet {

    // ============================================================
    // APPROACH 1: SORTING + GREEDY
    //
    // 1. Calculate the time required by each car to reach target.
    // 2. Sort cars by descending starting position.
    // 3. Traverse cars from closest to target.
    // 4. If current time > previous fleet time:
    //      - A new fleet is formed.
    //      - Update previous fleet time.
    // 5. Otherwise, the car joins the fleet ahead.
    //
    // Time Complexity:  O(n log n)
    // Space Complexity: O(n)
    // ============================================================

    public static int carFleet(int target, int[] position, int[] speed) {

        int n = position.length;

        double[][] cars = new double[n][2];

        for (int i = 0; i < n; i++) {
            cars[i][0] = position[i];
            cars[i][1] = (double) (target - position[i]) / speed[i];
        }

        Arrays.sort(cars, (a, b) -> Double.compare(b[0], a[0]));

        int count = 0;
        double prevTime = 0;

        for (double[] car : cars) {

            double currTime = car[1];

            if (currTime > prevTime) {
                count++;
                prevTime = currTime;
            }
        }

        return count;
    }


    // ============================================================
    // APPROACH 2: SORTING + STACK
    //
    // 1. Calculate the time required by each car to reach target.
    // 2. Sort cars by descending starting position.
    // 3. Traverse cars from closest to target.
    // 4. If stack is empty or current time > stack top:
    //      - Push current time (new fleet).
    // 5. Otherwise, the car joins the fleet ahead.
    //
    // Time Complexity:  O(n log n)
    // Space Complexity: O(n)
    // ============================================================

    public static int carFleetStack(int target, int[] position, int[] speed) {

        int n = position.length;

        double[][] cars = new double[n][2];

        for (int i = 0; i < n; i++) {
            cars[i][0] = position[i];
            cars[i][1] = (double) (target - position[i]) / speed[i];
        }

        Arrays.sort(cars, (a, b) -> Double.compare(b[0], a[0]));

        Stack<Double> st = new Stack<>();

        for (double[] car : cars) {

            double currTime = car[1];

            if (st.isEmpty() || currTime > st.peek()) {
                st.push(currTime);
            }
        }

        return st.size();
    }



    public static void main(String[] args) {

        // Test Case 1
        int target1 = 12;
        int[] position1 = {10, 8, 0, 5, 3};
        int[] speed1 = {2, 4, 1, 1, 3};

        // Test Case 2
        int target2 = 10;
        int[] position2 = {3};
        int[] speed2 = {3};

        // Test Case 3
        int target3 = 100;
        int[] position3 = {0, 2, 4};
        int[] speed3 = {4, 2, 1};

        // Test Case 4
        int target4 = 10;
        int[] position4 = {6, 8};
        int[] speed4 = {3, 2};

        // Test Case 5
        int target5 = 10;
        int[] position5 = {0, 4, 2};
        int[] speed5 = {2, 1, 3};


        // APPROACH 1: SORTING + GREEDY

        System.out.println("==================================");
        System.out.println("APPROACH 1: SORTING + GREEDY");
        System.out.println("==================================");

        System.out.println("Time Complexity: O(n log n)");
        System.out.println("Space Complexity: O(n)");

        System.out.println("Test Case 1: " +
                carFleet(target1, position1, speed1));

        System.out.println("Test Case 2: " +
                carFleet(target2, position2, speed2));

        System.out.println("Test Case 3: " +
                carFleet(target3, position3, speed3));

        System.out.println("Test Case 4: " +
                carFleet(target4, position4, speed4));

        System.out.println("Test Case 5: " +
                carFleet(target5, position5, speed5));


        // APPROACH 2: SORTING + STACK

        System.out.println("\n==================================");
        System.out.println("APPROACH 2: SORTING + STACK");
        System.out.println("==================================");

        System.out.println("Time Complexity: O(n log n)");
        System.out.println("Space Complexity: O(n)");

        System.out.println("Test Case 1: " +
                carFleetStack(target1, position1, speed1));

        System.out.println("Test Case 2: " +
                carFleetStack(target2, position2, speed2));

        System.out.println("Test Case 3: " +
                carFleetStack(target3, position3, speed3));

        System.out.println("Test Case 4: " +
                carFleetStack(target4, position4, speed4));

        System.out.println("Test Case 5: " +
                carFleetStack(target5, position5, speed5));
    }
}
