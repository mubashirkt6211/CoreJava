package Innerclass;

public class staticclass {
	    static int outerVar = 200;

	    static class Nested {
	        void display() {
	            System.out.println("Outer static variable: " + outerVar);  // Can access static member
	        }
	    }

	    public static void main(String[] args) {
	        staticclass.Nested nested = new staticclass.Nested();  // Create an instance of the static nested class
	        nested.display();  // Output: Outer static variable: 200
	    }
	}

// when we use static class as inner class then we dont have to create the object of innerclass.so we can create outerclass object without creating innerclass object
//  Static  classes only have access to static members of the outer class.
//Static nested classes can be instantiated without an instance of the outer class.