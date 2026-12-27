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

        // Count occurrences of each uppercase task ('A'-'Z')
        int[] freq = new int[26];
        for (int i = 0; i < tasks.length; i++) {
            freq[tasks[i] - 'A']++;
        }

        int remaining = tasks.length;
        int time = 0;

        // Simulate one (n + 1)-slot frame per outer iteration until all tasks finish
        while (remaining > 0) {

            List<Integer> activeTasks = new ArrayList<>();

            // Collect all tasks that still have remaining executions
            for (int i = 0; i < 26; i++) {
                if (freq[i] > 0) {
                    activeTasks.add(i);
                }
            }

            // Sort descending by frequency so high-frequency tasks are scheduled first
            activeTasks.sort((a, b) -> Integer.compare(freq[b], freq[a]));

            // At most (n + 1) distinct tasks can run before a task repeats
            int cycle = n + 1;
            int i = 0;

            while (activeTasks.size() > i && cycle > 0) {
                freq[activeTasks.get(i)]--;
                remaining--;
                cycle--;
                i++;
                time++; // Each executed task takes 1 unit of time
            }

            // If slots remain in this frame and tasks are still left, add CPU idle intervals
            if (cycle > 0 && remaining > 0) {
                time += cycle;
            }
        }

        return time;
    }

    public static int leastIntervalBetter(char[] tasks, int n) {

        // Count total occurrences of each task
        int[] freq = new int[26];
        for (int i = 0; i < tasks.length; i++) {
            freq[tasks[i] - 'A']++;
        }

        // Max-heap always surfaces the task with the highest remaining count
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Comparator.reverseOrder());
        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) {
                maxHeap.add(freq[i]);
            }
        }

        // Queue stores {remainingCount, readyTime} for tasks currently in cooldown
        Queue<int[]> cooldown = new LinkedList<>();
        int time = 0;

        while (!maxHeap.isEmpty() || !cooldown.isEmpty()) {

            // Move tasks whose cooldown has expired back into the runnable max-heap
            while (!cooldown.isEmpty() && cooldown.peek()[1] <= time) {
                maxHeap.add(cooldown.poll()[0]);
            }

            if (!maxHeap.isEmpty()) {
                // Execute the highest-frequency available task for 1 unit of time
                int count = maxHeap.poll() - 1;
                time++;

                // Put it on cooldown until time + n if more instances remain
                if (count > 0) {
                    cooldown.add(new int[]{count, time + n});
                }
            } else if (!cooldown.isEmpty()) {
                // No runnable task right now; fast-forward time to the next ready task
                time = cooldown.peek()[1];
            }
        }

        return time;
    }

    public static int leastIntervalOptimal(char[] tasks, int n) {

        int[] freq = new int[26];
        int maxFreq = 0;

        // Track task frequencies and find the highest frequency overall
        for (char c : tasks) {
            int count = ++freq[c - 'A'];
            if (count > maxFreq) {
                maxFreq = count;
            }
        }

        // Count how many tasks tie for maxFreq (each appears once in the final frame)
        int countMaxFreq = 0;
        for (int f : freq) {
            if (f == maxFreq) {
                countMaxFreq++;
            }
        }

        // (maxFreq - 1) full frames of size (n + 1), plus the final tail of top-frequency tasks
        int formulaResult = (maxFreq - 1) * (n + 1) + countMaxFreq;

        // Total time is at least tasks.length when other tasks fill all idle gaps
        return Math.max(tasks.length, formulaResult);
    }

    public static void main(String[] args) {

        char[] tasks = {'A', 'A', 'A', 'B', 'B', 'B'};
        int n = 2;

        System.out.println("==========================================");
        System.out.println("              TASK SCHEDULER              ");
        System.out.println("==========================================");

        System.out.println("Brute Force : " + leastIntervalBruteForce(tasks, n) + " | Time: O(m * 26 log 26) = O(m)");
        System.out.println("Better Heap : " + leastIntervalBetter(tasks, n) + " | Time: O(m log k) (k <= 26)");
        System.out.println("Optimal Math: " + leastIntervalOptimal(tasks, n) + " | Time: O(m)");

        System.out.println("==========================================");
        System.out.println("Space Complexity (All): O(1)");
        System.out.println("==========================================");
    }
}