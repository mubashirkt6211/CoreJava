package Palindrome;
public class PalindromeNumber {
	public static void main(String[] args) {
		int num=1220;
		int original=num;
		int reverse = 0;
		int temp=0;
		while(num!=0) {
		    temp=num%10;
			reverse=reverse*10+temp;
			num=num/10;
			
		}
		if(original==reverse) {
			System.out.println("palidrome");
		}else {
			System.out.println("not palidrome");
		}
	}

}