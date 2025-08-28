package call;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Scanner;

public class delete {

	public static void main(String[] args) throws SQLException {
		Driver driver =new com.mysql.cj.jdbc.Driver();
		DriverManager.registerDriver(driver);
		
		Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/employee_details","root","root");
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the ID want to delete :");
		int userid=sc.nextInt();
		CallableStatement call = connection.prepareCall("call deleteuser(?)");

//        int userid=101;
	    call.setInt(1, userid);
	    boolean execute = call.execute();
		if(execute==false) {
			System.out.println("Deletion Success");
		}else{
			System.out.println("Failed");
		}

	}

}
