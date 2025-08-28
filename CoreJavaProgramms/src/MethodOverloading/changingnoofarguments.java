package MethodOverloading;
             //changing no. of arguments
public class changingnoofarguments {
	static int add(int a,int b)
	{return a+b;}  
	static int add(int a,int b,int c)
	{return a+b+c;}  

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(add(10, 20));
		System.out.println(add(20, 30, 40));

	}
}
// we have created two methods, first add() method performs addition of two numbers and second add method performs addition of three numbers.



  