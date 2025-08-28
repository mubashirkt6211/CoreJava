package InheritanceTypes;

class Animal{
	void sound() {
		System.out.println("Boww Boww");
	}
}
class Dod extends Animal{
	void sound1() {
		System.out.println("Brhh Brhh");
	}
}
class cat extends Animal{
	void sound2() {
		System.out.println("Meoww Meoww");
	}
}
public class HierarchicalInheritance {
public static void main(String[] args) {
	cat c=new cat();
	c.sound();
	c.sound2();
 ///c.sound1();	 //its doesn't support
}
}
