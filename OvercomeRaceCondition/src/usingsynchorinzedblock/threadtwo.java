package usingsynchorinzedblock;

public class threadtwo extends Thread {
	Task t2;
	public threadtwo(Task t2) {
		this.t2=t2;
	}
@Override
public void run() {
	t2.race2();
}
}
