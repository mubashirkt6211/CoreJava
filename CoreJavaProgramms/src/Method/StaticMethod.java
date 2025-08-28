package Method;

public class StaticMethod {
	public static void staticmethod(){
		System.out.println("it is a static method");
	}
public static void main(String[] args) {
	staticmethod();
}
}
//A method that has static keyword is known as static method. In other words, 
//a method that belongs to a class rather than an instance of a class is known as a static method. 
//We can also create a static method by using the keyword static before the method name.

//The main advantage of a static method is that we can call it without creating an object
// It can access static data members and also change the value of it. It is used to create an instance method.