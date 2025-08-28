package com.mgm.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.mgm.entity.Books;

public class booksdao {
public int insertbook(Books b) throws ClassNotFoundException, SQLException {
	Class.forName("com.mysql.cj.jdbc.Driver");
	Connection conn= DriverManager.getConnection("jdbc:mysql://localhost:3306/employee_details","root","root");
	PreparedStatement st=conn.prepareStatement("insert into books values (?,?,?,?,?)");
	st.setInt(1, b.getBookno());
	st.setString(2, b.getTitle());
	st.setString(3, b.getAuthor());
	st.setInt(4, b.getPrice());
	st.setInt(5, b.getStock());
	int insert = st.executeUpdate();
	return insert;
}
public List<Books> printallbooks(Books b) throws ClassNotFoundException, SQLException {
	List<Books> li=new ArrayList<Books>();
	Class.forName("com.mysql.cj.jdbc.Driver");
	Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/employee_details","root","root");
	PreparedStatement st=conn.prepareStatement("select * from books");
	ResultSet rs = st.executeQuery();
	while(rs.next()) {
		Books books=new Books();
		books.setBookno(rs.getInt(1));
		books.setTitle(rs.getString(2));
		books.setAuthor(rs.getString(3));
		books.setPrice(rs.getInt(4));
		books.setStock(rs.getInt(5));
		li.add(books);
	}
	return li;
}

public int delete(int booksno) throws SQLException, ClassNotFoundException {
	Class.forName("com.mysql.cj.jdbc.Driver");
	Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/employee_details","root","root");
	PreparedStatement st=conn.prepareStatement("delete from books where bookno=?");
	st.setInt(1, booksno);
	int delete = st.executeUpdate();
	return delete;
}

public int update (Books b) throws SQLException, ClassNotFoundException {
	Class.forName("com.mysql.cj.jdbc.Driver");
	Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/employee_details","root","root");
	PreparedStatement st=conn.prepareStatement("update books set title=?,author=?,price=?,stock=? where bookno=?");
	st.setString(1, b.getTitle());
	st.setString(2, b.getAuthor());
	st.setInt(3, b.getPrice());
	st.setInt(4, b.getStock());
	st.setInt(5, b.getBookno());
	int executeUpdate = st.executeUpdate();
	return executeUpdate;
}
}
