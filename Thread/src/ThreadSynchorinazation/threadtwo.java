package ThreadSynchorinazation;

public class threadtwo extends Thread {
	task t2;
	
public threadtwo(task t2) {
		// TODO Auto-generated constructor stub
	this.t2=t2;
	}
@Override
public void run() {
	t2.race2();
}
}
