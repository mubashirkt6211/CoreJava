package Palindrome;

import java.util.Scanner;

public class Sample {
    public static boolean Palindrome(int num) {
        int n=num;
        int rev=0;
        while(num!=0){
            int digit=num%10;
            rev=rev*10+digit;
            num/=10;
        }
        return n==rev;
    }
    public static int findLowerPalindrome(int num) {
        int lower=num-1;
        while(!Palindrome(lower)) {
            lower--;
        }
        return lower;
    }
    public static int findHigherPalindrome(int num) {
        int higher= num+1;
        while (!Palindrome(higher)) {
            higher++;
        }
        return higher;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num=sc.nextInt();

        if (Palindrome(num)) {
            System.out.println(num +" is a palindrome number");
        } else {
            System.out.println(num +" is not a palindrome number");
            int lowerPalindrome=findLowerPalindrome(num);
            int higherPalindrome=findHigherPalindrome(num);
            System.out.println("Nearest palindrome Lowest number are: "+lowerPalindrome );
            System.out.println("Nearest palindrome Highest number are: "+higherPalindrome);
        }
    }
}
