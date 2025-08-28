package Exception;

public class Demo {
public static void main(String[] args) {
//	 int result = 10 / 0;
//	 System.out.println(result);
	 try {
         int result = 10 / 0;  // This will throw an ArithmeticException
     } catch (ArithmeticException e) {
		// TODO: handle exception
    	 System.out.println(" canot divisible by zero");
	}
}
}
//In Java, an exception is an event that disrupts the normal flow of the program and occurs during the execution of a program.
//It can be caused by several factors such as incorrect input, errors in the program logic, or system resource issues. 
//When an exception occurs, it generates an object of the exception class that contains details about the error.