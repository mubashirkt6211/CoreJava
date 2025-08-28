package Vector;

import java.util.Arrays;
import java.util.List;
import java.util.Vector;

// In Java, a Vector is a part of the java.util package and is similar to an ArrayList. 
//It is a dynamic array that can grow or shrink in size as elements are added or removed. 
//However, unlike an ArrayList, a Vector is synchronized, 
//meaning it is thread-safe and can be used in multithreaded environments without the need for external synchronization.

public class Demo {

	public static void main(String[] args) {
//		Vector v=new Vector();
//		v.add(10);
//		v.add(20);
//		v.add(10);
//		v.add(null);
//		v.add("Hello");
//		v.add(null);
//		System.out.println(v);
//		System.out.println(v.get(3));
		
		  // Creating a Vector using the default constructor
        Vector<Integer> vector1 = new Vector<>();
        vector1.add(10);
        vector1.add(20);
        vector1.add(30);
        
        System.out.println("Vector 1: " + vector1);

        // Creating a Vector with initial capacity
        Vector<String> vector2 = new Vector<>(5);
        vector2.add("Apple");
        vector2.add("Banana");
        vector2.add("Cherry");
        
        System.out.println("Vector 2: " + vector2);

        // Creating a Vector with initial capacity and capacity increment
        Vector<Double> vector3 = new Vector<>(3, 2); // Initial capacity 3, grows by 2
        vector3.add(1.1);
        vector3.add(2.2);
        vector3.add(3.3);
        vector3.add(4.4);
        
        System.out.println("Vector 3: " + vector3);

        // Creating a Vector from a collection
        List<String> list = Arrays.asList("Dog", "Cat", "Rabbit");
        Vector<String> vector4 = new Vector<>(list);
        System.out.println("Vector 4: " + vector4);
        
        System.out.println(vector1.capacity());//capacity() that returns the current capacity of the vector


	}

}


// Vector preserve insertion order
// vector has index
// it support duplicte values
// it support multiple null values

//Undeline Datastructure is also resizable array


              ///Common Methods of Vector:
//add(E e): Appends an element to the end of the vector.
//get(int index): Returns the element at the specified index.
//remove(Object o): Removes the first occurrence of the specified element from the vector.
//remove(int index): Removes the element at the specified index.
//size(): Returns the number of elements in the vector.
//contains(Object o): Checks if the vector contains the specified element.
//clear(): Removes all elements from the vector.
//trimToSize(): Trims the capacity of the vector to the current size, releasing any unused space
