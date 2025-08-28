package Comparable;

public class Student implements Comparable<Student>{
	private String Stdname;
	private int Stdage;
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
		return "Student [Stdname=" + Stdname + ", Stdage=" + Stdage + "]";
	}
	@Override
	public int compareTo(Student o) {
		// TODO Auto-generated method stub
		return this.Stdname.compareTo(o.Stdname);
	}
	
	
}

