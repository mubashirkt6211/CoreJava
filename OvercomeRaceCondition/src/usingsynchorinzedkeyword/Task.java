package usingsynchorinzedkeyword;

public class Task  {
	public synchronized void race1() {
		for(int i=1;i<=5;i++) {
			System.out.println(i);
		}
	}
	public synchronized void race2() {
		for(int i=5;i>=1;i--) {
			System.out.println(i);
		}
	}

}
// use the synchronized keyword in the declaration of method---line no:4,9