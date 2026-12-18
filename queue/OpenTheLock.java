
/*
 * OPEN THE LOCK
 *
 * LeetCode: 752
 * Problem: Open the Lock
 * Difficulty: Medium
 *
 * A lock has 4 circular wheels, each containing digits
 * from 0 to 9.
 *
 * Each wheel can be turned one step up or one step down.
 *
 * Given:
 * 1. deadlocks - Combinations that cannot be visited.
 * 2. target    - The destination combination.
 *
 * Return the minimum number of moves required to reach
 * the target from "0000".
 *
 * Return -1 if the target cannot be reached.
 *
 * APPROACH:
 * 1. Optimal - Use Level Order BFS.
 * 2. Use a Queue to explore combinations level by level.
 * 3. Use a HashSet to track visited combinations.
 * 4. Use another HashSet to store deadlock combinations.
 * 5. Generate 8 neighbours for every combination:
 *    - Turn each of the 4 wheels up by one.
 *    - Turn each of the 4 wheels down by one.
 * 6. Restore the original digit after generating neighbours.
 *
 * Time: O(10^4)
 * Space: O(10^4)
 */

package queue;

import java.util.Arrays;
import java.util.Set;
import java.util.HashSet;
import java.util.ArrayDeque;
import java.util.Queue;

public class OpenTheLock {

    // Find minimum moves required to reach target
    public static int unlock(String target, String[] deadlocks) {

        // Store deadlock combinations
        Set<String> dead = new HashSet<>(Arrays.asList(deadlocks));

        // Starting combination is blocked
        if (dead.contains("0000")) {
            return -1;
        }

        // Target is the starting combination
        if (target.equals("0000")) {
            return 0;
        }

        Set<String> seen = new HashSet<>();
        Queue<String> q = new ArrayDeque<>();

        int steps = 0;

        // Insert starting combination
        q.offer("0000");
        seen.add("0000");

        // BFS traversal
        while (!q.isEmpty()) {

            // Capture current level size
            int size = q.size();

            // Process all combinations at current level
            for (int j = 0; j < size; j++) {

                String curr = q.poll();

                // Target reached
                if (curr.equals(target)) {
                    return steps;
                }

                char[] ch = curr.toCharArray();

                // Generate neighbours by turning each wheel
                for (int i = 0; i < 4; i++) {

                    int digit = ch[i] - '0';

                    // Turn wheel up
                    ch[i] = (char) ('0' + (digit + 1) % 10);

                    String up = new String(ch);

                    if (!dead.contains(up) && seen.add(up)) {
                        q.offer(up);
                    }

                    // Turn wheel down
                    ch[i] = (char) ('0' + (digit + 9) % 10);

                    String down = new String(ch);

                    if (!dead.contains(down) && seen.add(down)) {
                        q.offer(down);
                    }

                    // Restore original digit
                    ch[i] = (char) ('0' + digit);
                }
            }

            // Move to next BFS level
            steps++;
        }

        // Target cannot be reached
        return -1;
    }

    public static void main(String[] args) {

        System.out.println("==================================");
        System.out.println("         OPEN THE LOCK");
        System.out.println("==================================");

        // 1. Example 1
        System.out.println("\n--- Example 1 ---");

        String[] deadlocks1 = {
            "0201", "0101", "0102",
            "1212", "2002"
        };

        String target1 = "0202";

        System.out.println("Target: " + target1);
        System.out.println("Minimum Moves: " +
                unlock(target1, deadlocks1));

        // 2. Example 2
        System.out.println("\n--- Example 2 ---");

        String[] deadlocks2 = {
            "8888"
        };

        String target2 = "0009";

        System.out.println("Target: " + target2);
        System.out.println("Minimum Moves: " +
                unlock(target2, deadlocks2));

        // 3. Example 3 - Target Unreachable
        System.out.println("\n--- Example 3 ---");

        String[] deadlocks3 = {
            "8887", "8889", "8878",
            "8898", "8788", "8988",
            "7888", "9888"
        };

        String target3 = "8888";

        System.out.println("Target: " + target3);
        System.out.println("Minimum Moves: " +
                unlock(target3, deadlocks3));

        // 4. Starting Combination is Target
        System.out.println("\n--- Example 4 ---");

        String[] deadlocks4 = {};

        String target4 = "0000";

        System.out.println("Target: " + target4);
        System.out.println("Minimum Moves: " +
                unlock(target4, deadlocks4));

        // 5. Starting Combination is Deadlock
        System.out.println("\n--- Example 5 ---");

        String[] deadlocks5 = {
            "0000", "0001"
        };

        String target5 = "0009";

        System.out.println("Target: " + target5);
        System.out.println("Minimum Moves: " +
                unlock(target5, deadlocks5));

        // 6. Complexity Analysis
        System.out.println("\n==================================");
        System.out.println("       COMPLEXITY ANALYSIS");
        System.out.println("==================================");

        System.out.println("Each Combination: 8 Neighbours");
        System.out.println("Total Combinations: 10,000");

        System.out.println("----------------------------------");
        System.out.println("Time Complexity : O(10^4)");
        System.out.println("Space Complexity: O(10^4)");
        System.out.println("==================================");
    }
}
