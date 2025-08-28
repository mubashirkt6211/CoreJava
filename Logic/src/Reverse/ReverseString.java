package Reverse;

import java.util.Scanner;

public class ReverseString {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter a string");
	String str=sc.next();
	String rev="";
	
	//1 concat method
//	for(int i=str.length()-1;i>=0;i--) {
//		rev=rev+str.charAt(i);
//	}
//	System.out.println(rev);
	
	
	//2 Using Character Array
//	char a[]=str.toCharArray();
//	for(int i=a.length-1;i>=0;i--) {
//		rev=rev+a[i];
//	}
//	System.out.println(rev);
	
	
	//3 using stringBuffer
	StringBuffer sb=new StringBuffer(str);
	System.out.println(sb.reverse());
}
}
