package Comparator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main {
public static void main(String[] args) {
	List<Employee> li=new ArrayList<Employee>();
	li.add(new Employee(2093, "cavani", 35000, "d"));
	li.add(new Employee(1287, "zlaten", 45000, "t"));
	li.add(new Employee(3094, "speed", 25000, "h"));
	li.add(new Employee(2309, "ksi", 3000, "a"));
	li.add(new Employee(1254, "nani", 2000, "p"));
	
	System.out.println("Before");
	for(Employee k:li) {
		System.out.println(k);
	}
	
//	CompareBasedOnId cbi=new CompareBasedOnId();
//	System.out.println("After");
//	Collections.sort(li,cbi);
//	for(Employee k:li) {
//		System.out.println(k);	
//	}
		//after java 8 we can use Lamda experssion for sorting
		
	Comparator<Employee> emp=((o1, o2) -> o1.getEmpsal()-o2.getEmpsal());
	Comparator<Employee>emp1=((o1, o2) -> o1.getEmpname().compareTo(o2.getEmpname()));
	
	Collections.sort(li,emp);
	
	System.out.println("After");
	for(Employee k:li) {
		System.out.println(k);
	}
	
}
}
