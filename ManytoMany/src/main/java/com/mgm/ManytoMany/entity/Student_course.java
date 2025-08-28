package com.mgm.ManytoMany.entity;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

@Entity
public class Student_course {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int stdId;
	private String stdName;
	@ManyToMany(mappedBy = "student")
	 private List<Courses> course;
	@Override
	public String toString() {
		return "Student [stdId=" + stdId + ", stdName=" + stdName + "]";
	}
	public Student_course() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Student_course(int stdId, String stdName, List<Courses> course) {
		super();
		this.stdId = stdId;
		this.stdName = stdName;
		this.course = course;
	}
	public Student_course(String stdName, List<Courses> course) {
		super();
		this.stdName = stdName;
		this.course = course;
	}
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
	public List<Courses> getCourse() {
		return course;
	}
	public void setCourse(List<Courses> course) {
		this.course = course;
	}
}
