
    //USING INTERFACE
package Abtraction;

public interface Animal1 {
	 String name="Bella"; //by default its static and final
	 void sound();  // abstract method, no body
	 void sleep();
	  // Default method (Java 8 and later)
	    default void defaultMethod() {
	        System.out.println("This is a default method.");
	    }

	    // Static method (Java 8 and later)
	    static void staticMethod() {
	        System.out.println("This is a static method.");
	    }
	}

	class cat implements Animal1 {
	    public void sound() {
	        System.out.println("Bark");
	    }

	    public void sleep() {
	        System.out.println("Cat is sleeping");
	    }
	}


//The interface in Java is a mechanism to achieve abstraction. There can be only abstract methods in the Java interface, not method body.
//It is used to achieve abstraction and multiple inheritance in Java.
//An interface is declared by using the interface keyword