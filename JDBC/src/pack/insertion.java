package pack;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class insertion {
public static void main(String[] args) throws SQLException {
	Driver driver=new com.mysql.cj.jdbc.Driver();
	DriverManager.registerDriver(driver);
	Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/employee_details","root","root");
	String query="insert into user values(111,'mubashir',50000)";
	Statement st=conn.createStatement();
	int result=st.executeUpdate(query);
	if(result>0) {
		System.out.println("insertion successfully");
	}else {
		System.out.println("insertion failed");
	}
	conn.close();
}
}
