package AnonymouesInnerClass;
 abstract class hello{
	 abstract void Hello();
}
public class UsingAbstrctClass {
public static void main(String[] args) {
	hello h=new hello() {
		
		@Override
		void Hello() {
		System.out.println("Hello");
		}
	};
	h.Hello();
}
}
//An anonymous inner class in Java is a type of inner class that does not have a named class declaration.
//It is defined and instantiated in a single expression, typically used when you need to create a one-time-use class for implementing an interface or extending a class.
//Anonymous inner classes are instantiated at the point of declaration and do not have a name