package Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Patient {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int pId;
	private String pName;
	private int pAge;
	private String pSymptoms;
	private String pUrgency;
	public int getpId() {
		return pId;
	}
	public void setpId(int pId) {
		this.pId = pId;
	}
	public String getpName() {
		return pName;
	}
	public void setpName(String pName) {
		this.pName = pName;
	}
	public int getpAge() {
		return pAge;
	}
	public void setpAge(int pAge) {
		this.pAge = pAge;
	}
	public String getpSymptoms() {
		return pSymptoms;
	}
	public void setpSymptoms(String pSymptoms) {
		this.pSymptoms = pSymptoms;
	}
	public String getpUrgency() {
		return pUrgency;
	}
	public void setpUrgency(String pUrgency) {
		this.pUrgency = pUrgency;
	}
	public Patient(String pName, int pAge, String pSymptoms, String pUrgency) {
		super();
		this.pName = pName;
		this.pAge = pAge;
		this.pSymptoms = pSymptoms;
		this.pUrgency = pUrgency;
	}
	public Patient(int pId, String pName, int pAge, String pSymptoms, String pUrgency) {
		super();
		this.pId = pId;
		this.pName = pName;
		this.pAge = pAge;
		this.pSymptoms = pSymptoms;
		this.pUrgency = pUrgency;
	}
	public Patient() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "Patient [pId=" + pId + ", pName=" + pName + ", pAge=" + pAge + ", pSymptoms=" + pSymptoms
				+ ", pUrgency=" + pUrgency + "]";
	}
	
	

}
