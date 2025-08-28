package PrimeorNot;

import java.util.Scanner;

public class Sumofprimenumbers {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter a number");
	int num=27;
	int sum=0;
	int range=sc.nextInt();
	for(int i=1;i<=range;i++) {
		if(isPrime(i)) {
			sum=sum+i;
		}
	}
	System.out.println(sum);
}

public static boolean isPrime(int num) {
	if(num==1)
		for(int i=1;i<=num;i++) {
			if(num%i==0) {
				return false;
			}
		}
		return true;
}
}