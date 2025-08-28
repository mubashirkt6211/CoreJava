package DuplicateElementInAnArray;

import java.util.HashSet;

public class UsingHashSet {
	public static void main(String[] args) {
		int [] nums= {2,4,3,5,2,3,4,9,6};
		HashSet<Integer> set=new HashSet<Integer>();
		HashSet<Integer> duplicates=new HashSet<Integer>();
		
		for(int n:nums) {
			if(!set.add(n)) {
				duplicates.add(n);
			}
		}
		System.out.println("The Duplicates are :"+duplicates);
	}

}
