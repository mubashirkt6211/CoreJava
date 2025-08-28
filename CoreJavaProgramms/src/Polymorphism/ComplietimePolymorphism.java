

              //Compile-time Polymorphism (Method Overloading)..
package Polymorphism;
public class ComplietimePolymorphism {  
	public static void main(String[] args) {
		Calculation c=new Calculation();
		System.out.println("sum of digits is :"+c.add(10, 20));
		System.out.println("sub of digits is :"+c.sub(40, 20));
	}
}
//method overloading is used to achieve compile-time polymorphism. 
//A class can have numerous methods with the same name but distinct parameter lists thanks to method overloading. 
//The compiler uses the amount and kind of parameters provided to it during compilation to decide which method to call. 
//This choice is made during compilation, which is why it's called "compile-time polymorphism.
//This type of polymorphism is resolved at compile-time, meaning the method to be invoked is determined at the time of compilation.
//Method Overloading (Compile-time Polymorphism): Methods with the same name but different parameters. Decided at compile-time.