
/*
 * Stack:
 * A Stack is a linear data structure that follows the LIFO
 * (Last In, First Out) principle. This means the element
 * inserted last will be removed first.
 *
 * Main Operations:
 * 1. Push  - Adds an element to the top of the stack.
 * 2. Pop   - Removes and returns the top element.
 * 3. Peek  - Returns the top element without removing it.
 *
 * Stack can be implemented using ArrayList, LinkedList,
 * or arrays.
 */


package stack;

import java.util.ArrayList;


public class Stack {

	private ArrayList<Integer> items;
	
	public Stack() {
		items = new ArrayList<>();
		
	}
	// Add items to Stack
	public void push(int item) {
		items.add(item);
	}
	
	// Remove top Element form Stack
	public Integer pop() {
		if(!items.isEmpty()) return items.remove(items.size() - 1);
		return null;
	}
	
	// Check top Element form Stack
	public Integer peek() {
		if (!items.isEmpty()) return items.get(items.size() - 1);
		return null;
	}

	public static void main(String[] args) {
		// Create stack
		Stack st = new Stack();
		
		// Add to stack
		st.push(10);
		st.push(20);
		st.push(30);
		
		// Remove form stack
		Integer A = st.pop();
		// Check top element
		Integer B = st.peek();
		
		System.out.println("Stack Pop : " + A + "\nStack Peek : " + B);
	}
}
