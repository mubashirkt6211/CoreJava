package LinkedList;

import java.util.LinkedList;

public class Demo {

	public static void main(String[] args) {
		LinkedList<String> ll=new LinkedList<String>();
		ll.add("Hi");
		ll.add("Hello");
		ll.add("Hi");
		ll.add(null);
		ll.add(null);
//		System.out.println(ll);
		System.out.println(ll.get(3));

	}

}

               //Linked List in Java
//Java provides a built-in LinkedList class as part of the java.util package. 
//This class implements the List interface and supports all the operations you would expect from a list, such as adding, removing, and retrieving elements.

            ///Types of Linked Lists
//There are three main types of linked lists:

//Singly Linked List: Each node points to the next node in the list.
//Doubly Linked List: Each node points to both the next node and the previous node.
//Circular Linked List: The last node points back to the first node, creating a circular structure.


//it preserve insertion order
//it has index
//it store duplicate values
//it support multiple null values

// underlined data structure is Doubly linkedlist