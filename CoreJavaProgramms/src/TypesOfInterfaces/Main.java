package TypesOfInterfaces;



////////// 3types Of interfaces
////1.normal interface-a interface with multiple methods
////2.functional interface - a interface with only one abstract method (SAM-single abstract method)
////3.marker interface- a interface without any method/which has no methods


//////1.Normal interface
//interface hello{
//	 int age=10;
//	 String name="Rahul";
//	void hello();
//
//	default void hi() {
//		System.out.println("Hi Normal interface");
//	}
//}

//////2.functional interface
//@FunctionalInterface
//interface msg{
//	void hi();
//}

////3.Marker interface
interface Hello{
	//A marker interface in Java is an interface that has no methods or constants inside it. 
	//It is used primarily to mark a class with some specific property or behavior. 
	//Essentially, a marker interface serves as a tagging mechanism that indicates to the Java runtime or other parts of the program that 
	//a class has some special characteristic or should be treated in a particular way.
}
public class Main {
public static void main(String[] args) {
//	msg m=new msg() {
//		
//		@Override
//		public void hi() {
//			System.out.println("Hi Functional interface");
//			
//		}
//	};
//	m.hi();
}
}
