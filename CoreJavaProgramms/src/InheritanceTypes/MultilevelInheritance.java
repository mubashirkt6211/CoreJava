package InheritanceTypes;

class Animals{
	void Sound() {
		System.out.println("Boww Boww");
	}
}
class Cat extends Animals{
	void Sound1() {
		System.out.println("Meow Meow");
	}
}
class Sheep extends Cat{
	void Sound2() {
		System.out.println("Brhh Brhh");
	}
}
public class MultilevelInheritance {
	public static void main(String[] args) {
		 Sheep s=new Sheep();
		 s.Sound();
		 s.Sound1();
		 s.Sound2();
	}
}
// Multilevel inheritance in Java refers to a scenario where a class is derived from another class, and that class is, in turn, derived from another class. 
//This creates a chain of inheritance, where a subclass of a class can itself be a superclass for another class.