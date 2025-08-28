package com.qis.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.qis.entity.Laptop;

public class LaptopDao {
public int insert(Laptop lap) throws SQLException, ClassNotFoundException {
	Class.forName("com.mysql.cj.jdbc.Driver");
	Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/employee_details","root","root");
	PreparedStatement st=conn.prepareStatement("insert into laptop values (?,?,?)");
	st.setInt(1, lap.getLapno());
	st.setString(2, lap.getLapname());
	st.setString(3, lap.getLapmodel());
	int executeUpdate = st.executeUpdate();
	return executeUpdate;
}

public List<Laptop> getalllaptop(Laptop lap) throws ClassNotFoundException, SQLException {
	List<Laptop> li=new ArrayList<Laptop>();
	Class.forName("com.mysql.cj.jdbc.Driver");
	Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/employee_details","root","root");
	PreparedStatement st=conn.prepareStatement("select * from laptop");
	ResultSet rs = st.executeQuery();
	while(rs.next()) {
		Laptop l=new Laptop();
		l.setLapno(rs.getInt(1));
		l.setLapname(rs.getString(2));
		l.setLapmodel(rs.getString(3));
		li.add(l);
	}
//	System.out.println(li);
	return li;
}
public int delete(int lapno) throws ClassNotFoundException, SQLException {
	Class.forName("com.mysql.cj.jdbc.Driver");
	Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/employee_details","root","root");
	PreparedStatement st=conn.prepareStatement("delete from laptop where lapno=?");
	st.setInt(1, lapno);
	int executeUpdate = st.executeUpdate();
	return executeUpdate;
}
public int update(Laptop l) throws ClassNotFoundException, SQLException {
	Class.forName("com.mysql.cj.jdbc.Driver");
	Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/employee_details","root","root");
	PreparedStatement st=conn.prepareStatement("update laptop set lapname=?,lapmodel=? where lapno=?");
	st.setString(1, l.getLapname());
	st.setString(2, l.getLapmodel());
	st.setInt(3, l.getLapno());
	int executeUpdate = st.executeUpdate();
	System.out.println(executeUpdate);
	return executeUpdate;
}
}
