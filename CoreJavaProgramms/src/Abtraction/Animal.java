
    //USING ABSTRACT CLASS 
package Abtraction;

public abstract class Animal {
	// Abstract method (no implementation)
    abstract void sound();
    
    // Concrete method (with implementation) 
    void sleep() {
        System.out.println("This animal is sleeping.");
    }
}

class Dog extends Animal {
    // Provide implementation of the abstract method
    void sound() {
        System.out.println("Bark");
    }
}


//Ways to achieve Abstraction
//There are two ways to achieve abstraction in Java:
//1.Using Abstract Class (0 to 100%)
//2.Using Interface (100%)

//A class that is declared with the abstract keyword is known as an abstract class in Java. It can have abstract and non-abstract methods (method with the body).

//Key Points about Abstract Classes:
//1.Abstract methods are methods that do not have a body and must be implemented by subclasses.
//2.Concrete methods have a body, and subclasses can inherit or override them.
//3.You can have constructors and member variables in an abstract class.
//4.A class can extend only one abstract class, which means Java supports single inheritance for abstract classes.
// Abstract classes can have constructors, instance variables, and static methods.