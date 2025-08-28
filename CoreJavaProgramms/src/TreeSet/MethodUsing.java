package TreeSet;

import java.util.TreeSet;

public class MethodUsing {
	    public static void main(String[] args) {
	        // Create a TreeSet of integers
	        TreeSet<Integer> treeSet = new TreeSet<>();
	        
	        // Adding elements to the TreeSet
	        treeSet.add(10);
	        treeSet.add(20);
	        treeSet.add(5);
	        treeSet.add(15);
	        
	        // Display the TreeSet (it will be in sorted order)
	        System.out.println("TreeSet: " + treeSet);
	        
	        // Checking for an element
	        System.out.println("Contains 10? " + treeSet.contains(10)); // true
	        System.out.println("Contains 25? " + treeSet.contains(25)); // false
	        
	        // Remove an element
	        treeSet.remove(15);
	        System.out.println("After removing 15: " + treeSet);
	        
	        // Get the first and last elements
	        System.out.println("First element: " + treeSet.first());
	        System.out.println("Last element: " + treeSet.last());
	        
	        // Poll the first and last elements
	        System.out.println("Poll First: " + treeSet.pollFirst());
	        System.out.println("Poll Last: " + treeSet.pollLast());
	        
	        // TreeSet after polling
	        System.out.println("TreeSet after poll operations: " + treeSet);
	    }
	}


