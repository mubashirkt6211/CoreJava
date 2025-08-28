package Set;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class Demo {
	public static void main(String[] args) {
		//set is interface not class and set has 3 subclass 1-HashSet,2-LinkedHashSet,3-TreeSet
		Set<String> names=new HashSet<>();// so use the  any one subclass to create the Set here used Hashset,we can other two also
		names.add("Adam");
		names.add("Ram");
		names.add("Rohit");
		names.add("Jojo");
		names.add("Adam");
		names.add(null);
		System.out.println(names);
		names.forEach(System.out::println);
		
	}

}

             //Common Implementations of Set:
//HashSet: Implements the Set interface, backed by a hash table. It allows the storage of elements in no particular order, and it does not allow duplicates.
//LinkedHashSet: Similar to HashSet but maintains the insertion order of elements.
//TreeSet: Implements a NavigableSet and stores elements in a sorted order (ascending by default).

           //Basic Operations on Set:
//Add: Adds an element to the Set (if it's not already present).
//Remove: Removes an element from the Set.
//Contains: Checks if an element is present in the Set.
//Size: Returns the number of elements in the Set.
//isEmpty: Checks if the Set is empty.


// Set does not have index
// do not preserve insertion order
// do not store duplicates
// do not store multiple null values
// support single null value


           //Undelined data sturcture is Hash Table