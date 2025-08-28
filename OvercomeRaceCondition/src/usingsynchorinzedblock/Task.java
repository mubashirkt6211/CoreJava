package usingsynchorinzedblock;

public class Task {
	public  void race1() {
		synchronized (this) {
			for(int i=1;i<=5;i++) {
				System.out.println(i);
			}
		}
		
	}
	public  void race2() {
		synchronized (this) {
			for(int i=5;i>=1;i--) {
				System.out.println(i);
			}
		}
		
	}
}
// write the defining code in synchronized block.line no:5,13