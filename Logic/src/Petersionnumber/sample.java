package Petersionnumber;

import java.util.Scanner;

public class sample {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter a number :");
	int num=sc.nextInt();
	int temp=num;
	int sum=0;
	
	while(temp>0) {
		int rem=temp%10;//5,4,1
		temp=temp/10;//14,1,
		 int fact =1;
		for(int i=1;i<=rem;i++) {
			fact=fact*i;
		}
		sum=sum+fact;
	}
		if(sum==num) {
		System.out.println("Peterson Number");
	}else {
		System.out.println("Not Peterson Number");
	}
//	System.out.println(num);
//	System.out.println(sum);
}
}
