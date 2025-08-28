package Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Login {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int loginId;
	private String loginUsername;
	private String loginPassword;
	public int getLoginId() {
		return loginId;
	}
	public void setLoginId(int loginId) {
		this.loginId = loginId;
	}
	public String getLoginUsername() {
		return loginUsername;
	}
	public void setLoginUsername(String loginUsername) {
		this.loginUsername = loginUsername;
	}
	public String getLoginPassword() {
		return loginPassword;
	}
	public void setLoginPassword(String loginPassword) {
		this.loginPassword = loginPassword;
	}
	public Login(String loginUsername, String loginPassword) {
		super();
		this.loginUsername = loginUsername;
		this.loginPassword = loginPassword;
	}
	public Login(int loginId, String loginUsername, String loginPassword) {
		super();
		this.loginId = loginId;
		this.loginUsername = loginUsername;
		this.loginPassword = loginPassword;
	}
	public Login() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "Login [loginId=" + loginId + ", loginUsername=" + loginUsername + ", loginPassword=" + loginPassword
				+ "]";
	}
	

}
