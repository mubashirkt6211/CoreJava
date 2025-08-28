package Set;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

//All we know Set does not support duplictes, so list have duplicte values so to remove duplictes from a list is simple
// the list convert into a set 


public class RemoveDuplicteFromAList {
public static void main(String[] args) {
	ArrayList<Integer> number=new ArrayList<Integer>();
	number.add(10);
	number.add(20);
	number.add(30);
	number.add(10);
	number.add(30);
	System.out.println(number);
	
	Set<Integer> num=new HashSet<Integer>(number);
//	num.addAll(number);
	System.out.println(num);
}
}
