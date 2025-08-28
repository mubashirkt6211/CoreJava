package com.mgm.entity;

public class Books {
private int bookno;
private String title;
private String author;
private int price;
private int stock;
public int getBookno() {
	return bookno;
}
public void setBookno(int bookno) {
	this.bookno = bookno;
}
public String getTitle() {
	return title;
}
public void setTitle(String title) {
	this.title = title;
}
public String getAuthor() {
	return author;
}
public void setAuthor(String author) {
	this.author = author;
}
public int getPrice() {
	return price;
}
public void setPrice(int price) {
	this.price = price;
}
public int getStock() {
	return stock;
}
public Books(int bookno, String title, String author, int price, int stock) {
	super();
	this.bookno = bookno;
	this.title = title;
	this.author = author;
	this.price = price;
	this.stock = stock;
}
public Books() {
	// TODO Auto-generated constructor stub
}
@Override
public String toString() {
	return "Books [bookno=" + bookno + ", title=" + title + ", author=" + author + ", price=" + price + ", stock="
			+ stock + "]";
}
public void setStock(int stock) {
	this.stock = stock;
}
}
