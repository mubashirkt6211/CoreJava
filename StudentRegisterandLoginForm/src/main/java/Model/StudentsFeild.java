package Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class StudentsFeild {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int stdId;
	@Column(nullable = false,length = 50)
	private String stdName;
	@Column(nullable = false,length = 50)
	private String stdEmail;
	private int stdAge;
	@Column(nullable = false,length = 50)
	private String stdPlace;
	
	@OneToOne
	private Login login;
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
	public String getStdEmail() {
		return stdEmail;
	}
	public void setStdEmail(String stdEmail) {
		this.stdEmail = stdEmail;
	}
	public int getStdAge() {
		return stdAge;
	}
	public void setStdAge(int stdAge) {
		this.stdAge = stdAge;
	}
	public String getStdPlace() {
		return stdPlace;
	}
	public void setStdPlace(String stdPlace) {
		this.stdPlace = stdPlace;
	}
	public Login getLogin() {
		return login;
	}
	public void setLogin(Login login) {
		this.login = login;
	}
	public StudentsFeild(String stdName, String stdEmail, int stdAge, String stdPlace, Login login) {
		super();
		this.stdName = stdName;
		this.stdEmail = stdEmail;
		this.stdAge = stdAge;
		this.stdPlace = stdPlace;
		this.login = login;
	}
	public StudentsFeild(int stdId, String stdName, String stdEmail, int stdAge, String stdPlace, Login login) {
		super();
		this.stdId = stdId;
		this.stdName = stdName;
		this.stdEmail = stdEmail;
		this.stdAge = stdAge;
		this.stdPlace = stdPlace;
		this.login = login;
	}
	public StudentsFeild() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "StudentsFeild [stdId=" + stdId + ", stdName=" + stdName + ", stdEmail=" + stdEmail + ", stdAge="
				+ stdAge + ", stdPlace=" + stdPlace + ", login=" + login + "]";
	}
	
	

}
