package Dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.Servlet;

import entity.EmployeeEntity;

public class EmployeeDao {
	public int insert(EmployeeEntity emp) throws ClassNotFoundException, SQLException{
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/employee_details","root","root");
		PreparedStatement statement = connection.prepareStatement("insert into employee_details values (?,?,?,?)");
		statement.setInt(1, emp.getEmp_id());
		statement.setString(2, emp.getEmp_name());
		statement.setString(3, emp.getEmp_role());
		statement.setInt(4, emp.getEmp_age());
		int executeUpdate = statement.executeUpdate();
		return executeUpdate;
	}
  public List<EmployeeEntity> printallemployee(EmployeeEntity emp) throws ClassNotFoundException, SQLException{
	  List<EmployeeEntity> list=new ArrayList<EmployeeEntity>();
	  Class.forName("com.mysql.cj.jdbc.Driver");
		Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/employee_details","root","root");
		PreparedStatement statement = connection.prepareStatement("select * from employee_details");
//		ResultSet executeQuery = statement.executeQuery();
		ResultSet executeQuery = statement.executeQuery();
		while(executeQuery.next()) {
			EmployeeEntity e=new EmployeeEntity();
			e.setEmp_id(executeQuery.getInt(1));
			e.setEmp_name(executeQuery.getString(2));
			e.setEmp_role(executeQuery.getString(3));
			e.setEmp_age(executeQuery.getInt(4));
//			
			list.add(e);
		}
		return list;
  }
  
  public int delete(int id) throws ClassNotFoundException, SQLException {
	  Class.forName("com.mysql.cj.jdbc.Driver");
		Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/employee_details","root","root");
		PreparedStatement statement = connection.prepareStatement("delete from employee_details where emp_id=?");
		statement.setInt(1, id);
		int executeUpdate = statement.executeUpdate();
		return executeUpdate;
  }
  
  public int update(EmployeeEntity emp) throws ClassNotFoundException, SQLException {
	  Class.forName("com.mysql.cj.jdbc.Driver");
		Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/employee_details","root","root");
		PreparedStatement statement = connection.prepareStatement("update employee_details set emp_name=?,emp_role=?,emp_age=? where emp_no=?");
		statement.setString(1, emp.getEmp_name());
		statement.setString(2, emp.getEmp_role());
		statement.setInt(3, emp.getEmp_age());
		statement.setInt(4, emp.getEmp_id());
		int executeUpdate = statement.executeUpdate();
		return executeUpdate;
  }
}
