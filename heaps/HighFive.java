/*
 * HIGH FIVE
 *
 * LeetCode: 1086
 * Problem: High Five
 * Difficulty: Easy
 *
 * We are given an array of items where items[i] = [ID, Score].
 *
 * Return the average of the top 5 scores for each student.
 *
 * Each student is identified by a unique ID.
 *
 * APPROACH:
 * 1. Use PriorityQueue (Max Heap).
 * 2. Sort students by ID in descending order.
 * 3. For the same ID, sort scores in descending order.
 * 4. Insert all items into the heap.
 * 5. Extract the top 5 scores for each student.
 * 6. Calculate the average using integer division.
 * 7. Ignore the remaining scores for that student.
 * 8. Store the student ID and average in the result.
 *
 * Time: O(n log n)
 * Space: O(n)
 */

package heaps;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.PriorityQueue;

public class HighFive {

    public static ArrayList<ArrayList<Integer>> top5Average(
            ArrayList<ArrayList<Integer>> items) {

        // Create Max Heap based on ID and Score
        PriorityQueue<ArrayList<Integer>> heap = new PriorityQueue<>(
            (a, b) -> compare(a, b)
        );

        ArrayList<ArrayList<Integer>> average = new ArrayList<>();

        // Insert all items into the heap
        for (ArrayList<Integer> item : items) {
            heap.add(item);
        }

        // Process each student
        while (!heap.isEmpty()) {

            int id = heap.peek().get(0);
            int sum = 0;
            int count = 0;

            // Extract top 5 scores for the student
            for (int i = 0; i < 5 && !heap.isEmpty(); i++) {

                ArrayList<Integer> a = heap.peek();

                if (a.get(0) != id) {
                    break;
                }

                sum += heap.poll().get(1);
                count++;
            }

            // Calculate average and store result
            ArrayList<Integer> result = new ArrayList<>();

            result.add(id);
            result.add(sum / count);

            average.add(result);

            // Remove remaining scores of the same student
            while (!heap.isEmpty() && heap.peek().get(0) == id) {
                heap.poll();
            }
        }

        return average;
    }

    // Compare ID first, then score in descending order
    private static int compare(ArrayList<Integer> a, ArrayList<Integer> b) {

        if (a.get(0) == b.get(0)) {
            return Integer.compare(b.get(1), a.get(1));
        }

        return Integer.compare(b.get(0), a.get(0));
    }

    public static void main(String[] args) {

        ArrayList<ArrayList<Integer>> items = new ArrayList<>();

        items.add(new ArrayList<>(Arrays.asList(1, 91)));
        items.add(new ArrayList<>(Arrays.asList(1, 92)));
        items.add(new ArrayList<>(Arrays.asList(2, 93)));
        items.add(new ArrayList<>(Arrays.asList(2, 97)));
        items.add(new ArrayList<>(Arrays.asList(1, 60)));
        items.add(new ArrayList<>(Arrays.asList(2, 77)));
        items.add(new ArrayList<>(Arrays.asList(1, 65)));
        items.add(new ArrayList<>(Arrays.asList(1, 87)));
        items.add(new ArrayList<>(Arrays.asList(1, 100)));
        items.add(new ArrayList<>(Arrays.asList(2, 100)));
        items.add(new ArrayList<>(Arrays.asList(2, 76)));

        ArrayList<ArrayList<Integer>> result = top5Average(items);

        System.out.println("==============================");
        System.out.println("       HIGH FIVE");
        System.out.println("==============================");

        for (ArrayList<Integer> student : result) {
            System.out.println(student);
        }

        System.out.println("==============================");
        System.out.println("Time Complexity : O(n log n)");
        System.out.println("Space Complexity: O(n)");
        System.out.println("==============================");
    }
}