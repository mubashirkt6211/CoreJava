package CustomizedException;

import java.util.Scanner;

//Step 1: Create a custom checked exception by extending the Exception class
class InvalidAgeException extends Exception {
 // Step 2: Define Constructor that accepts a message
 public InvalidAgeException(String message) {
     super(message);  // Pass the message to the superclass (Exception)
 }
}
public class Main {
 public static void main(String[] args) throws InvalidAgeException{
	 Scanner sc=new Scanner(System.in);
	 System.out.println("Enter your age :");
	 int age=sc.nextInt();
	 try {
	 if(age<18) {
		// Step 3: Throw the custom exception
		 throw new InvalidAgeException("not eligible for voting");
	 }else {
		System.out.println("Eligible for voting");
	}
	 }catch (Exception e) {
		// Step 4: Handle the custom exception
		 System.out.println(e.getMessage());
	}
 }
}
// when we are using Exception class we cannot throw the exception unlike use runtime exception we must throw the exception name