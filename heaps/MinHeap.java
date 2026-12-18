package heaps;

public class MinHeap {

	private int[] heap;
	private int size;
	private int capacity;
	
	public MinHeap(int capacity) {
		this.capacity = capacity;
		this.size = 0;
		heap = new int[capacity];
	}
	
	private int parent(int i) {return (i - 1)/2;}
	private int leftChild(int i) {return (2 * i) + 1;}
	private int rightChild(int i) {return (2 * i) + 2;}
	private boolean isLeaf(int i) {return i >= size / 2 && i < size;}
	
	public void incert(int element) {
		if (size == capacity) {
			throw new IllegalStateException("Heap is Full");
		}
		
		heap[size] = element;
		int current = size;
		size++;
		while (heap[current] > heap[parent(current)]) {
			swap(current, parent(current));
			current = parent(current);
		}
	}
	
	public 
	
	private void swap(int i, int j) {
		int temp = heap[i];
		heap[i] = heap[j];
		heap[j] = temp;
	}
}
