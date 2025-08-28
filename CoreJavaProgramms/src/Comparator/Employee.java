package Comparator;

import java.util.Comparator;

public class Employee {
private int empid;
private String empname;
private int empsal;
private String empdept;
public int getEmpid() {
	return empid;
}
public void setEmpid(int empid) {
	this.empid = empid;
}
public String getEmpname() {
	return empname;
}
public void setEmpname(String empname) {
	this.empname = empname;
}
public int getEmpsal() {
	return empsal;
}
public void setEmpsal(int empsal) {
	this.empsal = empsal;
}
public String getEmpdept() {
	return empdept;
}
public void setEmpdept(String empdept) {
	this.empdept = empdept;
}
public Employee(int empid, String empname, int empsal, String empdept) {
	super();
	this.empid = empid;
	this.empname = empname;
	this.empsal = empsal;
	this.empdept = empdept;
}
@Override
public String toString() {
	return "Employee [empid=" + empid + ", empname=" + empname + ", empsal=" + empsal + ", empdept=" + empdept + "]";
}


}
