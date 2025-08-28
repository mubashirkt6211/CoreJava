package RemoveDulpcateandSortArray;

import java.util.Set;
import java.util.TreeSet;

public class Demo {
public static void main(String[] args) {
	
	int [] arr= {22,25,3,93,65,4,10,28};
	Set<Integer> sortlist=new TreeSet<Integer>();
	for(int num :arr) {
		sortlist.add(num);
	}
	System.out.println("Sorted List Are :"+sortlist);
}
}
