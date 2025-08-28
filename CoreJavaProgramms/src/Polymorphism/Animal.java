package Polymorphism;

public class Animal {
public void sound() {
	System.out.println("Animals make sound");
}
}
class Dog extends Animal{
	@Override
	public void sound() {
		System.out.println("Boww Boww");
	}
}
class Cat extends Dog{
	@Override
	public void sound() {
		System.out.println("Meoww Meoww");
	}
}