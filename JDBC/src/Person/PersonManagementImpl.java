package Person;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class PersonManagementImpl implements PersonManagement{

	@Override
	public void insertion() throws SQLException {
		Driver driver=new com.mysql.cj.jdbc.Driver();
		DriverManager.registerDriver(driver);
		Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/employee_details","root","root");
		
		System.out.println("==============================================");
		System.out.println("Person Insertion");
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the ID of the person :");
		int id=sc.nextInt();
		System.out.println("Enter the Name :");
		String name=sc.next();
		System.out.println("Enter the Salary :");
		int salary=sc.nextInt();
		
		PreparedStatement pst=conn.prepareStatement("insert into user (userid,username,usalary) values (?,?,?)");
		pst.setInt(1, id);
		pst.setString(2, name);
		pst.setInt(3, salary);
		
		int result=pst.executeUpdate();
		if(result>0) {
			System.out.println("Employee with ID " + id + " was successfully inserted");
		}else {
			System.out.println("Employee with ID " + id + " was insertion  failed");
		}
		conn.close();
	}

	@Override
	public void printbasedonid() throws SQLException {
		Driver driver=new com.mysql.cj.jdbc.Driver();
		DriverManager.registerDriver(driver);
		Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/employee_details","root","root");
		
		System.out.println("Print A User");
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the user ID :");
		int id=sc.nextInt();
		
		 String query="select * from user where userid=?";
		 PreparedStatement preparedStatement = conn.prepareStatement(query);
		 preparedStatement.setInt(1, id);
		 ResultSet resultSet = preparedStatement.executeQuery();
		 
		 System.out.println("ID"+"\t"+"Name"+"\t"+"Salary");
		while(resultSet.next()) {
			 System.out.println(resultSet.getInt("userid")+"  "+resultSet.getString("username")+"  "+resultSet.getInt("usalary"));
		}
		conn.close();
	}

	@Override
	public void printall() throws SQLException {
		System.out.println("The Whole User Data :-");
		Driver driver=new com.mysql.cj.jdbc.Driver();
		DriverManager.registerDriver(driver);
		Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/employee_details","root","root");
		Statement st=conn.createStatement();
		String query="select * from user";
		ResultSet rs=st.executeQuery(query);
		
		 System.out.println("ID"+"\t"+"Name"+"\t"+"Salary");
			while(rs.next()) {
				 System.out.println(rs.getInt("userid")+"   "+rs.getString("username")+"    "+rs.getInt("usalary"));
			}	
			conn.close();
	}

	@Override
	public void delete() throws SQLException {
		Driver driver=new com.mysql.cj.jdbc.Driver();
		DriverManager.registerDriver(driver);
		Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/employee_details","root","root");
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the user ID to Remove :");
		int uid=sc.nextInt();
		 String query="delete from user where userid=?";
		 PreparedStatement ps = conn.prepareStatement(query);
		 ps.setInt(1, uid);

         int result = ps.executeUpdate();

         if (result > 0) {
             System.out.println("Employee with ID " + uid + " was successfully deleted");
         } else {
             System.out.println("Employee with ID " + uid + " not found");
         }
		 
		 conn.close();
		
	}

	@Override
	public void update() throws SQLException {
		while(true) {
		System.out.println("1.Update User Using ID ");
		System.out.println("2.Update User using Name");
		System.out.println("3.Update User using Salary");
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the choice");
		int choice=sc.nextInt();
		switch (choice) {
		case 1: {
			Driver driver=new com.mysql.cj.jdbc.Driver();
			DriverManager.registerDriver(driver);
			Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/employee_details","root","root");
			
			Scanner scanner=new Scanner(System.in);
			
			System.out.println("Enter the User ID To Upadte");
			int id=sc.nextInt();
			
			
			System.out.println("Enter the New  Name :");
			String newname=sc.next();
			System.out.println("Enter the New salary :");
			int newsalary=sc.nextInt();
			
			String query="update user set username = ?, usalary = ? where userid = ?";
			
			PreparedStatement ps = conn.prepareStatement(query);
			
			 ps.setString(1, newname);
	            ps.setInt(2, newsalary);
	            ps.setInt(3, id);
	            
	            int result = ps.executeUpdate();

	            // Check if the update was successful
	            if (result > 0) {
	                System.out.println("Employee with ID " + id + " was successfully updated");
	            } else {
	                System.out.println("Employee with ID " + id + " not found");
	            }
	            conn.close();
			
		}
		break;
		case 2:{
			Driver driver=new com.mysql.cj.jdbc.Driver();
			DriverManager.registerDriver(driver);
			Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/employee_details","root","root");
			
			Scanner scanner=new Scanner(System.in);
			System.out.println("Enter the Name to be Updated");
			String name=sc.next();
			
			System.out.println("Enter the New  ID :");
			int newid=sc.nextInt();
			System.out.println("Enter the New salary :");
			int newsalary=sc.nextInt();
			
			String query="update user set userid = ?, usalary = ? where username = ?";
			
			PreparedStatement ps = conn.prepareStatement(query);
			
			 ps.setInt(1, newid);
	            ps.setInt(2, newsalary);
	            ps.setString(3, name);
	            
	            int result = ps.executeUpdate();

	            // Check if the update was successful
	            if (result > 0) {
	                System.out.println("Employee with Name " + name + " was successfully updated");
	            } else {
	                System.out.println("Employee with Name " + name + " not found");
	            }
	            conn.close();
		}
		break;
		case 3:{
			Driver driver=new com.mysql.cj.jdbc.Driver();
			DriverManager.registerDriver(driver);
			Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/employee_details","root","root");
			
			Scanner scanner=new Scanner(System.in);
			System.out.println("Enter the Salary to be Updated");
			int salary=sc.nextInt();
			
			System.out.println("Enter the New  ID :");
			int newid=sc.nextInt();
			System.out.println("Enter the New Name :");
			String newname=sc.next();
			
			String query="update user set userid = ?, username = ? where usalary = ?";
			
			PreparedStatement ps = conn.prepareStatement(query);
			
			 ps.setInt(1, newid);
	            ps.setString(2, newname);
	            ps.setInt(3, salary);
	            
	            int result = ps.executeUpdate();

	            // Check if the update was successful
	            if (result > 0) {
	                System.out.println("Employee with Salary " + salary + " was successfully updated");
	            } else {
	                System.out.println("Employee with Salary " + salary + " not found");
	            }
	            conn.close();
		}
		break;
		}
		}
	}

	@Override
	public void maxsal() throws SQLException {
		Driver driver=new com.mysql.cj.jdbc.Driver();
		DriverManager.registerDriver(driver);
		Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/employee_details","root","root");
		Statement st=conn.createStatement();
		String query="select max(usalary) from user";
		ResultSet res=st.executeQuery(query);

		while(res.next()) {
			 System.out.println(res.getInt(1));
		}
		
	}

	@Override
	public void minsal() throws SQLException {
		Driver driver=new com.mysql.cj.jdbc.Driver();
		DriverManager.registerDriver(driver);
		Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/employee_details","root","root");
		Statement st=conn.createStatement();
		String query="select min(usalary) from user";
		ResultSet rs=st.executeQuery(query);
		
			while(rs.next()) {
				 System.out.println(rs.getInt(1));
			}	
			conn.close();
		
	}

	@Override
	public void sortsal() throws SQLException {
		Driver driver=new com.mysql.cj.jdbc.Driver();
		DriverManager.registerDriver(driver);
		Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/employee_details","root","root");
		Statement st=conn.createStatement();
		String query="select * from user order by usalary asc";
		ResultSet rs=st.executeQuery(query);
		 System.out.println("ID"+"\t"+"Name"+"\t"+"Salary");
			while(rs.next()) {
				 System.out.println(rs.getInt("userid")+"   "+rs.getString("username")+"    "+rs.getInt("usalary"));
			}	
			conn.close();
		
	}
}
