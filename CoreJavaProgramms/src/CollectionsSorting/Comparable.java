package CollectionsSorting;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

import thisKeyword.student;

class Student  implements Comparable<Student>{
	private String Stdname;
	private int Stdage;
	private int Stdmarks;
	public Student(String stdname, int stdage, int stdmarks) {
		super();
		Stdname = stdname;
		Stdage = stdage;
		Stdmarks = stdmarks;
	}
	public int getStdmarks() {
		return Stdmarks;
	}
	public void setStdmarks(int stdmarks) {
		Stdmarks = stdmarks;
	}
	public Student(String stdname, int stdage) {
		super();
		Stdname = stdname;
		Stdage = stdage;
	}
	public String getStdname() {
		return Stdname;
	}
	public void setStdname(String stdname) {
		Stdname = stdname;
	}
	public int getStdage() {
		return Stdage;
	}
	public void setStdage(int stdage) {
		Stdage = stdage;
	}
	@Override
	public String toString() {
		return "Student [Stdname=" + Stdname + ", Stdage=" + Stdage + ", Stdmarks=" + Stdmarks + "]";
	}
	@Override
	public int compareTo(Student o) {
		// TODO Auto-generated method stub
		return this.Stdmarks-o.Stdmarks;
	}
	
	
	
}




