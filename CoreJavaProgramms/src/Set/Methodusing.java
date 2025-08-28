package Set;

import java.util.HashSet;
import java.util.Set;

public class Methodusing {
	
	    public static void main(String[] args) {
	        // Create a HashSet
	        Set<String> set = new HashSet<>();

	        // Add elements
	        set.add("Apple");
	        set.add("Banana");
	        set.add("Orange");
	        set.add("Apple"); // Duplicate element, won't be added

	        // Display the set
	        System.out.println("Set: " + set);

	        // Check if an element is in the set
	        if (set.contains("Banana")) {
	            System.out.println("Banana is in the set.");
	        }

	        // Remove an element
	        set.remove("Orange");
	        System.out.println("Set after removal: " + set);

	        // Size of the set
	        System.out.println("Size of the set: " + set.size());

	        // Check if the set is empty
	        System.out.println("Is the set empty? " + set.isEmpty());
	    }
	}


