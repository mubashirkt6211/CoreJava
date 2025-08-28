package ListIterator;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
public class Main {
	 public static void main(String[] args) {
	        List<String> list = new ArrayList<>();
	        list.add("A");
	        list.add("B");
	        list.add("C");
	        list.add("D");

	        // Obtain ListIterator
	        ListIterator<String> iterator = list.listIterator();

	        // Iterate forward through the list
	        System.out.println("Forward iteration:");
	        while (iterator.hasNext()) {
	            System.out.println(iterator.next());
	        }

	        // Iterate backward through the list
	        System.out.println("\nBackward iteration:");
	        while (iterator.hasPrevious()) {
	            System.out.println(iterator.previous());
	        }

	        // Modify elements using ListIterator
	        iterator = list.listIterator();
	        while (iterator.hasNext()) {
	            String current = iterator.next();
	            if ("B".equals(current)) {
	                iterator.set("Modified B");
	            }
	        }

	        System.out.println("\nModified list:");
	        for (String item : list) {
	            System.out.println(item);
	        }
	    }
}

//In Java, a List iterator is an interface that allows you to traverse, access, and modify elements in a List (like ArrayList or LinkedList). 
//The ListIterator extends the Iterator interface, providing additional functionality specific to List types.