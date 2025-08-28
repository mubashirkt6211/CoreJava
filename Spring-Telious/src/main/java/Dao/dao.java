package Dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import entity.Deliveyboy;
import entity.Order;

public class dao {
	
	public static Connection getConnection() throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		return DriverManager.getConnection("jdbc:mysql://localhost:3306/telious","root","root");
	}

	    public List<Order> getorder() throws Exception {
	        Connection con = getConnection();
	        ResultSet rs = con.createStatement().executeQuery("SELECT * FROM order");
	        List<Order> list = new ArrayList<>();
	        while (rs.next()) {
	            list.add(new Order(rs.getInt("id"),rs.getString("name")));
	        }
	        con.close();
	        return list;
	    }

	    public List<Deliveyboy> getdeliveyboy() throws Exception {
	        Connection con = getConnection();
	        ResultSet rs = con.createStatement().executeQuery("SELECT * FROM deliveyboy");
	        List<Deliveyboy> list = new ArrayList<>();
	        while (rs.next()) {
	            list.add(new Deliveyboy(rs.getInt("id"), rs.getString("name")));
	        }
	        con.close();
	        return list;
	    }

//	    public void saveAssignment(int deptId, int projId, String desc, String date) throws Exception {
//	        Connection con = DB.getConnection();
//	        PreparedStatement ps = con.prepareStatement("INSERT INTO assignment (dept_id, proj_id, description, assign_date) VALUES (?, ?, ?, ?)");
//	        ps.setInt(1, deptId);
//	        ps.setInt(2, projId);
//	        ps.setString(3, desc);
//	        ps.setDate(4, java.sql.Date.valueOf(date));
//	        ps.executeUpdate();
//	        con.close();
//	    }
//
//	    public List<Assignment> getAssignments() throws Exception {
//	        Connection con = DB.getConnection();
//	        ResultSet rs = con.createStatement().executeQuery(
//	            "SELECT a.assign_id, d.dept_name, p.proj_name, a.description, a.assign_date " +
//	            "FROM assignment a " +
//	            "JOIN department d ON a.dept_id = d.dept_id " +
//	            "JOIN project p ON a.proj_id = p.proj_id");
//
//	        List<Assignment> list = new ArrayList<>();
//	        while (rs.next()) {
//	            Assignment a = new Assignment();
//	            a.setAssignId(rs.getInt("assign_id"));
//	            a.setDeptName(rs.getString("dept_name"));
//	            a.setProjName(rs.getString("proj_name"));
//	            a.setDescription(rs.getString("description"));
//	            a.setAssignDate(rs.getDate("assign_date").toString());
//	            list.add(a);
//	        }
//	        con.close();
//	        return list;
//	    }
	}

