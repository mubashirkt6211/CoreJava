package Prime;

import java.util.Scanner;

public class Demo {
public static boolean positive(int num) {
	 if (num > 0) {
         System.out.println(num + " is a positive number.");
         String result = checkOddEven(num);
         System.out.println(num +"is" +result);
     } else if (num < 0) {
         System.out.println(num + " is a negative number.");
         System.out.println("prime numbers are only positive numbers and greater than 1");
     } else {
         System.out.println("The number is zero.");
     }
	return false;
}
public static String checkOddEven(int num) {
    if (num%2==0) {
        return "even";
    } else {
        return "odd";
    }
}
public static void main(String[] args) {
	 Scanner sc=new Scanner(System.in);
     System.out.print("Enter a number:");
     int num=sc.nextInt();
     if (positive(num)) {
         System.out.println(num+ "is a positive number");
        
     } 
}
}
