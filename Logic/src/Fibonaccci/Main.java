package Fibonaccci;

import java.util.Scanner;

//0,1,1,2,3,5,8,13,21,34,55,89,…

//0+1=1,1+1=2,1+2=3=2+3=5,5+8=13...


public class Main {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter a number");
	int number=sc.nextInt();
	int n1=0,n2=1,sum=0;
	System.out.print(n1+" "+n2);
	for(int i=2;i<number;i++) {
		sum=n1+n2;  //0+1=1,first fibonacci number then print the sum second 1+1=2  third 1+2=3 fourth 2+3=5 fifth 3+5=8
		System.out.print(" "+sum);//1 2 3 5 8
		n1=n2;//1
		n2=sum;//1
		
		//then sum=n1+n2=1+1=2
		//then n1=1&n2=2 sum=n1+n2=3 
		//then n1=2& n2=3 sum=n1+n1=5
		//then n1=3 & n2=5 sum=3+5=8 
	}
}
}

//n1=FirstNumber
//n2=SecondNumber
//sum=NextNumber