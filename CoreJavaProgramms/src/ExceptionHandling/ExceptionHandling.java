package ExceptionHandling;

public class ExceptionHandling {
	  public static void main(String[] args) {
	        int numerator = 10;
	        int denominator = 0;
	        int result;
	        try {
	            // Attempt to divide by zero
	            result = numerator / denominator;
	            System.out.println("Result: " + result);
	        } catch (ArithmeticException e) {
	            // Catch division by zero exception
	            System.out.println("Error: Cannot divide by zero.");
	        } finally {
	            // This block will always be executed
	            System.out.println("This will always be executed, regardless of an exception.");
	        }
	    }
}

