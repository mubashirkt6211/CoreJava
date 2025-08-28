package Vector;

import java.util.Vector;

public class usingmethods {
	    public static void main(String[] args) {
	        Vector<String> vector = new Vector<>();
	        vector.add("Java");
	        vector.add("Python");
	        vector.add("C++");

	        // Getting an element
	        System.out.println("Element at index 1: " + vector.get(1));

	        // Removing an element by object
	        vector.remove("Python");
	        System.out.println("After removal of 'Python': " + vector);

	        // Removing an element by index
	        vector.remove(0); // Removes 'Java'
	        System.out.println("After removing index 0: " + vector);

	        // Checking size of vector
	        System.out.println("Size of vector: " + vector.size());

	        // Checking if an element exists
	        System.out.println("Contains 'C++'? :" + vector.contains("C++"));

	        // Clear all elements
	        vector.clear();
	        System.out.println("After clearing: " + vector);
	    }
	}



  

