package HashSet;

import java.util.HashSet;

public class Demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashSet<String> cars=new HashSet<String>();
		cars.add("bmw");
		cars.add("Benz");
		cars.add("audi");
		cars.add("bmw");
		cars.add("null");
		System.out.println(cars);
	

	}

}

          //Common Operations:
//add(E e): Adds the specified element to the set. If the element already exists, it won't be added.
//remove(Object o): Removes the specified element from the set.
//contains(Object o): Returns true if the set contains the specified element.
//size(): Returns the number of elements in the set.
//isEmpty(): Returns true if the set is empty.
//clear(): Removes all elements from the set.


//Set does not have index
//do not preserve insertion order
//do not store duplicates
//do not store multiple null values
//support single null value

   //Undelined data sturcture is Hash Table