package usingstatickeyword;

public class threadtwo extends Thread{
	Task t;
	public threadtwo(Task t2) {
		this.t=t2;
	}
@Override
public void run() {
	t.race2();
}
}
