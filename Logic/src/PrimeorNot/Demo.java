package PrimeorNot;

import java.util.Scanner;

public class Demo {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter a number :");
	int num=sc.nextInt();
	int count=0;
	
if(num>1) {//number must be grather than one
	for(int i=1;i<=num;i++) { //iterate the number 
		if(num%i==0) {//the input number divied with each iterate element and the remainder will be zero then count will increment
			count++;
		}
	}
		if(count==2) { //then check the prime condition the remainder is 2 then the number is prime otherwise is not prime
			System.out.println("Prime");
		}else {
			System.out.println("Not Prime");
		}
	
	
}else {
	System.out.println("Not Prime");
}
}
}


//prime number=Prime numbers are natural numbers greater than 1 that have no positive divisors other than 1 and themselves. 
//In other words, a prime number is only divisible by 1 and the number itself.

//eg=2,3,5,7,11,13,17,19,23,29