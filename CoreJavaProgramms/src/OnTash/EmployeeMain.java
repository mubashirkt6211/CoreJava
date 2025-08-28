package OnTash;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class EmployeeMain {
	public static void main(String[] args) {
		List<Employee> emp=new ArrayList<Employee>();
		emp.add(new Employee(3, "ram"));
		emp.add(new Employee(5, "arsh"));
		emp.add(new Employee(2, "zaha"));
		emp.add(new Employee(4, "messi"));
		emp.add(new Employee(1, "bashi"));
		
		System.out.println("Before Sorting");
		for(Employee e:emp) {
			System.out.println(e);
		}
		
		Collections.sort(emp);
		
//		Collections.sort(emp, new Comparator<Employee>() {
//		    @Override
//		    public int compare(Employee a1, Employee a2) {
//		        return Integer.compare(a1.getEmpId(), a2.getEmpId()); // Sort by ID
//		    }
//		});

		System.out.println("After Sorting");1
		for(Employee e:emp) {
			System.out.println(e);
	}
		
//		Collections.sort(emp, (a1, a2) -> Integer.compare(a1.getEmpId(), a2.getEmpId()));
		
		Collections.sort(emp,new Comparator<Employee>() {

			@Override
			public int compare(Employee o1, Employee o2) {
				// TODO Auto-generated method stub
				return o1.getEmpId()-o2.getEmpId();
			}
		});

		System.out.println("Based on Id Sorting");
		for(Employee e:emp) {
			System.out.println(e);
		}
	}
}