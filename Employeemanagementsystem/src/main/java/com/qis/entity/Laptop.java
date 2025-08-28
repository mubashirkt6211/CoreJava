package com.qis.entity;

public class Laptop {
private int lapno;
private String lapname;
private String lapmodel;
public int getLapno() {
	return lapno;
}
public void setLapno(int lapno) {
	this.lapno = lapno;
}
public String getLapname() {
	return lapname;
}
public void setLapname(String lapname) {
	this.lapname = lapname;
}
public String getLapmodel() {
	return lapmodel;
}
public void setLapmodel(String lapmodel) {
	this.lapmodel = lapmodel;
}
@Override
public String toString() {
	return "Laptop [lapno=" + lapno + ", lapname=" + lapname + ", lapmodel=" + lapmodel + "]";
}
public Laptop(int lapno, String lapname, String lapmodel) {
	super();
	this.lapno = lapno;
	this.lapname = lapname;
	this.lapmodel = lapmodel;
}
public Laptop() {
	super();
	// TODO Auto-generated constructor stub
}

}
