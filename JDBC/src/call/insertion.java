package call;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;

public class insertion {
public static void main(String[] args) throws SQLException {
	Driver driver=new com.mysql.cj.jdbc.Driver();
	DriverManager.registerDriver(driver);
	
	Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/employee_details","root","root");
	CallableStatement call = conn.prepareCall("call insertuser(?,?,?)");
	call.setInt(1, 135);
	call.setString(2, "tom");
	call.setInt(3, 55000);
	
	boolean execute = call.execute();
	if(execute==false) {
		System.out.println("Insertion Success");
	}else {
		System.out.println("Failed");
	}
}
}
