package com.mgm.OneToOneHibernate.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Adhar {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int slNo;
	private long adharNo;
	@OneToOne
	private Student student;
	public int getSlNo() {
		return slNo;
	}
	public void setSlNo(int slNo) {
		this.slNo = slNo;
	}
	public long getAdharNo() {
		return adharNo;
	}
	public void setAdharNo(long adharNo) {
		this.adharNo = adharNo;
	}
	public Student getStudent() {
		return student;
	}
	public void setStudent(Student student) {
		this.student = student;
	}
	public Adhar(int slNo, long adharNo, Student student) {
		super();
		this.slNo = slNo;
		this.adharNo = adharNo;
		this.student = student;
	}
	@Override
	public String toString() {
		return "Adhar [slNo=" + slNo + ", adharNo=" + adharNo + ", student=" + student + "]";
	}
	public Adhar() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Adhar(long adharNo, Student student) {
		super();
		this.adharNo = adharNo;
		this.student = student;
	}
	

}
