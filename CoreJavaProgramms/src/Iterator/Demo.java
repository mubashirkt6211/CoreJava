package Iterator;

import java.util.ArrayList;
import java.util.Iterator;

//iterator used to iterate a collection
// to iterate a collection we can use enhanced for loop and iterator
//iterator mainly used in arraylist,hashset
public class Demo {
public static void main(String[] args) {
	ArrayList<String> foods=new ArrayList<String>();
	foods.add("pizza");
	foods.add("burger");
	foods.add("noodels");
	foods.add("ice cream");
	Iterator<String> it=foods.iterator();
	while(it.hasNext()) {
		System.out.println(it.next());
	}
}
}


//You use hasNext() to check if there are more elements to iterate over. next() is used to get the current element and move the iterator forward.


                   //Key Methods of Iterator:
   //hasNext(): Returns true if the iteration has more elements.
//next(): Returns the next element in the iteration.
//remove(): Removes the last element returned by the iterator. This method can only be called once per call to next().