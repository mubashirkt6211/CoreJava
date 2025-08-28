package StreamAPI;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

//Stream is mainly used to filter data
public class Demo {
public static void main(String[] args) {
	List<Integer> li=new ArrayList<Integer>();
	li.add(20);
	li.add(34);
	li.add(37);
	li.add(23);
	li.add(45);
	li.add(48);
	//first convert the collection into stream 
	li.stream().filter((x)->x%2==0).forEach((x)->System.out.println(x));
	
	List<Integer> divby10=li.stream().filter(x->x%10==0).collect(Collectors.toList());
	System.out.println(divby10);
	
	
	
	List<String> fruits=new ArrayList<String>();
	fruits.add("apple");
	fruits.add("orange");
	fruits.add("banana");
	fruits.add("grape");
	fruits.add("kiwi");
	 
	
	fruits.stream().filter((x)->x.startsWith("a")).forEach((x)->System.out.println(x));
	//we can only operate one operation using stream
	fruits.stream().filter((x)->x.length()==5).forEach((x)->System.out.println(x));
	
	}
}
