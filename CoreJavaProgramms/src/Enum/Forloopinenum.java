package Enum;

public class Forloopinenum {
enum calender{
	jan,feb,mar,apr,may,jun,jul,aug,set,oct,nov,dec;
	
}
public static void main(String[] args) {
//	calender c []=calender.values();
//	System.out.println(c[2]);
	//printing all the elements using enhanced forloop
	for(calender c:calender.values()) {
		System.out.println(c +" "+c.ordinal());
	}
}
}
