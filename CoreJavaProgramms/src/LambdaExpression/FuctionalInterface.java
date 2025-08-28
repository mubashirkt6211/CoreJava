package LambdaExpression;
@FunctionalInterface
interface Example{
	void msg();// Single abstract method
}
public class FuctionalInterface {
public static void main(String[] args) {
	Example ex=new Example() {
		
		@Override
		public void msg() {
			System.out.println("iam also working from here");	
		}
	};
	ex.msg();
}
}



/// functional interface in Java is an interface with exactly one abstract method. 
//It can have multiple default or static methods, but there must be only one abstract method.
//The primary use case for functional interfaces is with lambda expressions or method references.