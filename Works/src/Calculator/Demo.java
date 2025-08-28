package Calculator;

import java.util.Scanner;

public class Demo {
	
	public static int addition(int num1,int num2) {
		return num1+num2;
	}
	public static int subtraction(int num3,int num4) {
		return num3-num4;	
	}
	public static int multiplication(int num5,int num6) {
		return num5*num6;
	}
	public static int divison(int num7,int num8) {
		return num7/num8;
	}
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	while(true) {
	System.out.println("-----Calculator--------");
	System.out.println("1.Addition");
	System.out.println("2.Subtraction");
	System.out.println("3.Multiplication");
	System.out.println("4.Divison");
	System.out.println("5.Exit");
	int choice = 0;
	choice=sc.nextInt();
	switch (choice) {
	case 1:
		System.out.println("Enter the first number:");
		int num1=sc.nextInt();
		System.out.println("Enter the second number:");
		int num2=sc.nextInt();
		int add=addition(num1, num2);
		System.out.println("Result is: "+num1+"+"+num2+"="+add);
		break;
	case 2:
		System.out.println("Enter the first number:");
		int num3=sc.nextInt();
		System.out.println("Enter the second number:");
		int num4=sc.nextInt();
		int sub=subtraction(num3, num4);
		System.out.println("Result is: "+num3+"-"+num4+"="+sub);
		break;
	case 3:
		System.out.println("Enter the first number:");
		int num5=sc.nextInt();
		System.out.println("Enter the second number:");
		int num6=sc.nextInt();
		int mul=multiplication(num5, num6);
		System.out.println("Result is: "+num5+"*"+num6+"="+mul);
        break;
	case 4:
		System.out.println("Enter the first number:");
		int num7=sc.nextInt();
		System.out.println("Enter the second number:");
		int num8=sc.nextInt();
		int div=divison(num7, num8);
		System.out.println("Result is: "+num7+"/"+num8+"="+div);
        break;
	case 5: 
		sc.close();
		System.out.println("Exited");
	default:
		break;
	}
	
}
}
}