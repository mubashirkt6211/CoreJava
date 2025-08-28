package pack;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class update {
public static void main(String[] args) throws SQLException {
	Driver driver=new com.mysql.cj.jdbc.Driver();
	DriverManager.registerDriver(driver);
	Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/employee_details","root","root");
	String query="update  user set username='usmanashiq' where userid=107";
	Statement st=conn.createStatement();
	int result=st.executeUpdate(query);
	if(result>0) {
		System.out.println("Updation successfully");
	}else {
		System.out.println("Updation failed");
	}
	conn.close();
}
}
