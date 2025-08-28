package call;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;

public class update {
public static void main(String[] args) throws SQLException {
	Driver driver=new com.mysql.cj.jdbc.Driver();
	DriverManager.registerDriver(driver);
	
	Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/employee_details","root","root");
	
	CallableStatement call = conn.prepareCall("call update(?,?)");
	int userid=101;
	int newsalary=60;
	call.setInt(1, userid);
	call.setInt(2, newsalary);
	boolean execute = call.execute();
	
	if(execute==false) {
		System.out.println("Success");
	}else {
		System.out.println("Failed");
	}
}
}
