package CollectionsSorting;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import thisKeyword.student;

public class Main {
public static void main(String[] args) {
	List<Student> li=new ArrayList<Student>();
	li.add( new Student("eze", 20, 67));
	li.add( new Student("hazard", 31, 78));
	li.add( new Student("messi", 37, 34));
	li.add( new Student("ronaldo", 39, 56));
	li.add( new Student("neymar", 32,80));
	
	System.out.println("Before");
	for(Student i:li) {
		System.out.println(i);
	}
		Collections.sort(li);
		System.out.println("After");
		for(Student i:li) {
			System.out.println(i);
	}
}
}
