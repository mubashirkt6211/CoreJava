package WrapperClass;

public class AutoBoxing {
	 public static void main(String[] args) {
	        // Autoboxing: Converting primitive int to Integer
	        int num = 10;
	        Integer int1 = num;  // Autoboxing happens here
	        
	        System.out.println("Primitive int: " + num);
	        System.out.println("Wrapper Integer: " + int1);
	    }
}
//Autoboxing refers to the automatic conversion of a primitive type into its corresponding wrapper class when needed. 
//This is done by the Java compiler implicitly when you assign a primitive value to an object of a wrapper class.