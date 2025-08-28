package PrimeorNot;

import java.util.Scanner;

public class primenumberfromrangevalues {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the number you want");
	int num=sc.nextInt();
	System.out.println("prime numbers 1 between and "+num);
	for(int i=1;i<=num;i++) {
		int flag=0;
		for(int j=2;j<i;j++) {
			if(i%j==0) {
				flag=1;
				break;
			}
		}if(flag==0)
			System.out.println(i +" ");
	}
}
}
