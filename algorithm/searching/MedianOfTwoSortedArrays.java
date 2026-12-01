package algorithm.searching;

public class MedianOfTwoSortedArrays {

	public static double findMedian(int[] arr1, int[] arr2) {

		if (arr1 == null) arr1 = new int[0];
		if (arr2 == null) arr1 = new int [0];
		
	    int m = arr1.length;
	    int n = arr2.length;
		
		if (m == 0 && n ==0 ) return -1;
		
		if (m > n) return findMedian(arr2, arr1);
		
		int low = 0;
		int high = m;
		int halfLength = (m + n + 1)/2;
		
		while (low <= high) {
			int partition1 = (low + high)/2;
			int partition2 = halfLength - partition1;
			
			int left1 = partition1 == 0 ? Integer.MIN_VALUE : arr1[partition1 - 1];
			int right1 = partition1 == m ? Integer.MAX_VALUE : arr1[partition1];
			
			int left2 = partition2 == 0 ? Integer.MIN_VALUE : arr2[partition2 - 1];
			int right2 = partition2 == n ? Integer.MAX_VALUE : arr2[partition2];
			
			if (left1 <= right2 && left1 <= right1) {
				
				
			}
		}
	}
}