package Queue;

import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

public class Demo {

	public static void main(String[] args) {
		Queue<String> names=new PriorityQueue<String>();
		names.add("jackson");
		names.add("walter");
		names.add("dominic");
		names.add("tom");
		names.add("jackson");
		System.out.println(names);

	}

}

//Java provides a built-in PriorityQueue class as part of the java.util package that implements a priority queue.
//The PriorityQueue class uses a heap internally (typically a binary heap) to ensure that elements with the highest priority are always at the head of the queue.



                  //Key Features of a Priority Queue in Java:
//Ordering: The priority queue ensures that elements are ordered according to their natural order (for comparable elements) or according to a specified comparator.
//Heap Structure: Internally, a priority queue in Java is implemented using a heap, which is an efficient data structure for maintaining order based on priority.
//Unbounded Size: A PriorityQueue can grow as needed to accommodate additional elements.
//No Null Elements: PriorityQueue does not allow null elements.


                 //2. Important Methods in PriorityQueue
//add(E e): Inserts the specified element into the priority queue.
//offer(E e): Inserts the specified element into the priority queue (same as add() but returns false if the element cannot be added).
//peek(): Retrieves, but does not remove, the head of the queue, or returns null if the queue is empty.
//poll(): Retrieves and removes the head of the queue, or returns null if the queue is empty.
//size(): Returns the number of elements in the priority queue.
//clear(): Removes all elements from the queue.

// it does not preserve insertion order
// it does not have index
//does not support null values whenever try add add null value it throw nullpointerexception
//it support duplicate element
