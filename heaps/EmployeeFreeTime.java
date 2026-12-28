package heaps;

import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.PriorityQueue;

public class EmployeeFreeTime {

	class Interval {
		int start;
		int end;
		
		Interval(int start, int end){
			this.start = start;
			this.end = end;
			}
	}
	
	public static List<Interval> bruteforce(List<List<Interval>> schedule){
		
		List<Interval> all = new ArrayList<>();
		
		for (List<Interval> interval : schedule) {
			all.addAll(interval);
		}
		
		if (all.isEmpty()) {
			return Collections.emptyList();
		}
		
		all.sort((a, b) -> a.start != b.start ? Integer.compare(a.start, b.start) : Integer.compare(a.end, b.end));
		
		List<Interval> result = new ArrayList<>();
		int maxEnd = all.get(0).end;
		
		for (int i = 0; i < all.size(); i++) {
			Interval iv = all.get(i);
			
			if (iv.start > maxEnd) {
				result.add(new Interval(maxEnd, iv.start));
			}
			if (iv.end > maxEnd){
				maxEnd = iv.end;
			}
		}
		
		return result;
	}
}
