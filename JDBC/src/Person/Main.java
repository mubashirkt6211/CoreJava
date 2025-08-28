package Person;

import java.sql.SQLException;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) throws SQLException {
		PersonManagementImpl p=new PersonManagementImpl();
		while(true) {
		System.out.println("WELCOME TO USER INFORMATION");
		System.out.println("1.Insert A User ");
		System.out.println("2.Print  A User Based on ID");
		System.out.println("3.Print All The User ");
		System.out.println("4.Delete  User ");
		System.out.println("5.Update User ");
		System.out.println("6.Maximum Salary ");
		System.out.println("7.Minimum Salary");
		System.out.println("8.Sorting Salary ");
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the choice :");
		int choice=sc.nextInt();
		try {
		switch (choice) {
		case 1: {
			p.insertion();
			break;
		}
		case 2:{
			p.printbasedonid();
			break;
		}
		case 3:{
			p.printall();
			break;
		}
		case 4:{
			p.delete();
			break;
		}
		case 5:{
			p.update();
			break;
		}
		case 6:{
			p.maxsal();
			break;
		}
		case 7:{
			p.minsal();
			break;
		}
		case 8:{
			p.sortsal();
			break;
		}
	default:
		throw new invalidchoiceexception("Please Enter a valid choice");
	}
		
		}catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}
		
	}
}
