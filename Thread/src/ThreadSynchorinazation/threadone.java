package ThreadSynchorinazation;

public  class threadone extends Thread{
	task t1;
	
public threadone(task t1) {
		// TODO Auto-generated constructor stub
	this.t1=t1;
	}
@Override
public void run() {
	t1.race1();
}
}
