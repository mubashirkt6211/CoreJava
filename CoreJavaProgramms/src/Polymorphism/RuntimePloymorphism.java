//           Runtime Polymorphism (Method Overriding)
package Polymorphism;
public class RuntimePloymorphism {
public static void main(String[] args) {
	//Upcasting in Java refers to the process of casting a subclass object to a superclass reference type
	//..parent classnte object referncek sub class pass cheyyunathan upcasting
	//In Java, the object can also be typecasted like the datatypes. Parent and Child objects are two types of objects.
	//So, there are two types of typecasting possible for an object, i.e., Parent to Child and Child to Parent or can say Upcasting and Downcasting.
	Animal a=new Dog();//upcasting 
	Animal a1=new Cat();//upcasting 
	
	a.sound();
	a1.sound();
}
}
//       //Runtime polymorphism is resolved during runtime, meaning the method to be invoked is determined when the program is running.
//Method Overriding (Runtime Polymorphism): A subclass provides its own implementation of a method already defined in the superclass. Decided at runtime.

//            Run-time polymorphism is achieved through method overriding.
//Method overriding happens when a subclass provides a specific implementation of a method that is already defined in its superclass. 
//The method in the subclass must have the same signature (name, parameters, and return type) as the method in the superclass.