package MethodOverriding;

//Superclass
class Animal {
 // Method in the superclass
 public void sound() {
     System.out.println("Animal makes a sound");
 }
}
//Subclass (Child class)
class Dog extends Animal {
 // Overriding the sound() method of Animal
 @Override
 public void sound() {
     System.out.println("Dog barks");
 }
}

////Another subclass (Child class)
//class Cat extends Animal {
// // Overriding the sound() method of Animal
// @Override
// public void sound() {
//     System.out.println("Cat meows");
// }
//}
public class Main {
 public static void main(String[] args) {
     // Creating an object of Animal class
//     Animal myAnimal = new Animal();
//     myAnimal.sound();  // Output: Animal makes a sound
     
     // Creating an object of Dog class
     Animal myDog = new Dog();
     myDog.sound();  // Output: Dog barks
     
//     // Creating an object of Cat class
//     Animal myCat = new Cat();
//     myCat.sound();  // Output: Cat meows
 }
}

//Method Overriding is a feature in Java where a subclass provides a specific implementation for a method that is already defined in its superclass.
//The method in the subclass must have the same name, return type, and parameters as the method in the superclass.
//Overriding is used to achieve runtime polymorphism.
                //Rules for Method Overriding:
//1.The method in the subclass must have the same name as the method in the superclass.
//2.The method in the subclass must have the same parameter list as the method in the superclass.
//3.The return type must be the same or a subclass of the return type (covariant return type is allowed).
//4.Access modifiers can be more permissive (e.g., protected can be overridden with public), but they cannot be more restrictive.
//5.It is not possible to override a final, static, or private method.


