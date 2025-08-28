package CollectionsSorting;

import java.util.ArrayList;
import java.util.Collections;

public class SortingMethod {
public static void main(String[] args) {
	ArrayList<Integer>num=new ArrayList<Integer>();
	num.add(56);
	num.add(23);
	num.add(29);
	num.add(12);
	num.add(2);
	num.add(120);
	System.out.println("Before Sorting "+num);
	Collections.sort(num);//Natural Sorting ascending order
	System.out.println("After sorting"+num);
	
	
	ArrayList<String> fruits=new ArrayList<String>();
	fruits.add("pineapple");
	fruits.add("grape");
	fruits.add("orange");
	fruits.add("apple");
	fruits.add("kiwi");
	fruits.add("anar");
	
	System.out.println("Before Sorting "+fruits);
	Collections.sort(fruits);//Natural Sorting Alphabetic order
	System.out.println("After sorting"+fruits);
	
}
}
