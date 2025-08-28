package entity;

public class EmployeeEntity {
	private int Emp_id;
	private String Emp_name;
	private String Emp_role;
	public EmployeeEntity() {
		super();
		// TODO Auto-generated constructor stub
	}
	public EmployeeEntity(int emp_id, String emp_name, String emp_role, int emp_age) {
		super();
		Emp_id = emp_id;
		Emp_name = emp_name;
		Emp_role = emp_role;
		Emp_age = emp_age;
	}
	@Override
	public String toString() {
		return "EmployeeEntity [Emp_id=" + Emp_id + ", Emp_name=" + Emp_name + ", Emp_role=" + Emp_role + ", Emp_age="
				+ Emp_age + "]";
	}
	public int getEmp_id() {
		return Emp_id;
	}
	public void setEmp_id(int emp_id) {
		Emp_id = emp_id;
	}
	public String getEmp_name() {
		return Emp_name;
	}
	public void setEmp_name(String emp_name) {
		Emp_name = emp_name;
	}
	public String getEmp_role() {
		return Emp_role;
	}
	public void setEmp_role(String emp_role) {
		Emp_role = emp_role;
	}
	public int getEmp_age() {
		return Emp_age;
	}
	public void setEmp_age(int emp_age) {
		Emp_age = emp_age;
	}
	private int Emp_age;
}
