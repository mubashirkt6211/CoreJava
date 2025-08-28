package Map;

//
//In Java, a Map is an interface in the java.util package that represents a collection of key-value pairs, where each key is associated with exactly one value. 
//The most commonly used classes that implement the Map interface are:

//HashMap
//TreeMap
//LinkedHashMap
//Hashtable (though less commonly used in modern Java)

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class Demo {

	public static void main(String[] args) {
		Map<String,Integer> marks=new HashMap<String, Integer>();
		marks.put("eze", 45);
		marks.put("hazard", 56);
		marks.put("leo", 68);
		marks.put("neymar", 49);
		marks.put("ronaldo", 89);
		
		System.out.println(marks);
	
		//we canot iterate map using for loop and enhaced for loop
		//in order to iterate map first print the keyset
		
//		System.out.println(marks.keySet());//it will print all the key
//		//then print the corresponding values
//		for(String keys:marks.keySet()) {
//			System.out.println(keys+" :"+marks.get(keys));
//		}
		
		//Another Method  -using iterator method
//		Set s=marks.keySet();
//		Iterator<String> it= s.iterator();
//		while(it.hasNext()) {
//			Object n=it.next();
//			System.out.println(n+" :"+marks.get(n));
//		}

	}

}
 

            //Commonly Used Methods in the Map Interface:
//put(K key, V value): Adds a key-value pair to the map.
//get(Object key): Retrieves the value associated with the given key.
//containsKey(Object key): Checks if the map contains the specified key.
//containsValue(Object value): Checks if the map contains the specified value.
//remove(Object key): Removes the key-value pair associated with the specified key.
//size(): Returns the number of key-value pairs in the map.
//keySet(): Returns a Set of all keys in the map.
//values(): Returns a Collection of all values in the map.
//entrySet(): Returns a Set of key-value pairs (Map.Entry).



//does not preserve insertion order
//does not have index becuase the values are key value pairs
//single null key  is possible but multiple null key not support
//single null value  is possible but multiple null value not support
//does not support duplicate value and key when we try the duplicate it will modify with the new entered key and value

//underlined data structure is hashmap
