package algorithm.searching;


public class SearchInRotatedSortedArray {

	public static int findmin(int[] nums, int target) {
		
		int left = 0;
		int right = nums.length - 1;
		
		if (nums[left] <= nums [right]) {
			//return binary search target
		}
		boolean done = true;
		int temp = 0;

		while (done) {
			
			int mid = left + (right - left)/2;
			
			
			if (left <= right) {
				
				if (nums[mid] == target) {
					return mid;
				}
				
				else if (nums[mid] < nums[right]) {
					if (temp == 0) {
						temp  = mid;
					}
					
					left = mid + 1;
				}
				
				else {
					if (temp == 0) {
						temp -= mid;
					}
					
					right = mid - 1;
				}
			}
			else {
				if (temp < 0) {
					left = -(temp + 1);
					right = nums.length - 1;
				}
				else {
					left = 0;
					right = temp - 1;
				}
			}

			
			
		}
		return -1;
	}
	
    public static void main(String[] args) {

        int[] array = {4, 5, 6, 7, 0, 1, 2};

        // Approach 1: Binary Search
        System.out.println(
            "Binary Search\n" +
            "Time: O(log n)\n" +
            "Space: O(1)\n" +
            "Minimum Element: " + findmin(array, 0)
        );
    }
}
