package Model;

public class StudentEntity {
	private int Std_id;
	private String Std_name;
	private String Std_email;
	private int Std_age;
	public int getStd_id() {
		return Std_id;
	}
	public void setStd_id(int std_id) {
		Std_id = std_id;
	}
	public String getStd_name() {
		return Std_name;
	}
	public void setStd_name(String std_name) {
		Std_name = std_name;
	}
	public String getStd_email() {
		return Std_email;
	}
	public void setStd_email(String std_email) {
		Std_email = std_email;
	}
	public int getStd_age() {
		return Std_age;
	}
	public void setStd_age(int std_age) {
		Std_age = std_age;
	}
	public StudentEntity(String std_name, String std_email, int std_age) {
		super();
		Std_name = std_name;
		Std_email = std_email;
		Std_age = std_age;
	}
	@Override
	public String toString() {
		return "StudentEntity [Std_id=" + Std_id + ", Std_name=" + Std_name + ", Std_email=" + Std_email + ", Std_age="
				+ Std_age + "]";
	}
	public StudentEntity() {
		super();
		// TODO Auto-generated constructor stub
	}
	public StudentEntity(int std_id, String std_name, String std_email, int std_age) {
		super();
		Std_id = std_id;
		Std_name = std_name;
		Std_email = std_email;
		Std_age = std_age;
	}
	
}
