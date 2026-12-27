/*
 * TASK SCHEDULER
 *
 * LeetCode: 621
 * Problem: Task Scheduler
 * Difficulty: Medium
 *
 * Given a char array representing tasks CPU need to do and a non-negative integer n cooldown interval.
 *
 * Each task takes 1 unit of time, and identical tasks must be separated by at least n intervals.
 *
 * Return the minimum number of units of time that the CPU will take to finish all given tasks.
 *
 * APPROACH:
 * 1. Brute Force / Simulation: Count task frequencies and repeatedly schedule up to (n + 1) tasks per cycle.
 * 2. Better (Max Heap + Cooldown Queue): Count task frequencies and push positive counts into a Max Heap.
 * 3. In each time step, move ready tasks whose cooldown expires at or before current time back to the Max Heap.
 * 4. Pop the highest-frequency task to run for 1 unit of time; if remaining count > 0, push {count, readyTime} to cooldown.
 * 5. If the Max Heap is empty while cooldown is non-empty, jump time forward to the earliest ready time.
 * 6. Return total elapsed time once both structures are empty.
 *
 * Time: O(m * 26 log 26) = O(m) for brute-force cycle simulation, O(m log k) for Max Heap + cooldown queue (m = tasks.length, k <= 26)
 * Space: O(26) = O(1) for frequency array, Max Heap, and cooldown queue
 */

package heaps;

import java.util.*;

public class TaskScheduler {

    public static int leastIntervalBruteForce(char[] tasks, int n) {

        int[] freq = new int[26];

        for (int i = 0; i < tasks.length; i++) {
            freq[tasks[i] - 'A']++;
        }

        int remaining = tasks.length;
        int time = 0;

        while (remaining > 0) {

            List<Integer> activeTasks = new ArrayList<>();

            for (int i = 0; i < 26; i++) {
                if (freq[i] > 0) {
                    activeTasks.add(i);
                }
            }

            // Pick highest-frequency tasks first
            activeTasks.sort((a, b) -> Integer.compare(freq[b], freq[a]));

            int cycle = n + 1;
            int i = 0;

            while (activeTasks.size() > i && cycle > 0) {
                freq[activeTasks.get(i)]--;
                remaining--;
                cycle--;
                i++;
                time++;
            }

            if (cycle > 0 && remaining > 0) {
                time += cycle;
            }
        }

        return time;
    }

    public static int leastIntervalBetter(char[] tasks, int n) {

        int[] freq = new int[26];

        for (int i = 0; i < tasks.length; i++) {
            freq[tasks[i] - 'A']++;
        }

        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Comparator.reverseOrder());

        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) {
                maxHeap.add(freq[i]);
            }
        }

        // Stores {remainingCount, readyTime}
        Queue<int[]> cooldown = new LinkedList<>();
        int time = 0;

        while (!maxHeap.isEmpty() || !cooldown.isEmpty()) {

            while (!cooldown.isEmpty() && cooldown.peek()[1] <= time) {
                maxHeap.add(cooldown.poll()[0]);
            }

            if (!maxHeap.isEmpty()) {
                int count = maxHeap.poll() - 1;
                time++;

                if (count > 0) {
                    cooldown.add(new int[]{count, time + n});
                }
            } else if (!cooldown.isEmpty()) {
                time = cooldown.peek()[1];
            }
        }

        return time;
    }

    public static void main(String[] args) {

        char[] tasks = {'A', 'A', 'A', 'B', 'B', 'B'};
        int n = 2;

        System.out.println("==============================");
        System.out.println("        TASK SCHEDULER        ");
        System.out.println("==============================");

        System.out.println("Brute Force : " + leastIntervalBruteForce(tasks, n));
        System.out.println("Better Heap : " + leastIntervalBetter(tasks, n));

        System.out.println("==============================");
        System.out.println("Time Complexity : O(m log k)");
        System.out.println("Space Complexity: O(1)");
        System.out.println("==============================");
    }
}