package Upcasting;
class Animal {
    public void sound() {
        System.out.println("Animal makes a sound");
    }
}

// Subclass
class Dog extends Animal {
    @Override
    public void sound() {
        System.out.println("Dog barks");
    }
}

public class Upcasting {
public static void main(String[] args) {
	Animal a=new Dog();//upcasting
	a.sound();
}
}
//Upcasting in Java refers to the process of casting a subclass object to a superclass reference type. 
//This is done implicitly (automatically) by the Java compiler because a subclass is a more specific type of the superclass. 
//Essentially, upcasting allows you to treat a more specific object (like an instance of a subclass) as if it were an instance of its superclass.

//      Why is Upcasting Important?
//1.Polymorphism: Upcasting is often used in scenarios where you want to work with polymorphism. 
//It allows you to use a superclass reference to point to a subclass object, enabling dynamic method dispatch at runtime.
//2.Code Reusability: By upcasting, you can write more general code that works with the superclass type, which can refer to objects of any subclass.


     //Syntax
  //Superclass obj = new Subclass();

