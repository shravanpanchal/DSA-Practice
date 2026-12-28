/******************************************************************************
 * EMPLOYEE FREE TIME
 *
 * LeetCode: 759
 * Problem: Employee Free Time
 * Difficulty: Hard
 *
 * Given a list schedule of employees, where each employee has a sorted list of non-overlapping busy intervals.
 *
 * Return the list of finite intervals representing common, positive-length free time for all employees, also in sorted order.
 *
 * APPROACH:
 * * 1. Brute Force (Flatten, Sort, Scan Gaps): Collect all intervals into a single list and sort by start time (then end time).
 * * 2. Track maxEnd across seen intervals; whenever iv.start > maxEnd, record free interval [maxEnd, iv.start] and update maxEnd.
 * * 3. Better (Min-Heap Sweep): Push all busy intervals into a min-heap ordered by start time.
 * * 4. Initialize end from the first popped interval; for each subsequent interval, record [end, curr.start] if curr.start > end and update end = Math.max(end, curr.end).
 *
 * Time: O(n log n) for brute force and heap sort/sweep (n = total number of intervals across all employees)
 * Space: O(n) for storing flattened intervals or heap elements (excluding output list)
 ******************************************************************************/

package heaps;

import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.PriorityQueue;

public class EmployeeFreeTime {

	static class Interval {
		int start;
		int end;

		Interval(int start, int end) {
			this.start = start;
			this.end = end;
		}
	}

	public static List<Interval> bruteforce(List<List<Interval>> schedule) {

		List<Interval> all = new ArrayList<>();

		// Flatten all employees' busy intervals into a single list
		for (List<Interval> interval : schedule) {
			all.addAll(interval);
		}

		if (all.isEmpty()) {
			return Collections.emptyList();
		}

		// Sort intervals by start time, breaking ties by end time
		all.sort((a, b) -> a.start != b.start ? Integer.compare(a.start, b.start) : Integer.compare(a.end, b.end));

		List<Interval> result = new ArrayList<>();
		int maxEnd = all.get(0).end;

		for (int i = 0; i < all.size(); i++) {
			Interval iv = all.get(i);

			// A gap exists when the next busy block starts after the furthest busy end so far
			if (iv.start > maxEnd) {
				result.add(new Interval(maxEnd, iv.start));
			}
			if (iv.end > maxEnd) {
				maxEnd = iv.end;
			}
		}

		return result;
	}

	public static List<Interval> better(List<List<Interval>> schedule) {

		// Min-heap orders intervals by earliest start time
		PriorityQueue<Interval> pq = new PriorityQueue<>((a, b) -> Integer.compare(a.start, b.start));

		for (List<Interval> iv : schedule) {
			pq.addAll(iv);
		}

		if (pq.isEmpty()) {
			return Collections.emptyList();
		}

		List<Interval> result = new ArrayList<>();
		int end = pq.peek().end;

		while (!pq.isEmpty()) {
			Interval curr = pq.poll();

			// Record free interval if there is a gap between current busy span and next start
			if (curr.start > end) {
				result.add(new Interval(end, curr.start));
			}

			// Extend busy span to cover overlapping or nested intervals
			end = Math.max(curr.end, end);
		}

		return result;
	}

	public static void main(String[] args) {

		List<List<Interval>> schedule = List.of(
				List.of(new Interval(1, 2), new Interval(5, 6)),
				List.of(new Interval(1, 3)),
				List.of(new Interval(4, 10))
		);

		System.out.println("==========================================");
		System.out.println("           EMPLOYEE FREE TIME             ");
		System.out.println("==========================================");

		System.out.println("Brute Force : " + format(bruteforce(schedule)) + " | Time: O(n log n)");
		System.out.println("Better Heap : " + format(better(schedule)) + " | Time: O(n log n)");

		System.out.println("==========================================");
		System.out.println("Space Complexity (Both): O(n)");
		System.out.println("==========================================");
	}

	private static String format(List<Interval> intervals) {
		List<String> formatted = new ArrayList<>();
		for (Interval iv : intervals) {
			formatted.add("[" + iv.start + ", " + iv.end + "]");
		}
		return formatted.toString();
	}
}