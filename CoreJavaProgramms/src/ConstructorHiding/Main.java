package ConstructorHiding;
class Parent {
    // Parent class constructor
    Parent() {
        System.out.println("Parent constructor called");
    }

    // Another constructor in Parent class
    Parent(int x) {
        System.out.println("Parent constructor with parameter: " + x);
    }
}

class Child extends Parent {
    // Child class constructor hiding Parent's constructor with the same signature
    Child() {
        // Calls the no-argument constructor of Parent
        super();  // Optional, automatically called if not present
        System.out.println("Child constructor called");
    }

    // Another constructor in Child class
    Child(int x) {
        // Calls the Parent constructor with parameter
        super(x);  
        System.out.println("Child constructor with parameter: " + x);
    }
}

public class Main {
    public static void main(String[] args) {
        // Creating objects of Child class
        Child child1 = new Child();         // Calls Child() and Parent()
        Child child2 = new Child(10);       // Calls Child(int) and Parent(int)
    }
}
