package ThreadRaceCondition;

public class Task {
public void condition1() {
	 for(int i=1;i<=5;i++) {
		 System.out.println(i);
	 }
}
public void condition2() {
	for(int i=5;i>=1;i--) {
		System.out.println(i);
	}
}
}
