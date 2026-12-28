/******************************************************************************
 * FIND MEDIAN FROM DATA STREAM
 *
 * LeetCode: 295
 * Problem: Find Median from Data Stream
 * Difficulty: Hard
 *
 * Design a data structure that supports adding integers from a data stream and finding the median of all elements added so far.
 *
 * The median is the middle value in an ordered integer list:
 * * If the size of the list is odd, the median is the middle element.
 * * If the size of the list is even, the median is the average of the two middle elements.
 *
 * APPROACH:
 * * 1. Brute Force (Unsorted ArrayList): Append each incoming number to an ArrayList and sort on findMedian().
 * * 2. Optimal (Two Heaps): Maintain maxHeap for the lower half and minHeap for the upper half, keeping maxHeap.size() equal to minHeap.size() or 1 element larger.
 * * 3. Route each new number through maxHeap into minHeap, then move minHeap.poll() back to maxHeap if minHeap grows larger.
 *
 * Time: Brute O(1) addNum / O(n log n) findMedian; Two Heaps O(log n) addNum / O(1) findMedian
 * Space: O(n) for both approaches (n = number of elements added so far)
 ******************************************************************************/

package heaps;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.PriorityQueue;

public class FindMedianInDataStream {

	static class MedianFinderBrute {

		ArrayList<Integer> nums;

		MedianFinderBrute() {
			// Store incoming stream elements in insertion order without sorting on insert
			nums = new ArrayList<>();
		}

		public void addNum(int num) {
			// Append new number at the end of the list
			nums.add(num);
		}

		public double findMedian() {
			// Guard against empty stream before accessing list elements
			if (nums.isEmpty()) {
				return 0.0;
			}

			// Copy into a temporary list and sort so the original stream order stays intact
			ArrayList<Integer> sorted = new ArrayList<>(nums);
			Collections.sort(sorted);

			int n = sorted.size();
			int mid = n / 2;

			// Odd length: middle element sits directly at index n / 2
			if (n % 2 != 0) {
				return sorted.get(mid);
			}

			// Even length: average the two middle elements using 2.0 for floating-point division
			return (sorted.get(mid - 1) + sorted.get(mid)) / 2.0;
		}
	}

	static class MedianFinder {

		PriorityQueue<Integer> minHeap;
		PriorityQueue<Integer> maxHeap;

		MedianFinder() {
			// Min-heap stores the upper half of elements with smallest element on top
			minHeap = new PriorityQueue<>();
			// Max-heap stores the lower half of elements with largest element on top
			maxHeap = new PriorityQueue<>(Comparator.reverseOrder());
		}

		public void addNum(int num) {
			// Push to maxHeap first, then move its largest element to minHeap to preserve order
			maxHeap.offer(num);
			minHeap.offer(maxHeap.poll());

			// Rebalance so maxHeap never has fewer elements than minHeap (diff at most 1)
			if (maxHeap.size() < minHeap.size()) {
				maxHeap.offer(minHeap.poll());
			}
		}

		public double findMedian() {
			// Guard against empty heaps before peeking
			if (maxHeap.isEmpty()) {
				return 0.0;
			}

			// Even total count: average the two middle boundaries using overflow-safe midpoint math
			if ((maxHeap.size() + minHeap.size()) % 2 == 0) {
				return maxHeap.peek() + (minHeap.peek() - maxHeap.peek()) / 2.0;
			}

			// Odd total count: extra element is always kept in maxHeap
			return maxHeap.peek();
		}
	}

	public static void main(String[] args) {

		// Initialize both implementations to compare outputs on the same stream
		MedianFinderBrute brute = new MedianFinderBrute();
		MedianFinder optimal = new MedianFinder();

		// Feed first two elements: ordered stream is [1, 2] -> median 1.5
		brute.addNum(1);
		brute.addNum(2);
		optimal.addNum(1);
		optimal.addNum(2);
		double afterTwoBrute = brute.findMedian();
		double afterTwoOptimal = optimal.findMedian();

		// Feed third element: ordered stream is [1, 2, 3] -> median 2.0
		brute.addNum(3);
		optimal.addNum(3);
		double afterThreeBrute = brute.findMedian();
		double afterThreeOptimal = optimal.findMedian();

		// Print formatted summary table to console
		System.out.println("==========================================");
		System.out.println("       FIND MEDIAN FROM DATA STREAM       ");
		System.out.println("==========================================");

		System.out.println("Brute [1, 2]      : " + afterTwoBrute + " | findMedian: O(n log n)");
		System.out.println("Brute [1, 2, 3]   : " + afterThreeBrute + " | findMedian: O(n log n)");
		System.out.println("Optimal [1, 2]    : " + afterTwoOptimal + " | add: O(log n), find: O(1)");
		System.out.println("Optimal [1, 2, 3] : " + afterThreeOptimal + " | add: O(log n), find: O(1)");

		System.out.println("==========================================");
		System.out.println("Space Complexity (Both): O(n)");
		System.out.println("==========================================");
	}
}