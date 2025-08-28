package ArmstrongNumber;

public class Demo {
public static void main(String[] args) {
	int num=153;
	int temp=num;
	int arm,sum=0;
	
	while(num>0) {
		arm=num%10;//3,5,1
		num=num/10;//15,1
		sum=sum+arm*arm*arm;
	}
	if(temp==sum) {
		System.out.println("armstrong number");
	}else {
		System.out.println("Not armstrong number");
	}
	
}
}
//153 is an Armstrong number
//It has 3 digits
//1^3 + 5^3 + 3^3 = 153

//Armstrong number is a number that is equal to the sum of cubes of its digits.