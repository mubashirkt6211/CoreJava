package Anagram;

import java.util.Arrays;

public class Demo {

    public static void main(String[] args) {
//        String str = "listen";
//        String str1 = "silent";
//
//        if (isAnagram(str, str1)) {
//            System.out.println("Anagram");
//        } else {
//            System.out.println("Not an Anagram");
//        }
//    }
//
//    // Method to check if two strings are anagrams
//    public static boolean isAnagram(String str1, String str2) {
//        // Convert both strings to lowercase to make comparison case-insensitive
//        str1 = str1.toLowerCase();
//        str2 = str2.toLowerCase();
//
//        // Step 1: Check if lengths are equal
//        if (str1.length() != str2.length()) {
//            return false;
//        }
//
//        // Step 2: Convert to character arrays
//        char[] arr1 = str1.toCharArray();
//        char[] arr2 = str2.toCharArray();
//
//        // Step 3: Sort both arrays
//        Arrays.sort(arr1);
//        Arrays.sort(arr2);
//
//        // Step 4: Compare sorted arrays
//        return Arrays.equals(arr1, arr2);
    	
    	
    	int  num=153;
    	int sum=0;
    	int org=num;
    	while(num>0) {
    		int digit=num%10;
    		sum+=digit*digit*digit;
    		num=num/10;
    		
    	}
    	if(org==sum) {
    		System.out.println("Armstrong Number");
    	}else {
    		System.out.println("Not");
    	}
    }
}
