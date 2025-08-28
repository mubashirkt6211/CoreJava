package Iterator;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class AnotherOne {
	    public static void main(String[] args) {
	        // Create a List
	        List<String> list = new ArrayList<>();
	        list.add("Apple");
	        list.add("Banana");
	        list.add("Cherry");
	        list.add("Date");

	        // Obtain an Iterator from the List
	        Iterator<String> iterator = list.iterator();
	        
	        // Iterate over the List using the Iterator
	        while (iterator.hasNext()) {
	            String fruit = iterator.next();  // Get the next element
	            System.out.println(fruit);
	        }
	        
	        // Example of using remove() method
	        iterator = list.iterator();  // Reset iterator
	        while (iterator.hasNext()) {
	            String fruit = iterator.next();
	            if (fruit.equals("Banana")) {
	                iterator.remove();  // Remove "Banana" during iteration
	            }
	        }
	        
	        // Print the list after removal
	        System.out.println("List after removal: " + list);
	    }
	}


