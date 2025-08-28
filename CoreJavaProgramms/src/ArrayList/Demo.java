package ArrayList;

//In Java, an ArrayList is a part of the java.util package and is a resizable array implementation of the List interface. 

import java.util.ArrayList;

public class Demo {

	public static void main(String[] args) {
		ArrayList a=new ArrayList();
		a.add(10);
		a.add(20);
		a.add(30);
		a.add(40);
		a.add(50);
		a.add(10);
//		a.add(null);
//		a.add(null);
		a.add("Hello");
		a.add("mubashir");
		int sum=0;
//		System.out.println(a.get(3));
//		System.out.println(a);
		// To find sum of these values
//		for(Object i:a){//here we canot use any data type so thats why were here use object (object supermost class)
//			int n=(Integer)i;//DownCasting
//			if(n%2==0) {
//				sum=sum+n;
//			}
//		}
//		System.out.println(sum);
		// To find the length of the arraylist
		for(Object i:a) {
			if(i instanceof String) {
			String str=(String)i;//DownCasting
			System.out.println(str.length());
		}
	}

}
}

// it can store duplicte values
// it preserve insertion order
// it support to store multiple null values
// it has index
// to insert values we use add()
// to retreive value we use get()
// it support to store hetrogenous type of objects 

//Undeline Datastructure is resizable array


             //Commen Methods used in arraylist

//1.add(E e): Adds an element to the end of the ArrayList.
//2.get(int index): Returns the element at the specified index.
//3.size(): Returns the number of elements in the ArrayList.
//3.remove(int index): Removes the element at the specified index.
//4.remove(Object o): Removes the first occurrence of the specified object from the ArrayList.
//5.contains(Object o): Returns true if the ArrayList contains the specified element.
//6.indexOf(Object o): Returns the index of the first occurrence of the specified element, or -1 if not found.
//7.clear(): Removes all elements from the ArrayList, making it empty.
//8.isEmpty(): Returns true if the ArrayList contains no elements, otherwise returns false.
//9.set(int index, E element): Replaces the element at the specified index with the new element.
//10.toArray(): Converts the ArrayList into an array.
//11.sort(Comparator<? super E> c): Sorts the elements of the ArrayList according to the specified comparator.