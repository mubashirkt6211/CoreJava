package Maping;
//Map is used to perform task each and every element in collection
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Demo {
public static void main(String[] args) {
	List<Integer> li=new ArrayList<Integer>();
	li.add(20);
	li.add(34);
	li.add(37);
	li.add(23);
	li.add(45);
	li.add(48);
	
	li.stream().map((x)->x+5).forEach((x)->System.out.println(x));
	
	
	Map<String, Integer> fruitMap = new HashMap<>();
    fruitMap.put("Apple", 5);
    fruitMap.put("Banana", 2);
    fruitMap.put("Orange", 3);
    fruitMap.put("Mango", 7);
    fruitMap.put("Grapes", 1);
    
    //fruitMap.entrySet().stream(): Converts the Map into a stream of entries (key-value pairs)
    
     // Filtering the map to get fruits whose name contains 'a' and quantity > 3
    Map<String,Integer> filterlist=fruitMap.entrySet().stream().filter(entry -> entry.getKey().toLowerCase().contains("a") && entry.getValue() > 3)
            .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
    // Output the filtered map
    filterlist.forEach((key, value) -> System.out.println(key + ": " + value));
}
}
