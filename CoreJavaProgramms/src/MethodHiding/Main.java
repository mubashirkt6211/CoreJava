package MethodHiding;
class Parent {
    // Static method in the Parent class
    static void display() {
        System.out.println("Parent display()");
    }
}

class Child extends Parent {
    // Static method in the Child class hiding the Parent's static method
    static void display() {
        System.out.println("Child display()");
    }
}

public class Main {
    public static void main(String[] args) {
//         Using Parent's reference to access the Parent class method
        Parent p = new Parent();
        p.display();  // Output: Parent display()
        
        // Using Child's reference to access the Child class method
        Parent c = new Child();
        c.display();  // Output: Parent display() here child method will hide
        
//        // Calling directly using the class name
//        Parent.display();  // Output: Parent display()
//        Child.display();   // Output: Child display()
    }
}
// Method hiding is applicable only to static methods. Static methods belong to the class and are resolved at compile time, not runtime. 
//This is why a subclass's static method can "hide" a superclass's static method.
// This is different from method overriding, where the subclass provides its own implementation of a method already defined in the superclass.
//Method hiding occurs when a subclass defines a static method with the same signature as a static method in its superclass.

