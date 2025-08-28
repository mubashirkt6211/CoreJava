package usingstatickeyword;

public class threadone extends Thread {
Task t;
public threadone(Task t1) {
	this.t=t1;
}
@Override
	public void run() {
		t.race1();
	}
}
