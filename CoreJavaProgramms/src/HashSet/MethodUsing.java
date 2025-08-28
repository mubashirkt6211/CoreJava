package HashSet;

import java.util.HashSet;

public class MethodUsing {

	    public static void main(String[] args) {
	        // Create a HashSet to store String elements
	        HashSet<String> set = new HashSet<>();

	        // Add elements to the HashSet
	        set.add("Apple");
	        set.add("Banana");
	        set.add("Orange");
	        set.add("Apple"); // Duplicate, will not be added

	        // Display the elements of the HashSet
	        System.out.println("HashSet: " + set);

	        // Check if an element exists
	        if (set.contains("Banana")) {
	            System.out.println("Banana is in the set.");
	        }

	        // Remove an element
	        set.remove("Orange");
	        System.out.println("After removing Orange: " + set);

	        // Size of the HashSet
	        System.out.println("Size of the HashSet: " + set.size());

	        // Check if the HashSet is empty
	        System.out.println("Is the HashSet empty? " + set.isEmpty());
	        
	        // Clear the HashSet
	        set.clear();
	        System.out.println("After clearing, HashSet: " + set);
	    }
	}


