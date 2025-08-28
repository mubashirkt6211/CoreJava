package usingstatickeyword;

public class Task {
	public static synchronized void race1() {
		for(int i=1;i<=5;i++) {
			System.out.println(i);
		}
	}
	public static synchronized void race2() {
		for(int i=5;i>=1;i--) {
			System.out.println(i);
		}
	}

}


//the static synchronization will be used in when we create multiple object of a class
// use the static keyword with synchronized keyword