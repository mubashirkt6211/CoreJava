package AnonymouesInnerClass;
interface Dog{
	void sond();
}
public class AnonymouesInterface {
public static void main(String[] args) {
	Dog d=new Dog() {
		
		@Override
		public void sond() {
			// TODO Auto-generated method stub
			System.out.println("Boww Boww");
		}
	};
	d.sond();
}
}
//  Anonymous means something that does not have a name.
//In overriding, to provide a new implementation of a method, we need to create a new class and extend it with the parent class.
//After extending the class, we override the method.
//We can avoid the overriding and do not need to create a new class for this particular task.
//We can use the inner class concept to give a new implementation of a method.


//In Java, an anonymous inner class is a class that is defined and instantiated in a single expression. 
//It does not have a name and is usually used when you need to create a subclass or implement an interface in a quick and concise manner,
//without the need to create a separate class file or declaration.