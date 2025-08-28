package com.mgm.ManytoMany.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;

@Entity
public class Courses {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int cuId;
	private String cuName;
	@ManyToMany(fetch = FetchType.EAGER,cascade = CascadeType.ALL)//btdefault lazy
	@JoinTable(
			name="Join_Relationb/wstudentandcourse",
			joinColumns = @JoinColumn(name="c_id"),
			inverseJoinColumns = @JoinColumn(name="s_id")
			)
	private List<Student_course> student;
	public int getCuId() {
		return cuId;
	}
	public void setCuId(int cuId) {
		this.cuId = cuId;
	}
	public String getCuName() {
		return cuName;
	}
	public void setCuName(String cuName) {
		this.cuName = cuName;
	}
	public List<Student_course> getStudent() {
		return student;
	}
	public void setStudent(List<Student_course> student) {
		this.student = student;
	}
	public Courses(String cuName, List<Student_course> student) {
		super();
		this.cuName = cuName;
		this.student = student;
	}
	public Courses(int cuId, String cuName, List<Student_course> student) {
		super();
		this.cuId = cuId;
		this.cuName = cuName;
		this.student = student;
	}
	public Courses() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "Courses [cuId=" + cuId + ", cuName=" + cuName + ", student=" + student + "]";
	}

}
