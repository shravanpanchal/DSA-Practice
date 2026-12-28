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
 * - If the size of the list is odd, the median is the middle element.
 * - If the size of the list is even, the median is the average of the two middle elements.
 *
 * APPROACH:
 * * 1. Brute Force (Unsorted ArrayList): Append each incoming number to an ArrayList.
 * * 2. On findMedian(), sort the list and return the middle element (odd size) or average of the two middle elements (even size) using 0-based indices.
 * * 3. Note on your draft: nums.add(num) does not keep elements sorted, and indices like (size / 2) + 1 are off-by-one (and can throw IndexOutOfBoundsException), plus median values can be fractional (double).
 *
 * Time: O(1) for addNum, O(n log n) for findMedian (n = number of elements added so far)
 * Space: O(n) to store all elements in the stream
 ******************************************************************************/

package heaps;

import java.util.ArrayList;
import java.util.Collections;

public class FindMedianInDataStream {

	static class MedianFinderBrute {

		ArrayList<Integer> nums;

		MedianFinderBrute() {
			nums = new ArrayList<>();
		}

		public void addNum(int num) {
			// Append incoming element to the stream list
			nums.add(num);
		}

		public double findMedian() {
			if (nums.isEmpty()) {
				return 0.0;
			}

			// Sort a copy (or the list) so middle elements match ordered stream order
			ArrayList<Integer> sorted = new ArrayList<>(nums);
			Collections.sort(sorted);

			int n = sorted.size();
			int mid = n / 2;

			// Odd count: single middle element at index n / 2
			if (n % 2 != 0) {
				return sorted.get(mid);
			}

			// Even count: average of two middle elements at (n / 2) - 1 and n / 2
			return (sorted.get(mid - 1) + sorted.get(mid)) / 2.0;
		}
	}

	public static void main(String[] args) {

		MedianFinderBrute finder = new MedianFinderBrute();
		finder.addNum(1);
		finder.addNum(2);
		double afterTwo = finder.findMedian();

		finder.addNum(3);
		double afterThree = finder.findMedian();

		System.out.println("==========================================");
		System.out.println("       FIND MEDIAN FROM DATA STREAM       ");
		System.out.println("==========================================");

		System.out.println("After [1, 2]    : " + afterTwo + " | findMedian: O(n log n)");
		System.out.println("After [1, 2, 3] : " + afterThree + " | findMedian: O(n log n)");

		System.out.println("==========================================");
		System.out.println("Space Complexity: O(n)");
		System.out.println("==========================================");
	}
}