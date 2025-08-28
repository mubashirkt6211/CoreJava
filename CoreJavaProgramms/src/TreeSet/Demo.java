package TreeSet;

//In Java, a TreeSet is a class that implements the Set interface and is part of the Java Collections Framework.
//It is a Sorted Set, which means that the elements are stored in a sorted (ascending) order by default.
//The elements in a TreeSet are ordered using their natural ordering (i.e., using the compareTo() method), or by a custom comparator provided at the time of creation.

import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class Demo {
public static void main(String[] args) {
	Set<String> name=new TreeSet<String>();
	name.add("Ram");
	name.add("Yash");
	name.add("Basil");
	name.add("Arun");
	name.add("Manu");
	
	System.out.println(name);
}
}



           //Key Methods:
//add(E e): Adds the element to the set, ensuring that the set remains sorted.
//remove(Object o): Removes the specified element from the set.
//first(): Returns the first (lowest) element in the set.
//last(): Returns the last (highest) element in the set.
//ceiling(E e): Returns the least element greater than or equal to the given element, or null if no such element exists.
//floor(E e): Returns the greatest element less than or equal to the given element, or null if no such element exists.
//size(): Returns the number of elements in the set.
//isEmpty(): Returns true if the set is empty.






// It does not have index
// it does not preserve insertion order but The elements are automatically sorted (ascending order in this case).
// it does not support duplicate values
// it do not support multiple null value not even single null value
// if you try to add null value the jvm throw a nullpointer Exception