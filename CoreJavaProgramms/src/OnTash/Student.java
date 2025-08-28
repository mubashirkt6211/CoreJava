package OnTash;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

// Model class
class Student {
	int stdId;
	String stdName;
	int stdMark;
	String stdClass;

	public Student(int stdId, String stdName, int stdMark, String stdClass) {
		this.stdId = stdId;
		this.stdName = stdName;
		this.stdMark = stdMark;
		this.stdClass = stdClass;
	}

	// Getters and Setters
	public int getStdId() {
		return stdId;
	}
	public void setStdId(int stdId) {
		this.stdId = stdId;
	}
	public String getStdName() {
		return stdName;
	}
	public void setStdName(String stdName) {
		this.stdName = stdName;
	}
	public int getStdMark() {
		return stdMark;
	}
	public void setStdMark(int stdMark) {
		this.stdMark = stdMark;
	}
	public String getStdClass() {
		return stdClass;
	}
	public void setStdClass(String stdClass) {
		this.stdClass = stdClass;
	}

	@Override
	public String toString() {
		return "Student [stdId=" + stdId + ", stdName=" + stdName + ", stdMark=" + stdMark + ", stdClass=" + stdClass + "]";
	}
}

// Sort by Name
class SortByName implements Comparator<Student> {
	@Override
	public int compare(Student o1, Student o2) {
		return o1.getStdName().compareTo(o2.getStdName());
	}
}

// Sort by Mark
class SortByMark implements Comparator<Student> {
	@Override
	public int compare(Student o1, Student o2) {
		return o1.getStdMark() - o2.getStdMark(); // Ascending order
	}
}
class SortByClass implements Comparator<Student>{

	@Override
	public int compare(Student o1, Student o2) {
		// TODO Auto-generated method stub
		return o1.stdClass.compareTo(o2.stdClass);
	}
	
}

