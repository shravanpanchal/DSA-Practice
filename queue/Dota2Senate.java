/*
 * DOTA2 SENATE
 *
 * LeetCode: 649
 * Problem: Dota2 Senate
 * Difficulty: Medium
 *
 * Two parties, Radiant (R) and Dire (D), are competing
 * in the Dota2 Senate.
 *
 * Each senator can:
 * 1. Ban one senator from the opposing party.
 * 2. Exercise their right in the next round.
 *
 * Senators take turns in the order they appear
 * in the given senate string.
 *
 * Given:
 * 1. senate - A string containing 'R' (Radiant)
 *             and 'D' (Dire).
 *
 * Return:
 * 1. "Radiant" if Radiant wins.
 * 2. "Dire" if Dire wins.
 *
 * APPROACH:
 * 1. Optimal - Use Queue Simulation.
 * 2. Insert all senators into a Queue.
 * 3. Maintain two counters for active Radiant and Dire senators.
 * 4. Maintain two pending ban counters for both parties.
 * 5. Process senators one by one:
 *    - If already banned, remove the senator.
 *    - Otherwise, ban one opposing senator.
 *    - Add the active senator back to the Queue.
 * 6. Continue until one party has no senators remaining.
 * 7. Return the winning party.
 *
 * Time: O(n)
 * Space: O(n)
 */

package queue;

import java.util.ArrayDeque;
import java.util.Queue;

public class Dota2Senate {

    // Find the winning party
    public static String winner(String senate) {

        Queue<Character> queue = new ArrayDeque<>();

        int radiantCount = 0;
        int direCount = 0;

        // Insert senators and count both parties
        for (char party : senate.toCharArray()) {

            queue.offer(party);

            if (party == 'R') {
                radiantCount++;
            } else {
                direCount++;
            }
        }

        int pendingRadiantBans = 0;
        int pendingDireBans = 0;

        // Simulate the banning process
        while (radiantCount > 0 && direCount > 0) {

            char current = queue.poll();

            if (current == 'R') {

                if (pendingRadiantBans > 0) {
                    pendingRadiantBans--;
                    radiantCount--;
                } else {
                    pendingDireBans++;
                    queue.offer(current);
                }

            } else {

                if (pendingDireBans > 0) {
                    pendingDireBans--;
                    direCount--;
                } else {
                    pendingRadiantBans++;
                    queue.offer(current);
                }
            }
        }

        return radiantCount > 0 ? "Radiant" : "Dire";
    }

    // Reusable test method
    private static void runTest(String senate) {

        System.out.println("Senate: " + senate);
        System.out.println("Winner: " + winner(senate));
        System.out.println("----------------------------------");
    }

    public static void main(String[] args) {

        System.out.println("==================================");
        System.out.println("          DOTA2 SENATE");
        System.out.println("==================================");

        // Test cases
        runTest("RD");
        runTest("RDD");
        runTest("RRDDD");
        runTest("DDRRR");
        runTest("RRR");
        runTest("DDD");

        // Complexity Analysis
        System.out.println("\n==================================");
        System.out.println("       COMPLEXITY ANALYSIS");
        System.out.println("==================================");

        System.out.println("Time Complexity : O(n)");
        System.out.println("Space Complexity: O(n)");

        System.out.println("==================================");
    }
}