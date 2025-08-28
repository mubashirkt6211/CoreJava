package InheritanceTypes;

public class SingleInheritance {
	public static void main(String[] args) {
		phone p=new phone();
		p.msg();
		p.replay();
	}
public void msg() {
	System.out.println("HI GUYS");
}
}
class phone extends SingleInheritance{
	public void replay() {
		System.out.println("HI");
	}
	
}
//When a class inherits another class, it is known as a single inheritance