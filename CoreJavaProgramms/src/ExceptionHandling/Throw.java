package ExceptionHandling;

import java.util.Scanner;

public class Throw {
	  public static void main(String[] args) {
//	        try {
//	            validateAge(15);  // Attempting to validate an age
//	        } catch (IllegalArgumentException e) {
//	            System.out.println("Caught exception: " + e.getMessage());
//	        }
//	    }
//
//	    // Method that throws an exception if the age is less than 18
//	    static void validateAge(int age) {
//	        if (age < 18) {
//	            throw new IllegalArgumentException("Age must be 18 or older.");
//	        } else {
//	            System.out.println("Age is valid.");
//	        }
		  
		  Scanner sc=new Scanner(System.in);
		  System.out.println("Enter your age :");
		  int age=sc.nextInt();
		  try {
			  if(age<=1) {
				  throw new ArithmeticException("Age should be grether than one");
			  }
		  }catch (Exception e) {
			// TODO: handle exception
			  System.out.println(e);
		}
		  System.out.println(age);
	    }
}

  //nammal explicity oru exception throw cheyyan ann throw keyword use cheyyunath
// ee progarmil usernode age chothikkunund ennal user minus value koduthalum evde error onnum nadavilla 
//apol nammal oru eception create cheyyan age>=1 enn paranj user minus value enter cheythal error throw cheyyum
//

//In Java, the throw keyword is used to explicitly throw an exception from a method or a block of code

