package Comparable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public class Main {
	public static void main(String[] args) {
		ArrayList<Student> al=new ArrayList<Student>();
		al.add(new Student("ram", 20));
		al.add(new Student("arun", 30));
		al.add(new Student("manu", 24));
		al.add(new Student("eze", 27));
		
//		Iterator<Student> it=al.iterator();
//		while(it.hasNext()) {
//			System.out.println(it.next());
//		for(Student i:al) {
//			System.out.println(i);
		System.out.println("Before");
		for(Student i1:al) {
			System.out.println(i1);
	}
		
			Collections.sort(al);
			System.out.println("After");
			for(Student i1:al) {
				System.out.println(i1);
		}
	}
	}

//The Comparable interface is used to define a natural order for objects. 
//It requires implementing the compareTo() method, but this approach only allows one comparison method (natural order).