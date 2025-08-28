package Inheritance;
//Superclass (Parent class)
public class Animal {
	    // Fields
	    String name;
	    // Constructor
	    public Animal(String name) {
	        this.name = name;
	    }
	    // Method
	    public void makeSound() {
	        System.out.println("Animal makes a sound");
	    }
	}

	// Subclass (Child class) inherits from Animal
	class Dog extends Animal {

	    // Constructor
	    public Dog(String name) {
	        // Call superclass constructor
	        super(name);
	    }

	    // Method overriding
	    @Override
	    public void makeSound() {
	        System.out.println(name + " barks");
	    }
	}

//It allows a new class to acquire the properties and behaviors (fields and methods) of an existing class.
//1.The primary benefit of inheritance is code reusability
//2.For Method Overriding (so runtime polymorphism can be achieved).
