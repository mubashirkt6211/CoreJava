package CountNumber;

public class Count {
public static void main(String[] args) {
	int num=1234;
	int count=0;
	
	while(num>0) {
		num=num/10; // 1234/10 =4 eliminated and count become 1 then next 123/10= 3 eliminated count increased at 2 ans so on then final count become 4
		count++;
	}
	System.out.println(count);
}
}
