package ExceptionHandling;
class calculator{
	void div() throws ArithmeticException
	{
		int a=10/0;
	}
}
public class Throws {
	  public static void main(String[] args) {
		  calculator c=new calculator();
		  try {
			c.div();
		} catch (Exception e) {
			System.out.println("That Exception handled by here ");
		}
		  
		  
	//evde div enn method arano call cheyyunne avar venam aa exceptione handling cheyyan 
		  //athkond aa method oru exception throws cheyyunund enn nammal throws keyword use cheyth parayum
		  //pinne aa method use cheyyunna all athine handle cheyyum
		  //ivde main method keynt ann access cheyyunne ath kond athine avde vech handle cheyyunnu
		  
		  
		  
		  
		  
		  
		  
		  
		  
		  
		  
		  
		  
		  
		  
		  
//	        try {
//	            // Example with valid and invalid age inputs
//	            validateAndProcessAge(25); // Valid age
//	            validateAndProcessAge(-5); // Invalid age
//	            validateAndProcessAge(0);  // Division by zero scenario
//	        } catch (IllegalArgumentException e) {
//	            System.out.println("Error: " + e.getMessage());
//	        } catch (ArithmeticException e) {
//	            System.out.println("Error: " + e.getMessage());
//	        }
//	    }
//
//	    // Method that declares it might throw multiple exceptions
//	    static void validateAndProcessAge(int age) throws IllegalArgumentException, ArithmeticException {
//	        // Validate age: If it's negative, throw IllegalArgumentException
//	        if (age < 0) {
//	            throw new IllegalArgumentException("Age cannot be negative.");
//	        }
//
//	        // If age is zero, perform a division that will cause ArithmeticException
//	        if (age == 0) {
//	            throw new ArithmeticException("Cannot perform operation with age zero (division by zero).");
//	        }
//
//	        // Valid age: Perform a simple operation
//	        int result = 100 / age; // Perform a division operation
//	        System.out.println("Operation successful. Result: " + result);
	    }
}

   

