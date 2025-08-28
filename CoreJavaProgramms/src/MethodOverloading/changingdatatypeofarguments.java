package MethodOverloading;

public class changingdatatypeofarguments {
	static int add(int a, int b)
	{return a+b;}  
	static double add(double a, double b)
	{return a+b;}  

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(add(10, 5));
		System.out.println(add(10.0, 30.0));

	}

}
//we have created two methods that differs in data type. The first add method receives two integer arguments and second add method receives two double arguments.