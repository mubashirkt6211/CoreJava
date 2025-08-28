package SwapNumber;

public class Swap {
public static void main(String[] args) {
	int a=10,b=20;
	System.out.println("before swapping values is num1="+a+"num2="+b);
	//using another variable
//	int temp=a;
//	a=b;
//	b=a;
	
	//using -and + operator and without creating another variable
//	a=a+b;
//	b=a-b;
//	a=a-b;
	
	
	//using * and / operator and without creating another variable
	a=a*b;
	b=a/b;
	a=a/b;
	
	System.out.println("after swapping values is num1="+a+"num2="+b);
	
	
}
}
