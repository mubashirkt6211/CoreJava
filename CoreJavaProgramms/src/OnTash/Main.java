package OnTash;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
	public static void main(String[] args) {
		List<Student> students = new ArrayList<>();
		students.add(new Student(3, "Zara", 75, "10C"));
		students.add(new Student(1, "Amit", 85, "10A"));
		students.add(new Student(2, "Bina", 65, "10B"));

		System.out.println("Before Sorting:");
		for (Student s : students) {
			System.out.println(s);
		}

		Collections.sort(students, new SortByName());
		Collections.sort(students,new SortByMark());
		Collections.sort(students,new SortByClass());

		System.out.println("After Sorting by Name:");
		for (Student s : students) {
			System.out.println(s);
		}
	}
}

